package com.xius.distrestservices.dto;

import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.map.annotate.JsonSerialize;
import org.codehaus.jackson.map.annotate.JsonSerialize.Inclusion;

@JsonSerialize(include=JsonSerialize.Inclusion.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown=true)
public class DealerManagementResponseDTO extends BaseResponseDTO
{

  @JsonProperty("dealerId")
  private String dealerId;

  @JsonProperty("initiatorId")
  private String initiatorId;

  @JsonProperty("transDesc")
  private String transDesc;

  @JsonProperty("dateTime")
  private String dateTime;

  @JsonProperty("sourceDealerId")
  private String sourceDealerId;

  @JsonProperty("destinationDealerId")
  private String destinationDealerId;

  @JsonProperty("transList")
  private ArrayList transList;

  @JsonProperty("prestiageDealerId")
  private String prestiageDealerId;

  @JsonProperty("prestiageName")
  private String prestiageName;

  @JsonProperty("prestiageEmail")
  private String prestiageEmail;

  @JsonProperty("prestiageCompanyName")
  private String prestiageCompanyName;

  @JsonProperty("prestiageMsisdn")
  private String prestiageMsisdn;

  @JsonProperty("transDate")
  private String transDate;

  @JsonProperty("transType")
  private String transferType;

  @JsonProperty("previousBalance")
  private String previousBalance;

  @JsonProperty("amount")
  private String amount;

  @JsonProperty("currentBalance")
  private String currentBalance;

  @JsonProperty("status")
  private String status;

  @JsonProperty("failedReason")
  private String failedReason;

  @JsonProperty("walletBalance")
  private String walletBalance;

  @JsonProperty("statementRecords")
  private List<DealerManagementResponseDTO> statementRecords;

  @JsonProperty("transRefNumber")
  private String transRefNumber;

  @JsonProperty("transId")
  private String transId;

  @JsonProperty("sellerbalance")
  private String sellerbalance;

  @JsonProperty("tranasactionid")
  private String tranasactionid;

  @JsonProperty("isValidSIM")
  private String isValidSIM;

  @JsonProperty("sellerstatus")
  private String sellerstatus;

  @JsonProperty("isValidID")
  private String isValidID;

  @JsonProperty("topupshistorydetails")
  private List<DealerManagementResponseDTO> topupshistorydetails;

  @JsonProperty("rechargetransid")
  private String rechargetransid;

  @JsonProperty("rechargetransamt")
  private String rechargetransamt;

  @JsonProperty("rechargetime")
  private String rechargetime;

  @JsonProperty("responsestatus")
  private String responsestatus;

  @JsonProperty("isValidDealer")
  private String isValidDealer;

  @JsonProperty("inventoryProductDesc")
  private String inventoryProductDesc;

  @JsonProperty("fromRange")
  private String fromRange;

  @JsonProperty("quantity")
  private String quantity;

  @JsonProperty("eSimCount")
  private String eSimCount;

  @JsonProperty("simCount")
  private String simCount;

  @JsonProperty("voucherCount")
  private String voucherCount;

  @JsonProperty("travellerLiteeSimCount")
  private String travellerLiteeSimCount;

  @JsonProperty("travellerFasteSimCount")
  private String travellerFasteSimCount;

  @JsonProperty("travellerUnleSimCount")
  private String travellerUnleSimCount;

  @JsonProperty("ddLiteeSimCount")
  private String ddLiteeSimCount;

  @JsonProperty("ddProeSimCount")
  private String ddProeSimCount;

  @JsonProperty("eSimType")
  private String eSimType;

  @JsonProperty("simType")
  private String simType;

  @JsonProperty("voucherType")
  private String voucherType;

  @JsonProperty("esimsAvailable")
  private ArrayList esimsAvailable;

  @JsonProperty("VouchersAvailable")
  private ArrayList<DealerManagementResponseDTO> vochersAvailable;

  @JsonProperty("simsAvailable")
  private ArrayList<DealerManagementResponseDTO> simsAvailable;

  @JsonProperty("dealerPassword")
  private String dealerPassword;

  @JsonProperty("subdistList")
  private ArrayList subdistList;

  @JsonProperty("dealerCompanyName")
  private String dealerCompanyName;

  @JsonProperty("dealerLoginId")
  private String dealerLoginId;

  @JsonProperty("simStatus")
  private String simStatus;

  @JsonProperty("dealerLoginIdList")
  private ArrayList dealerLoginIdList;

  @JsonProperty("travellerLiteeSimAvailable")
  private ArrayList<DealerManagementResponseDTO> travellerLiteeSimAvailable;

  @JsonProperty("travellerFasteSimAvailable")
  private ArrayList<DealerManagementResponseDTO> travellerFasteSimAvailable;

