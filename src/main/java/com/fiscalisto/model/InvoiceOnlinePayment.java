// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * InvoiceOnlinePayment: El cobro en línea de una factura y si ahora se puede pagar en línea.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceOnlinePayment {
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
     * La factura (inv_…).
     */
    @JsonProperty("invoice")
    private StringOr<Invoice> invoice;

    /**
     * Lo que se eligió para esta factura.
     * <p>
     * Valores: auto, allow, off, stripe, mercadopago.
     */
    @JsonProperty("mode")
    private String mode;

    /**
     * Si ahora se puede pagar con Stripe.
     */
    @JsonProperty("stripe")
    private Boolean stripe;

    /**
     * Si ahora se puede pagar con Mercado Pago.
     */
    @JsonProperty("mercadopago")
    private Boolean mercadopago;

    /**
     * Por qué, en pocas palabras.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public InvoiceOnlinePayment setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public InvoiceOnlinePayment setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InvoiceOnlinePayment setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public InvoiceOnlinePayment setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public InvoiceOnlinePayment setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * La factura (inv_…).
     */
    public StringOr<Invoice> getInvoice() {
        return invoice;
    }

    public InvoiceOnlinePayment setInvoice(StringOr<Invoice> invoice) {
        this.invoice = invoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InvoiceOnlinePayment setInvoice(String id) {
        return setInvoice(StringOr.<Invoice>id(id));
    }

    @JsonIgnore
    public InvoiceOnlinePayment setInvoice(Invoice invoice) {
        return setInvoice(StringOr.of(invoice));
    }

    /**
     * Lo que se eligió para esta factura.
     * <p>
     * Valores: auto, allow, off, stripe, mercadopago.
     */
    public String getMode() {
        return mode;
    }

    public InvoiceOnlinePayment setMode(String mode) {
        this.mode = mode;
        return this;
    }

    /**
     * Si ahora se puede pagar con Stripe.
     */
    public Boolean getStripe() {
        return stripe;
    }

    public InvoiceOnlinePayment setStripe(Boolean stripe) {
        this.stripe = stripe;
        return this;
    }

    /**
     * Si ahora se puede pagar con Mercado Pago.
     */
    public Boolean getMercadopago() {
        return mercadopago;
    }

    public InvoiceOnlinePayment setMercadopago(Boolean mercadopago) {
        this.mercadopago = mercadopago;
        return this;
    }

    /**
     * Por qué, en pocas palabras.
     */
    public String getReason() {
        return reason;
    }

    public InvoiceOnlinePayment setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
