package com.example.whatsapp.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.whatsapp.dto.LastTransactionEnquiryResponse;
import com.example.whatsapp.dto.TransactionReportDetails;
import com.example.whatsapp.entity.UserSession;
import com.example.whatsapp.repository.UserSessionRepository;
import com.example.whatsapp.service.*;

@Service
public class ChatService {
	
	private static final Logger log = LoggerFactory.getLogger(ChatService.class);

	
	
	
	
	 private final UserSessionRepository repo;
	 
	 private final WhatsappTemplateService whatsappService;
	 
	 	@Value("${sendNotify}")
	    private String sendNotify;

	    @Autowired
	    WhatsAppConfirmationRechargeTemplateService recConfirmTemplate;
	    
	    @Autowired
	    WhatsappRechargeResponseTemplateService recSuccessTemplate;
	    
	    @Autowired
	    WhatsAppConfirmationPacketSaleTemplateService pktConfirmTemplate;
	    
	    @Autowired
	    WhatsappPacketSaleResponseTemplateService pktSuccessTemplate;
	    
	    @Autowired
	    mitendaBalanceEnquiryClient balEnqClient;
	    
	    @Autowired
	    mitendaRestServicecall rechargeClient;
	    
	    @Autowired
	    MitendaLastTransactionEnquiryClient lastTransEnq;
	    
	    @Autowired
	    WhatsappFundTransferConfirmationTemplateService fundTransConfirmTemplate;
	    
	    @Autowired
	    WhatsappFundTransferResponseTemplateService fundSuccessTemplate;
	    
	    @Autowired
	    MitendaFundTransferClient fundTransClient;
	    
	    
	    @Autowired
	    private WhatsAppMessageService messageService;
	    
	    @Autowired
	    MitendaSigninClient signinClient;
	    
	    @Autowired
	    ProcessSubscriberSuccessMsgServices processSubmsg;
	    
	    @Autowired
	    ProcessSubscriberNotificationServices processSubNotify;
	    
	    @Autowired
	    WhatsappDocumentService whatsappDocumentService;
	    
	    @Autowired
	    MitendaLastTransactionDownloadClient pdfClient;
	    