  @JsonProperty("travellerUnleSimAvailable")
  private ArrayList<DealerManagementResponseDTO> travellerUnleSimAvailable;

  @JsonProperty("ddLiteeSimAvailable")
  private ArrayList<DealerManagementResponseDTO> ddLiteeSimAvailable;

  @JsonProperty("ddProeSimAvailable")
  private ArrayList<DealerManagementResponseDTO> ddProeSimAvailable;

  @JsonProperty("travellerLiteeSimType")
  private String travellerLiteeSimType;

  @JsonProperty("travellerFasteSimType")
  private String travellerFasteSimType;

  @JsonProperty("travellerUnleSimType")
  private String travellerUnleSimType;

  @JsonProperty("ddLiteeSimType")
  private String ddLiteeSimType;

  @JsonProperty("ddProeSimType")
  private String ddProeSimType;

  public String getSourceDealerId()
  {
    return this.sourceDealerId;
  }
  public void setSourceDealerId(String sourceDealerId) {
    this.sourceDealerId = sourceDealerId;
  }

  public String getDestinationDealerId() {
    return this.destinationDealerId;
  }
  public void setDestinationDealerId(String destinationDealerId) {
    this.destinationDealerId = destinationDealerId;
  }

  public String getDateTime() {
    return this.dateTime;
  }
  public void setDateTime(String dateTime) {
    this.dateTime = dateTime;
  }

  public String getInitiatorId()
  {
    return this.initiatorId;
  }
  public void setInitiatorId(String initiatorId) {
    this.initiatorId = initiatorId;
  }
  public String getFailedReason() {
    return this.failedReason;
  }
  public void setFailedReason(String failedReason) {
    this.failedReason = failedReason;
  }

  public ArrayList<DealerManagementResponseDTO> getTravellerLiteeSimAvailable()
  {
    return this.travellerLiteeSimAvailable;
  }

  public void setTravellerLiteeSimAvailable(ArrayList<DealerManagementResponseDTO> travellerLiteeSimAvailable) {
    this.travellerLiteeSimAvailable = travellerLiteeSimAvailable;
  }
  public ArrayList<DealerManagementResponseDTO> getTravellerFasteSimAvailable() {
    return this.travellerFasteSimAvailable;
  }

  public void setTravellerFasteSimAvailable(ArrayList<DealerManagementResponseDTO> travellerFasteSimAvailable) {
    this.travellerFasteSimAvailable = travellerFasteSimAvailable;
  }
  public ArrayList<DealerManagementResponseDTO> getTravellerUnleSimAvailable() {
    return this.travellerUnleSimAvailable;
  }

  public void setTravellerUnleSimAvailable(ArrayList<DealerManagementResponseDTO> travellerUnleSimAvailable) {
    this.travellerUnleSimAvailable = travellerUnleSimAvailable;
  }

  public String getTravellerLiteeSimCount() {
    return this.travellerLiteeSimCount;
  }
  public void setTravellerLiteeSimCount(String travellerLiteeSimCount) {
    this.travellerLiteeSimCount = travellerLiteeSimCount;
  }
  public String getTravellerFasteSimCount() {
    return this.travellerFasteSimCount;
  }
  public void setTravellerFasteSimCount(String travellerFasteSimCount) {
    this.travellerFasteSimCount = travellerFasteSimCount;
  }
  public String getTravellerUnleSimCount() {
    return this.travellerUnleSimCount;
  }
  public void setTravellerUnleSimCount(String travellerUnleSimCount) {
    this.travellerUnleSimCount = travellerUnleSimCount;
  }

  public String getTravellerLiteeSimType()
  {
    return this.travellerLiteeSimType;
  }
  public void setTravellerLiteeSimType(String travellerLiteeSimType) {
    this.travellerLiteeSimType = travellerLiteeSimType;
  }
  public String getTravellerFasteSimType() {
    return this.travellerFasteSimType;
  }
  public void setTravellerFasteSimType(String travellerFasteSimType) {
    this.travellerFasteSimType = travellerFasteSimType;
  }
  public String getTravellerUnleSimType() {
    return this.travellerUnleSimType;
  }
  public void setTravellerUnleSimType(String travellerUnleSimType) {
    this.travellerUnleSimType = travellerUnleSimType;
  }

