package com.example.whatsapp.builder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.example.whatsapp.dto.*;

public class WhatsAppTemplateBuilder {

    private final Template template;
    private final List<Component> components = new ArrayList<>();

    public WhatsAppTemplateBuilder(String templateName) {
        template = new Template();
        template.setName(templateName);

        Language lang = new Language();
        lang.setCode("en");
        template.setLanguage(lang);
    }

    // ✅ Add body params
    public WhatsAppTemplateBuilder addBodyParams(String... values) {
        Component body = new Component();
        body.setType("body");

        List<Parameter> params = new ArrayList<>();
        for (String val : values) {
            params.add(new Parameter("text", val));
        }

        body.setParameters(params);
        components.add(body);
        return this;
    }

    // ✅ Add quick reply buttons
    public WhatsAppTemplateBuilder addQuickReplyButtons(String... payloads) {
        for (int i = 0; i < payloads.length; i++) {
            Component btn = new Component();
            btn.setType("button");
            btn.setSub_type("quick_reply");
            btn.setIndex(String.valueOf(i));

            Parameter param = new Parameter("payload", payloads[i]);
            btn.setParameters(Arrays.asList(param));

            components.add(btn);
        }
        return this;
    }

    // ✅ Optional header (only if needed)
    public WhatsAppTemplateBuilder addHeader(String value) {
        Component header = new Component();
        header.setType("header");
        header.setParameters(Arrays.asList(new Parameter("text", value)));
        components.add(header);
        return this;
    }

    // ✅ Final build
    public Template build() {

        // 🔒 VALIDATION (prevents 400 forever)
        for (Component comp : components) {
            if (comp.getParameters() != null) {
                for (Parameter p : comp.getParameters()) {
                    p.validate();
                }
            }
        }

        template.setComponents(components);
        return template;
    }
}
