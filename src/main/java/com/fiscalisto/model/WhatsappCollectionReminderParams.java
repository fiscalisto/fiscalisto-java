// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsappCollectionReminderParams: los campos de «Mandar un recordatorio por WhatsApp».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WhatsappCollectionReminderParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El RFC del cliente, de un recordatorio de hoy con whatsapp (GET /v1/collection_reminders).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("customer")
    private String customer;

    /**
     * El día del recordatorio, de hoy a 14 días (uno que se movió al lunes, por ejemplo). Por omisión, hoy.
     */
    @JsonProperty("date")
    private String date;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public WhatsappCollectionReminderParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El RFC del cliente, de un recordatorio de hoy con whatsapp (GET /v1/collection_reminders).
     * <p>
     * Obligatorio.
     */
    public String getCustomer() {
        return customer;
    }

    public WhatsappCollectionReminderParams setCustomer(String customer) {
        this.customer = customer;
        return this;
    }

    /**
     * El día del recordatorio, de hoy a 14 días (uno que se movió al lunes, por ejemplo). Por omisión, hoy.
     */
    public String getDate() {
        return date;
    }

    public WhatsappCollectionReminderParams setDate(String date) {
        this.date = date;
        return this;
    }
}