	    public ChatService(UserSessionRepository repo, WhatsappTemplateService whatsappService) {
	        this.repo = repo;
	        this.whatsappService = whatsappService;
	    }

	    
	    public void handleMessage(String from, String message,String payload ,Double latitude,  Double longitude)  {
	    	
	    	log.info("from={} message={} payload={} latitude={} longitude={}" , from, message, payload,latitude,longitude);
	    	 UserSession session = null;
	    	try {
	    	
	    	 session = repo.findById(from).orElseGet(() -> {
	    	    UserSession s = new UserSession();
	    	    s.setWaId(from);
	    	    s.setStep("INIT");
	    	    return s;
	    	});
	        // GLOBAL TIMEOUT CHECK (applies to ALL steps)
	        if (isSessionExpired(session, from)) {
	            return;
	        }

		    switch (session.getStep()) {
	
		    case "INIT":
		    	
		    	String mdn = from;
		    	if (mdn.startsWith("+91")) {
		    	    mdn = mdn.substring(3);
		    	} else if (mdn.startsWith("91")) {
		    	    mdn = mdn.substring(2);
		    	}

		    	// already authenticated
		    	if (!"Y".equals(session.getAuthStatus())) {
		    	    String signinSuccess =  signinClient.mitendawhatsAppsigninCall(mdn);
		    	    if (!"SUCCESS".equalsIgnoreCase(signinSuccess)) {
		    	        messageService.sendText( from, "Authentication failed.");
		    	        return;
		    	    }
		    	    session.setAuthStatus("Y");
		    	    repo.save(session);
		    	}
		    	if(payload!=null ) {
		    		if("RECHARGE".equalsIgnoreCase(payload) ) {
		    			session.setStep("ASK_MOBILE");
		    			session.setTransType("REC");
		    			repo.save(session);
		    			messageService.sendText(from, "Please enter mobile number");
		    		}else if("PACKET_SALE".equalsIgnoreCase(payload) ) {
		    			session.setStep("ASK_MOBILE");
		    			session.setTransType("PKT");
		    			repo.save(session);
		    			messageService.sendText(from, "Please enter mobile number");
		    		}else if("MORE_OPTIONS".equalsIgnoreCase(payload) ) {
		    			String result=whatsappService.sendMoreOptionsMenuUpdated(from);
		    			if (!handleTemplateResult(result, from)) {
		    			    return;
		    			}
		    		    return;
		    		}else if("BALANCE_ENQUIRY".equalsIgnoreCase(payload)) {
		    		    String balance = getBalance(from);
		    		    messageService.sendText(from, "Your Current Balance is : " + balance);
		    		    resetSession(session);
		    		    return;
		    		}else if ("TRANSFER_FUNDS".equalsIgnoreCase(payload) ) {
		    			 session.setStep("ASK_FT_MOBILE");
		    			 session.setTransType("FT");
		    			 repo.save(session);
		    			 messageService.sendText(from, "Enter receiver mobile number");
		    		}else if ("LAST_TXN".equalsIgnoreCase(payload)) {
		    			String msg=getLast5TransactionEnquiry(from);
		    			messageService.sendText(from, msg);
		    			 resetSession(session);
		    		    return;
		    		}else if ("LAST_7_DAYS_TRX".equalsIgnoreCase(payload)) {
		    			try {
		    				byte[] pdf = pdfClient.downloadLastTransactionPdf(from);
		    		        whatsappDocumentService.sendPdf(from, pdf);
		    		    } catch (Exception e) {
		    		        log.error("PDF generation failed", e);
		    		        messageService.sendText(from,
		    		                "No transactions found or unable to generate report.");
		    		    }
		    			resetSession(session);
		    		    return;
		    		}
		    		else if ("FIND_STORE".equalsIgnoreCase(payload)) {//new req find store
		    			session.setStep("ASK_LOCATION");
		    		   repo.save(session);
		    		   messageService.sendText( from,"Please share your location to find nearby stores.");
		    		   return;
		    		}
		    		else {
		    			resetSession(session);
		    			String result=whatsappService.rechargeMenu(from);
		    			if (!handleTemplateResult(result, from)) {
		    			    return;
		    			}
		    		    return;
		    		}
		    	}else {
	    			resetSession(session);
	    			String result=whatsappService.rechargeMenu(from);
	    			if (!handleTemplateResult(result, from)) {
	    			    return;
	    			}
	    			return;
		    	}
		    	break;
		    	
	        case "ASK_MOBILE":
	        		if (message == null || !message.matches("\\d{8}")) {
	        			messageService.sendText(from, "Invalid mobile number\n\nEnter valid mobile number");
	                break;
	        		}
	        	    if(session.getTransType()!=null && "PKT".equalsIgnoreCase(session.getTransType()) ) {
	        	    	session.setMobileNumber(message);
		                 session.setStep("ASK_PACKET");
		                 repo.save(session);
		                 messageService.sendText(from, "Enter PacketCode");
	        	    }
	        	    else{
	        	    	
		                 session.setMobileNumber(message);
		                 session.setStep("ASK_AMOUNT");
		                 repo.save(session);
		                 messageService.sendText(from, "Enter recharge amount ");
	        	    }
	        	    
	             break;
	          
	
	        case "ASK_AMOUNT":
	        	//if (payload != null) break;
	        	if (message == null || !message.matches("\\d+")) {
	        		messageService.sendText(from, "Invalid amount\n\nEnter numbers only");
	                break;
	            }
	            session.setAmount(message);
	            repo.save(session);
	        	String res=recConfirmTemplate.rechargeConfirmationReq(from,session.getMobileNumber(), session.getAmount());
	        	if (!handleTemplateResult(res, from)) {
	        	    return;
	        	}

	        	session.setStep("CONFIRM");
	        	repo.save(session);
	           break;
	           
	            
	        case "ASK_PACKET":
	        	if (message == null || message.trim().isEmpty()) {
	        		messageService.sendText(from, "Invalid Packet Code\n\nPlease enter again");
	        	    break;
	        	}
	        	
	        	session.setPacketCode(message);
	            repo.save(session);
	        	String pktRes=pktConfirmTemplate.packetSaleConfirmationReq(from,session.getMobileNumber(), session.getPacketCode());
	        	if (!handleTemplateResult(pktRes, from)) {
	        	    return;
	        	}
	        	session.setStep("CONFIRM");
	        	repo.save(session);
	        	break;
	           
	        case "ASK_FT_MOBILE":
	            if (message == null || !message.matches("\\d{10}")) {
	            	messageService.sendText(from, "Invalid mobile number\n\nEnter valid mobile number");
	                break;
	            }
	            session.setMobileNumber(message);
	            session.setStep("ASK_FT_AMOUNT");
	            repo.save(session);
	            messageService.sendText(from, "Enter transfer amount");
	            break;
	            
	        case "ASK_FT_AMOUNT":

	            if (message == null || !message.matches("\\d+")) {
	            	messageService.sendText(from, "Invalid amount\n\nEnter numbers only");
	                break;
	            }

	            session.setAmount(message);
	            repo.save(session);
	            String fundres=fundTransConfirmTemplate.fundTranferConfirmationReq(from,session.getMobileNumber(), session.getAmount());
	            if (!handleTemplateResult(fundres, from)) {
	        	    return;
	        	}
	            session.setStep("CONFIRM");
	            repo.save(session);
	            break;
	            
	        case "ASK_LOCATION":
	        	 if (latitude == null || longitude == null) {
	        		 messageService.sendText( from, "Please share your location using WhatsApp location option to find nearby stores." );
	        	     return;
	        	 }
	        	 log.info("Location received lat={} long={}",latitude, longitude);
	        	 String stores = getNearbyStores(latitude, longitude);
	        	 messageService.sendText(from, stores);
	        	 resetSession(session);
	        	return;
	        case "PROCESSING":
	            messageService.sendText(from,"Your request is already being processed. Please wait.");
	            return;    
	        case "CONFIRM":
	        	log.info("Confirmation rec reached...");
	        	//String input = (payload != null) ? payload : message;
	        	
	        	  String input = null;

	        	    if (payload != null && !payload.trim().isEmpty()) {
	        	        input = payload.trim();
	        	    } else if (message != null && !message.trim().isEmpty()) {
	        	        input = message.trim();
	        	    }
	        	
	        	if (input == null) {
	        		messageService.sendText(from, "Please select Confirm or Cancel");
	        	    return;
	        	}
	        	if ("CANCEL".equalsIgnoreCase(input)) {
	        		resetSession(session);
	        		String result=whatsappService.rechargeMenu(from);
		    		if (!handleTemplateResult(result, from)) {
	    			    return;
	    			}
	        	    return;
	        	}
	        	if (!"CONFIRM".equalsIgnoreCase(input)) {
	        		messageService.sendText(from, "Invalid selection");
	        	    return;
	        	}
	        	
	        	Optional<UserSession> optionalSession = repo.findById(from);
	        	
	        	if (!optionalSession.isPresent()) {
	        		messageService.sendText(from, "Session expired. Please start again.");
	        	    return;
	        	}

	        	
	        	UserSession userSession = optionalSession.get();
	        	if ("PROCESSING".equalsIgnoreCase(userSession.getStep())) {
	        	    messageService.sendText(from, "Your request is already being processed.");
	        	    return;
	        	}
	        	userSession.setStep("PROCESSING");
	        	repo.save(userSession);
	        	log.info("UserSession.getMobileNumber()" +userSession.getMobileNumber() +"UserSession.getTransType()"+userSession.getTransType()+"UserSession.getAmount()"+userSession.getAmount());
	        	 
	        	if("REC".equalsIgnoreCase(userSession.getTransType())) {
	        		//Api call
	           	String res1=recharge(from,userSession.getMobileNumber(), userSession.getAmount(),userSession.getTransType(),"");
	           	log.info("recharge api Response--->"+res1);

	           	if (res1.equalsIgnoreCase("success")) {
	           	//success template call	
	           		String resp2=recSuccessTemplate.rechargeSuccess(from,userSession.getMobileNumber(), userSession.getAmount());
	           		if (!handleTemplateResult(resp2, from)) {
		        	    return;
		        	}
	           	//	processSubmsg.processRechargeSuccessToSubscriber(userSession);
	           		log.info("sendNotify-->"+sendNotify);
	           	    if ("Y".equalsIgnoreCase(sendNotify) && userSession.getMobileNumber() != null) {
		           		processSubNotify.processRecExpiryNotifyToSubscriber(userSession);
	           	    }
	           		log.info("from--->"+from);
	           		resetSession(userSession);
	           	return;
	           	}else {
	           		messageService.sendText(from, "Recharge failed. Please try again.");
	           		resetSession(userSession);
	    			return;
	           	}
	        	}else if("PKT".equalsIgnoreCase(userSession.getTransType()) ){

	        		//Api call
	           	String res3=recharge(from,userSession.getMobileNumber(),"",userSession.getTransType(),userSession.getPacketCode());
	           	log.info("Packetsale api Response --->"+res3);

	           	if (res3.equalsIgnoreCase("success")) {
	           	//success template call	
	           		String resp3=pktSuccessTemplate.packetsaleSuccess(from,userSession.getMobileNumber(), userSession.getPacketCode());
	           		if (!handleTemplateResult(resp3, from)) {
		        	    return;
		        	}
	           		processSubmsg.processPacketSaleSuccessToSubscriber(userSession);
	           		log.info("sendNotify-->"+sendNotify);
	           	    if ("Y".equalsIgnoreCase(sendNotify) && userSession.getMobileNumber() != null) {
		           		processSubNotify.processRecExpiryNotifyToSubscriber(userSession);
	           	    }
	           		log.info("from--->"+from);
	           		resetSession(userSession);
		          return;
	           	}
	           	else {
	           		messageService.sendText(from, "Packet Sale failed. Please try again.");
	           		resetSession(userSession);
	           		return;
	           	}
	        	}
	        	
	        	
	        	//Fund Transfer
	        	
	        	else if ("FT".equalsIgnoreCase(userSession.getTransType())) {
	        	    String status = fundTransfer(from, userSession.getMobileNumber(),userSession.getAmount() );
	        	    if ("success".equalsIgnoreCase(status)) {
	    	           	//success template call	
	        	    	String balance=getBalance(from);
		           		String resp4=fundSuccessTemplate.fundTransferSuccess(from,userSession.getMobileNumber(), userSession.getAmount(),balance);
		           		if (!handleTemplateResult(resp4, from)) {
			        	    return;
			        	}
		           		log.info("from--->"+from);
		           		resetSession(userSession);
			          return;
		           	} else {
		           		messageService.sendText(from, "Fund transfer failed. Please try again.");
		           		resetSession(userSession);
		        	    return;
	        	    }
	        	    
	        	}
	        	
	        	break;
	        
	        
	    }
	if (session != null && !"PROCESSING".equalsIgnoreCase(session.getStep())) {
		    	 session.setLastUpdated(System.currentTimeMillis());
		    	  repo.save(session);
		    	}
	 }catch(Exception e){
		 	log.error("Error processing message", e);
		 	messageService.sendText(from, "Something went wrong. Please try again.");
		 	 if (session != null) {
		         resetSession(session);
		     }
	 }
}

	    
	
	    
	    
	    
	    
	    
	    // 
	    //
	    //
	    
private String recharge(String from,String mobile, String amount,String transType,String packetcode) {
	log.info("mobile-->"+mobile+" amount-->"+amount+" transType"+transType+" packetcode"+packetcode);
	
	if("REC".equalsIgnoreCase(transType)) {
		//mobile="63500019";
		String mdn=from;
		if (mdn.startsWith("+91")) {
			mdn = mdn.substring(3);
		} else if (mdn.startsWith("91")) {
			mdn = mdn.substring(2);
		}
		String status=rechargeClient.mitendaRechargeCall(mdn,amount,mobile);
		//return "Recharge successful for " + mobile + " with amount " + amount;
		return status;
	}else {
		//mobile="63500019";
		String mdn=from;
		if (mdn.startsWith("+91")) {
			mdn = mdn.substring(3);
		} else if (mdn.startsWith("91")) {
			mdn = mdn.substring(2);
		}
		packetcode="MPPIN100";
		String status=rechargeClient.mitendaPacketCall(mdn,packetcode,mobile);
	  //  return "Packetsale successful for " + mobile + " with Packet " + packetcode;
	    return status;
	}
}



private String getBalance(String from) {
	String mdn=from;
	if (mdn.startsWith("+91")) {
		mdn = mdn.substring(3);
	} else if (mdn.startsWith("91")) {
		mdn = mdn.substring(2);
	}
	
	String balance=balEnqClient.mitendaBalEnquiryCall(mdn);
    return balance;
}

/*
private String getLastTransactionEnquiry(String from) {
	String mdn=from;
	if (mdn.startsWith("+91")) {
		mdn = mdn.substring(3);
	} else if (mdn.startsWith("91")) {
		mdn = mdn.substring(2);
	}
	String msg="";
	 try {
    log.info("Fetching last transaction for mdn={}", mdn);
    LastTransactionEnquiryResponse res=lastTransEnq.mitendaLastTransactionEnquiry(mdn);
    
	if(res!=null &&  "00".equalsIgnoreCase(res.getResponseCode())) {
		String transType="PKT".equalsIgnoreCase(res.getTransType())?"PACKET SALE":"RECHARGE";
		String extraField="";

        if ("PKT".equalsIgnoreCase(res.getTransType())) {
            extraField = "*Packet Code*: " +safe( res.getPacketCode()) + "\n";
        } 
        msg = "*Last Transaction Details*\n\n" +
                "*Transaction ID*: " +safe (res.getPaymentTransactionId()) + "\n" +
                "*Mobile Number*: " + safe(res.getSubscriberMdn()) + "\n" +
                "*Transaction Type*: " + safe(transType) + "\n" +
                "*Amount*: " + safe(res.getAmount()) + "\n" +
                 extraField+
                "*Transaction date*: " + safe(res.getTransactionDate());
		return msg;
	}else {
		return "No transactions found or request failed.";	
	}
	}
   catch (Exception e) {
       log.error("Error fetching last transaction", e);
       return "Unable to fetch transaction. Please try again.";
   }
}
*/
private String getLast5TransactionEnquiry(String from) {

    String mdn = from;

    if (mdn.startsWith("+91")) {
        mdn = mdn.substring(3);
    } else if (mdn.startsWith("91")) {
        mdn = mdn.substring(2);
    }

    try {
        log.info("Fetching last transactions for mdn={}", mdn);

        LastTransactionEnquiryResponse res =lastTransEnq.mitendaLastTransactionEnquiry(mdn);

        if (res != null
                && "00".equalsIgnoreCase(res.getResponseCode())
                && res.getTransactionInquiryDetails() != null
                && !res.getTransactionInquiryDetails().isEmpty()) {

            StringBuilder msg = new StringBuilder("*Last 5 Transactions*\n\n");

            int count = 1;

            for (TransactionReportDetails txn :res.getTransactionInquiryDetails()) {

                String transType = "PKT".equalsIgnoreCase(txn.getTransType())? "PACKET SALE": "RECHARGE";

                msg.append("*")
                   .append(count++)
                   .append(".*\n");

                msg.append("*Transaction ID:* ")
                   .append(safe(txn.getPaymentTransactionId()))
                   .append("\n");

                msg.append("*Mobile Number:* ")
                   .append(safe(txn.getSubscriberMdn()))
                   .append("\n");

                msg.append("*Transaction Type:* ")
                   .append(transType)
                   .append("\n");

                msg.append("*Amount:* ")
                   .append(safe(txn.getAmount()))
                   .append("\n");

                if ("PKT".equalsIgnoreCase(txn.getTransType())) {

                    msg.append("*Packet Code:* ")
                       .append(safe(txn.getPacketCode()))
                       .append("\n");
                }

                msg.append("*Transaction Date:* ")
                   .append(safe(txn.getTransactionDate()))
                   .append("\n\n");
            }

            return msg.toString();
        }

        return "No transactions found.";

    } catch (Exception e) {

        log.error("Error fetching last transactions", e);

        return "Unable to fetch transactions. Please try again.";
    }
}

	



private String safe(String val) {
    return val != null ? val : "-";
}

private String fundTransfer(String from,String mobile,String amount) {
	log.info("Fund Transfer -> from={} mobile={} amount={}", from, mobile, amount);

    // TEMP (same like recharge)
  //  mobile = "63500019";

    String mdn=from;
	if (mdn.startsWith("+91")) {
		mdn = mdn.substring(3);
	} else if (mdn.startsWith("91")) {
		mdn = mdn.substring(2);
	}
    
    // 👉 Replace with actual API
   String status = fundTransClient.mitendaFundTransferCall(mdn,mobile, amount);
    //String status = "success";
   log.info("fundTransfer===status==>"+status);
   if("success".equalsIgnoreCase(status)) {
   	return "success";
   }
   else {
   	return "failure";
   }
    
}



//Session Management
private boolean isSessionExpired(UserSession session, String from) {
    long TIMEOUT = 10 * 60 * 1000; // 10 minutes
    long now = System.currentTimeMillis();

    if (session.getLastUpdated() != null &&
        (now - session.getLastUpdated()) > TIMEOUT) {
    	resetSession(session);
    	messageService.sendText(from, "Session expired. Please start again.");
    	String result = whatsappService.rechargeMenu(from);
        handleTemplateResult(result, from);
        return true;   // ✅ ALWAYS return true
    }
    return false;
}








////////////////////////////


private boolean handleTemplateResult(String result, String from) {
	log.info("Template result for {} => {}", from, result);
	
    switch (result) {
        case "TOO_MANY_REQUESTS":
        	messageService.sendText(from, "Please wait...");
            return false;

        case "TRY_AFTER_SOME_TIME":
        	messageService.sendText(from, "Too many attempts. Try later.");
            return false;

        case "INVALID_REQUEST":
        	messageService.sendText(from, "Something went wrong.");
            return false;
        case "AUTH_ERROR":
        	messageService.sendText(from, "Service temporarily unavailable. Please try later.");
            return false;
            
        default:
            if (result == null || result.startsWith("ERROR")) {
            	messageService.sendText(from, "Unexpected error. Try again later.");
                return false;
            }
    }
    return true;
}



private void resetSession( UserSession session) {
    session.setStep("INIT");
    session.setTransType(null);
    session.setMobileNumber(null);
    session.setAmount(null);
    session.setPacketCode(null);
    session.setLastUpdated(System.currentTimeMillis());

    repo.save(session);
}


private String getNearbyStores(Double lat,Double lon) {
	
	   log.info("Finding stores for lat={} lon={}", lat, lon);
	   
	   if (lat > 17 && lat < 18
	            && lon > 78 && lon < 79) {
		  return "*📍 Nearby Stores*\n\n" +

            "*1. App B2C Combos*\n" +
            "Ecuador,Manabí,Sucre,Bahia de Caraquez\n" +
            "https://maps.google.com/?q=-0.6287027,80.42536070000001\n\n" +

            "*2. CSQ*\n" +
            "Ecuador,Manabí,Sucre,Bahía de Caráquez,Calle Vicente Rocafuerte\n" +
            "https://maps.google.com/?q=-0.6289136000000001,-80.42589319999999\n\n" +
            
			"*3. MI NEGOCIO EFECTIVO*\n" +
			"Ecuador,Manabí,Sucre,Bahía de Caráquez,Raul Duenas Giler\n" +
			"https://maps.google.com/?q=-0.6296113999999999,-80.42810999999999\n\n" +
						
			"*4. RECARGASFAST*\n" +
			"Ecuador,Manabí,Sucre,Bahía de Caráquez,E15\n" +
			"https://maps.google.com/?q=-0.6291308,-80.4248934\n\n" +

            "*5. FB DCP*\n" +
            "Ecuador,Manabí,Sucre,Bahía de Caráquez,Calle Vicente Rocafuerte,807\n" +
            "https://maps.google.com/?q=-0.62886,-80.42584099999999";
	   }

	   return "No nearby stores found for your location.";

}
}