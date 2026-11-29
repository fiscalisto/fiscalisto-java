// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreatePosLoyaltyAccountParams: los campos de «Inscribir un cliente al programa de lealtad».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosLoyaltyAccountParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Nombre completo del cliente frecuente.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * Correo electrónico del cliente.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * Teléfono del cliente (mínimo 7 dígitos).
     */
    @JsonProperty("customer_phone")
    private String customerPhone;

    /**
     * RFC opcional del cliente.
     */
    @JsonProperty("customer_tax_id")
    private String customerTaxId;

    /**
     * Puntos de bienvenida iniciales (por omisión 0).
     */
    @JsonProperty("initial_points")
    private Long initialPoints;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePosLoyaltyAccountParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Nombre completo del cliente frecuente.
     * <p>
     * Obligatorio.
     */
    public String getCustomerName() {
        return customerName;
    }

    public CreatePosLoyaltyAccountParams setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * Correo electrónico del cliente.
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    public CreatePosLoyaltyAccountParams setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        return this;
    }

    /**
     * Teléfono del cliente (mínimo 7 dígitos).
     */
    public String getCustomerPhone() {
        return customerPhone;
    }

    public CreatePosLoyaltyAccountParams setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
        return this;
    }

    /**
     * RFC opcional del cliente.
     */
    public String getCustomerTaxId() {
        return customerTaxId;
    }

    public CreatePosLoyaltyAccountParams setCustomerTaxId(String customerTaxId) {
        this.customerTaxId = customerTaxId;
        return this;
    }

    /**
     * Puntos de bienvenida iniciales (por omisión 0).
     */
    public Long getInitialPoints() {
        return initialPoints;
    }

    public CreatePosLoyaltyAccountParams setInitialPoints(Long initialPoints) {
        this.initialPoints = initialPoints;
        return this;
    }

    @JsonIgnore
    public CreatePosLoyaltyAccountParams setInitialPoints(long initialPoints) {
        return setInitialPoints(Long.valueOf(initialPoints));
    }
}
