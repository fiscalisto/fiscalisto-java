// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.Map;

/**
 * SupplierPortalSettings: Cómo está configurado el Portal de proveedores de un RFC (Requisitos y reglas).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierPortalSettings {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Si el portal está encendido.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * El mensaje que ven los proveedores.
     */
    @JsonProperty("welcome_message")
    private String welcomeMessage;

    /**
     * El correo para dudas de pagos.
     */
    @JsonProperty("contact_email")
    private String contactEmail;

    /**
     * Sus reglas como las guarda la app: requireApproval, poMode, tolerance, payReceivedOnly, earlyPayRate, payTerms, checks, usos, metodos, monedas… (guía «Portal de proveedores»).
     */
    @JsonProperty("rules")
    private Map<String, Object> rules;

    /**
     * El enlace de alta abierta, si está encendida.
     */
    @JsonProperty("open_signup_url")
    private String openSignupUrl;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public SupplierPortalSettings setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public SupplierPortalSettings setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public SupplierPortalSettings setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierPortalSettings setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public SupplierPortalSettings setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Si el portal está encendido.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public SupplierPortalSettings setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * El mensaje que ven los proveedores.
     */
    public String getWelcomeMessage() {
        return welcomeMessage;
    }

    public SupplierPortalSettings setWelcomeMessage(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
        return this;
    }

    /**
     * El correo para dudas de pagos.
     */
    public String getContactEmail() {
        return contactEmail;
    }

    public SupplierPortalSettings setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
        return this;
    }

    /**
     * Sus reglas como las guarda la app: requireApproval, poMode, tolerance, payReceivedOnly, earlyPayRate, payTerms, checks, usos, metodos, monedas… (guía «Portal de proveedores»).
     */
    public Map<String, Object> getRules() {
        return rules;
    }

    public SupplierPortalSettings setRules(Map<String, Object> rules) {
        this.rules = rules;
        return this;
    }

    /**
     * El enlace de alta abierta, si está encendida.
     */
    public String getOpenSignupUrl() {
        return openSignupUrl;
    }

    public SupplierPortalSettings setOpenSignupUrl(String openSignupUrl) {
        this.openSignupUrl = openSignupUrl;
        return this;
    }
}