  public String getDealerCompanyName()
  {
    return this.dealerCompanyName;
  }
  public void setDealerCompanyName(String dealerCompanyName) {
    this.dealerCompanyName = dealerCompanyName;
  }
  public ArrayList getSubdistList() {
    return this.subdistList;
  }
  public void setSubdistList(ArrayList subdistList) {
    this.subdistList = subdistList;
  }
  public String getIsValidDealer() {
    return this.isValidDealer;
  }
  public void setIsValidDealer(String isValidDealer) {
    this.isValidDealer = isValidDealer;
  }
  public String getResponsestatus() {
    return this.responsestatus;
  }
  public void setResponsestatus(String responsestatus) {
    this.responsestatus = responsestatus;
  }
  public String getRechargetime() {
    return this.rechargetime;
  }
  public void setRechargetime(String rechargetime) {
    this.rechargetime = rechargetime;
  }
  public String getRechargetransid() {
    return this.rechargetransid;
  }
  public void setRechargetransid(String rechargetransid) {
    this.rechargetransid = rechargetransid;
  }
  public String getRechargetransamt() {
    return this.rechargetransamt;
  }
  public void setRechargetransamt(String rechargetransamt) {
    this.rechargetransamt = rechargetransamt;
  }

  public List<DealerManagementResponseDTO> getTopupshistorydetails() {
    return this.topupshistorydetails;
  }

  public void setTopupshistorydetails(List<DealerManagementResponseDTO> topupshistorydetails) {
    this.topupshistorydetails = topupshistorydetails;
  }
  public String getIsValidID() {
    return this.isValidID;
  }
  public void setIsValidID(String isValidID) {
    this.isValidID = isValidID;
  }
  public String getSellerstatus() {
    return this.sellerstatus;
  }
  public void setSellerstatus(String sellerstatus) {
    this.sellerstatus = sellerstatus;
  }
  public String getIsValidSIM() {
    return this.isValidSIM;
  }
  public void setIsValidSIM(String isValidSIM) {
    this.isValidSIM = isValidSIM;
  }
  public String getTranasactionid() {
    return this.tranasactionid;
  }
  public void setTranasactionid(String tranasactionid) {
    this.tranasactionid = tranasactionid;
  }
  public String getSellerbalance() {
    return this.sellerbalance;
  }
  public void setSellerbalance(String sellerbalance) {
    this.sellerbalance = sellerbalance;
  }
  public String getDealerId() {
    return this.dealerId;
  }
  public void setDealerId(String dealerId) {
    this.dealerId = dealerId;
  }
  public String getTransDate() {
    return this.transDate;
  }
  public void setTransDate(String transDate) {
    this.transDate = transDate;
  }
  public String getTransferType() {
    return this.transferType;
  }
  public void setTransferType(String transferType) {
    this.transferType = transferType;
  }
  public String getPreviousBalance() {
    return this.previousBalance;
  }
  public void setPreviousBalance(String previousBalance) {
    this.previousBalance = previousBalance;
  }
  public String getAmount() {
    return this.amount;
  }
  public void setAmount(String amount) {
    this.amount = amount;
  }
  public String getCurrentBalance() {
    return this.currentBalance;
  }
  public void setCurrentBalance(String currentBalance) {
    this.currentBalance = currentBalance;
  }
  public String getStatus() {
    return this.status;
  }
  public void setStatus(String status) {
    this.status = status;
  }
  public String getWalletBalance() {
    return this.walletBalance;
  }
  public void setWalletBalance(String walletBalance) {
    this.walletBalance = walletBalance;
  }
  public List<DealerManagementResponseDTO> getStatementRecords() {
    return this.statementRecords;
  }
  public void setStatementRecords(List<DealerManagementResponseDTO> statementRecords) {
    this.statementRecords = statementRecords;
  }
  public String getTransRefNumber() {
    return this.transRefNumber;
  }
  public void setTransRefNumber(String transRefNumber) {
    this.transRefNumber = transRefNumber;
  }
  public String getTransId() {
    return this.transId;
  }
  public void setTransId(String transId) {
    this.transId = transId;
  }

  public String getInventoryProductDesc() {
    return this.inventoryProductDesc;
  }
  public void setInventoryProductDesc(String inventoryProductDesc) {
    this.inventoryProductDesc = inventoryProductDesc;
  }
  public String getFromRange() {
    return this.fromRange;
  }
  public void setFromRange(String fromRange) {
    this.fromRange = fromRange;
  }
  public String getQuantity() {
    return this.quantity;
  }
  public void setQuantity(String quantity) {
    this.quantity = quantity;
  }
  public String geteSimCount() {
    return this.eSimCount;
  }
  public void seteSimCount(String eSimCount) {
    this.eSimCount = eSimCount;
  }
  public String getSimCount() {
    return this.simCount;
  }
  public void setSimCount(String simCount) {
    this.simCount = simCount;
  }
  public String getVoucherCount() {
    return this.voucherCount;
  }
  public void setVoucherCount(String voucherCount) {
    this.voucherCount = voucherCount;
  }
  public ArrayList getEsimsAvailable() {
    return this.esimsAvailable;
  }
  public void setEsimsAvailable(ArrayList esimsAvailable) {
    this.esimsAvailable = esimsAvailable;
  }
  public ArrayList<DealerManagementResponseDTO> getSimsAvailable() {
    return this.simsAvailable;
  }
  public void setSimsAvailable(ArrayList<DealerManagementResponseDTO> simsAvailable) {
    this.simsAvailable = simsAvailable;
  }
  public ArrayList<DealerManagementResponseDTO> getVochersAvailable() {
    return this.vochersAvailable;
  }
  public void setVochersAvailable(ArrayList<DealerManagementResponseDTO> vochersAvailable) {
    this.vochersAvailable = vochersAvailable;
  }
  public String getDealerPassword() {
    return this.dealerPassword;
  }
  public void setDealerPassword(String dealerPassword) {
    this.dealerPassword = dealerPassword;
  }

