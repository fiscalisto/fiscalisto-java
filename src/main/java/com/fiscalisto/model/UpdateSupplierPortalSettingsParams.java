// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * UpdateSupplierPortalSettingsParams: los campos de «Cambiar la configuración del portal».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateSupplierPortalSettingsParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * true lo enciende (los proveedores entran, suben facturas y documentos); false lo pausa (nada se borra).
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * El mensaje que ven los proveedores al entrar.
     */
    @JsonProperty("welcome_message")
    private String welcomeMessage;

    /**
     * El correo para dudas de pagos.
     */
    @JsonProperty("contact_email")
    private String contactEmail;

    /**
     * Las reglas que cambian, con los nombres de GET (poMode, tolerance, payTerms, checks…): lo que no mande se queda; se revisan como en la app.
     */
    @JsonProperty("rules")
    private Map<String, Object> rules;

    /**
     * Agrega un conjunto listo de requisitos: basico (constancia y opinión 32-D…), repse o mercancia.
     * <p>
     * Valores: basico, repse, mercancia.
     */
    @JsonProperty("template")
    private String template;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateSupplierPortalSettingsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * true lo enciende (los proveedores entran, suben facturas y documentos); false lo pausa (nada se borra).
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public UpdateSupplierPortalSettingsParams setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * El mensaje que ven los proveedores al entrar.
     */
    public String getWelcomeMessage() {
        return welcomeMessage;
    }

    public UpdateSupplierPortalSettingsParams setWelcomeMessage(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
        return this;
    }

    /**
     * El correo para dudas de pagos.
     */
    public String getContactEmail() {
        return contactEmail;
    }

    public UpdateSupplierPortalSettingsParams setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
        return this;
    }

    /**
     * Las reglas que cambian, con los nombres de GET (poMode, tolerance, payTerms, checks…): lo que no mande se queda; se revisan como en la app.
     */
    public Map<String, Object> getRules() {
        return rules;
    }

    public UpdateSupplierPortalSettingsParams setRules(Map<String, Object> rules) {
        this.rules = rules;
        return this;
    }

    /**
     * Agrega un conjunto listo de requisitos: basico (constancia y opinión 32-D…), repse o mercancia.
     * <p>
     * Valores: basico, repse, mercancia.
     */
    public String getTemplate() {
        return template;
    }

    public UpdateSupplierPortalSettingsParams setTemplate(String template) {
        this.template = template;
        return this;
    }
}
