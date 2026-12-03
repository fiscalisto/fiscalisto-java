// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * InvitePortalSupplierParams: los campos de «Invitar un proveedor al portal».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvitePortalSupplierParams {
    /**
     * El emisor (iss_…) al que se invita.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su RFC, o la clave EXT-… de un proveedor del extranjero (EXT-USA-123456789).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Su nombre (obligatorio para uno del extranjero).
     */
    @JsonProperty("name")
    private String name;

    /**
     * Sus correos: a ellos llega la invitación.
     */
    @JsonProperty("emails")
    private List<String> emails;

    /**
     * true si presta servicios especializados (REPSE): el portal le pide su expediente.
     */
    @JsonProperty("repse")
    private Boolean repse;

    /**
     * true (por omisión): le manda la invitación por correo; false: solo lo da de alta.
     */
    @JsonProperty("send")
    private Boolean send;

    /**
     * Un mensaje suyo en la invitación.
     */
    @JsonProperty("message")
    private String message;

    /**
     * El emisor (iss_…) al que se invita.
     */
    public String getIssuer() {
        return issuer;
    }

    public InvitePortalSupplierParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su RFC, o la clave EXT-… de un proveedor del extranjero (EXT-USA-123456789).
     * <p>
     * Obligatorio.
     */
    public String getTaxId() {
        return taxId;
    }

    public InvitePortalSupplierParams setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre (obligatorio para uno del extranjero).
     */
    public String getName() {
        return name;
    }

    public InvitePortalSupplierParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Sus correos: a ellos llega la invitación.
     */
    public List<String> getEmails() {
        return emails;
    }

    public InvitePortalSupplierParams setEmails(List<String> emails) {
        this.emails = emails;
        return this;
    }

    /**
     * true si presta servicios especializados (REPSE): el portal le pide su expediente.
     */
    public Boolean getRepse() {
        return repse;
    }

    public InvitePortalSupplierParams setRepse(Boolean repse) {
        this.repse = repse;
        return this;
    }

    /**
     * true (por omisión): le manda la invitación por correo; false: solo lo da de alta.
     */
    public Boolean getSend() {
        return send;
    }

    public InvitePortalSupplierParams setSend(Boolean send) {
        this.send = send;
        return this;
    }

    /**
     * Un mensaje suyo en la invitación.
     */
    public String getMessage() {
        return message;
    }

    public InvitePortalSupplierParams setMessage(String message) {
        this.message = message;
        return this;
    }
}