  public String geteSimType() {
    return this.eSimType;
  }
  public void seteSimType(String eSimType) {
    this.eSimType = eSimType;
  }
  public String getSimType() {
    return this.simType;
  }
  public void setSimType(String simType) {
    this.simType = simType;
  }
  public String getVoucherType() {
    return this.voucherType;
  }
  public void setVoucherType(String voucherType) {
    this.voucherType = voucherType;
  }

  public String getPrestiageName()
  {
    return this.prestiageName;
  }
  public void setPrestiageName(String prestiageName) {
    this.prestiageName = prestiageName;
  }
  public String getPrestiageEmail() {
    return this.prestiageEmail;
  }
  public void setPrestiageEmail(String prestiageEmail) {
    this.prestiageEmail = prestiageEmail;
  }
  public String getPrestiageCompanyName() {
    return this.prestiageCompanyName;
  }
  public void setPrestiageCompanyName(String prestiageCompanyName) {
    this.prestiageCompanyName = prestiageCompanyName;
  }
  public String getPrestiageMsisdn() {
    return this.prestiageMsisdn;
  }
  public void setPrestiageMsisdn(String prestiageMsisdn) {
    this.prestiageMsisdn = prestiageMsisdn;
  }
  public String getPrestiageDealerId() {
    return this.prestiageDealerId;
  }
  public void setPrestiageDealerId(String prestiageDealerId) {
    this.prestiageDealerId = prestiageDealerId;
  }
  public String getTransDesc() {
    return this.transDesc;
  }
  public void setTransDesc(String transDesc) {
    this.transDesc = transDesc;
  }
  public ArrayList getTransList() {
    return this.transList;
  }
  public void setTransList(ArrayList transList) {
    this.transList = transList;
  }
  public String getSimStatus() {
    return this.simStatus;
  }
  public void setSimStatus(String simStatus) {
    this.simStatus = simStatus;
  }
  public String getDealerLoginId() {
    return this.dealerLoginId;
  }
  public void setDealerLoginId(String dealerLoginId) {
    this.dealerLoginId = dealerLoginId;
  }
  public ArrayList getDealerLoginIdList() {
    return this.dealerLoginIdList;
  }
  public void setDealerLoginIdList(ArrayList dealerLoginIdList) {
    this.dealerLoginIdList = dealerLoginIdList;
  }
  public String getDdLiteeSimCount() {
    return this.ddLiteeSimCount;
  }
  public void setDdLiteeSimCount(String ddLiteeSimCount) {
    this.ddLiteeSimCount = ddLiteeSimCount;
  }
  public String getDdProeSimCount() {
    return this.ddProeSimCount;
  }
  public void setDdProeSimCount(String ddProeSimCount) {
    this.ddProeSimCount = ddProeSimCount;
  }
  public ArrayList<DealerManagementResponseDTO> getDdLiteeSimAvailable() {
    return this.ddLiteeSimAvailable;
  }

  public void setDdLiteeSimAvailable(ArrayList<DealerManagementResponseDTO> ddLiteeSimAvailable) {
    this.ddLiteeSimAvailable = ddLiteeSimAvailable;
  }
  public ArrayList<DealerManagementResponseDTO> getDdProeSimAvailable() {
    return this.ddProeSimAvailable;
  }

  public void setDdProeSimAvailable(ArrayList<DealerManagementResponseDTO> ddProeSimAvailable) {
    this.ddProeSimAvailable = ddProeSimAvailable;
  }
  public String getDdLiteeSimType() {
    return this.ddLiteeSimType;
  }
  public void setDdLiteeSimType(String ddLiteeSimType) {
    this.ddLiteeSimType = ddLiteeSimType;
  }
  public String getDdProeSimType() {
    return this.ddProeSimType;
  }
  public void setDdProeSimType(String ddProeSimType) {
    this.ddProeSimType = ddProeSimType;
  }
}