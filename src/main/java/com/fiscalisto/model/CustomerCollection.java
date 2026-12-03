// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * CustomerCollection: La cobranza de un cliente: si se le recuerda, si está en pausa y cómo puede pagar en línea.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerCollection {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El cliente (cus_…).
     */
    @JsonProperty("customer")
    private StringOr<Customer> customer;

    /**
     * RFC (Rfc), 12 caracteres una persona moral y 13 una física.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * auto: la cobranza automática le recuerda; off: nunca.
     * <p>
     * Valores: auto, off.
     */
    @JsonProperty("reminders")
    private String reminders;

    /**
     * Sin recordatorios hasta este día, o null.
     */
    @JsonProperty("paused_until")
    private String pausedUntil;

    /**
     * Sus días de crédito; null: los de su grupo o los de la empresa.
     */
    @JsonProperty("credit_days")
    private Long creditDays;

    /**
     * Su cobro en línea: auto las reglas del emisor, off solo SPEI, always todos los procesadores, stripe o mercadopago solo ese.
     * <p>
     * Valores: auto, off, always, stripe, mercadopago.
     */
    @JsonProperty("online_payments")
    private String onlinePayments;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public CustomerCollection setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public CustomerCollection setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CustomerCollection setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public CustomerCollection setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public CustomerCollection setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El cliente (cus_…).
     */
    public StringOr<Customer> getCustomer() {
        return customer;
    }

    public CustomerCollection setCustomer(StringOr<Customer> customer) {
        this.customer = customer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CustomerCollection setCustomer(String id) {
        return setCustomer(StringOr.<Customer>id(id));
    }

    @JsonIgnore
    public CustomerCollection setCustomer(Customer customer) {
        return setCustomer(StringOr.of(customer));
    }

    /**
     * RFC (Rfc), 12 caracteres una persona moral y 13 una física.
     */
    public String getTaxId() {
        return taxId;
    }

    public CustomerCollection setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * auto: la cobranza automática le recuerda; off: nunca.
     * <p>
     * Valores: auto, off.
     */
    public String getReminders() {
        return reminders;
    }

    public CustomerCollection setReminders(String reminders) {
        this.reminders = reminders;
        return this;
    }

    /**
     * Sin recordatorios hasta este día, o null.
     */
    public String getPausedUntil() {
        return pausedUntil;
    }

    public CustomerCollection setPausedUntil(String pausedUntil) {
        this.pausedUntil = pausedUntil;
        return this;
    }

    /**
     * Sus días de crédito; null: los de su grupo o los de la empresa.
     */
    public Long getCreditDays() {
        return creditDays;
    }

    public CustomerCollection setCreditDays(Long creditDays) {
        this.creditDays = creditDays;
        return this;
    }

    @JsonIgnore
    public CustomerCollection setCreditDays(long creditDays) {
        return setCreditDays(Long.valueOf(creditDays));
    }

    /**
     * Su cobro en línea: auto las reglas del emisor, off solo SPEI, always todos los procesadores, stripe o mercadopago solo ese.
     * <p>
     * Valores: auto, off, always, stripe, mercadopago.
     */
    public String getOnlinePayments() {
        return onlinePayments;
    }

    public CustomerCollection setOnlinePayments(String onlinePayments) {
        this.onlinePayments = onlinePayments;
        return this;
    }
}
