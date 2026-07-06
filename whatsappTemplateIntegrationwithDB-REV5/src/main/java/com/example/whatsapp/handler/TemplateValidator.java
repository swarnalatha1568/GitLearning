package com.example.whatsapp.handler;

import java.util.HashMap;
import java.util.Map;

public class TemplateValidator {

    // 🔥 Define expected parameter count per template
    private static final Map<String, Integer> TEMPLATE_PARAM_COUNT = new HashMap<>();

    static {
        TEMPLATE_PARAM_COUNT.put("tmp_main_menu_v2", 1);
        TEMPLATE_PARAM_COUNT.put("tmp_rec_confirm_v1", 2);
        TEMPLATE_PARAM_COUNT.put("tmp_pkt_confim_v1", 2);
        TEMPLATE_PARAM_COUNT.put("tmp_rec_success_v1", 2);
        TEMPLATE_PARAM_COUNT.put("tmp_pkt_success_v1", 2);
    }

    // ✅ Main validation method
    public static void validate(String to, String templateName, String[] params) {

        validatePhoneNumber(to);
        validateTemplateName(templateName);
        validateParams(templateName, params);
        validateParamValues(params);
    }

    // 🔒 Phone validation
    private static void validatePhoneNumber(String to) {
        if (to == null || !to.matches("^[0-9]{10,15}$")) {
            throw new IllegalArgumentException("Invalid phone number: " + to);
        }
    }

    // 🔒 Template name validation
    private static void validateTemplateName(String templateName) {
        if (!TEMPLATE_PARAM_COUNT.containsKey(templateName)) {
            throw new IllegalArgumentException("Unknown template: " + templateName);
        }
    }

    // 🔒 Param count validation
    private static void validateParams(String templateName, String[] params) {

        int expected = TEMPLATE_PARAM_COUNT.get(templateName);

        if (params == null || params.length != expected) {
            throw new IllegalArgumentException(
                "Invalid param count for " + templateName +
                ". Expected: " + expected +
                ", Found: " + (params == null ? 0 : params.length)
            );
        }
    }

    // 🔒 Null / empty check
    private static void validateParamValues(String[] params) {
        for (String param : params) {
            if (param == null || param.trim().isEmpty()) {
                throw new IllegalArgumentException("Template parameter cannot be null/empty");
            }
        }
    }
}