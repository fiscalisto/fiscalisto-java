// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;

/**
 * PosSale: Una venta de Punto de venta: su ticket, con los totales, impuestos y existencias como si se cobrara en la caja.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosSale {
    /**
     * La venta: su `ticket_id` al devolverla (POST /v1/pos/sessions/{id}/returns).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_sale`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) que vendió.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Su ticket (tkt_…): se ve en GET /v1/tickets/{id} y se factura a un cliente con POST /v1/tickets/{id}/invoice.
     */
    @JsonProperty("ticket")
    private StringOr<Ticket> ticket;

    /**
     * El turno donde se cobró.
     */
    @JsonProperty("session_id")
    private String sessionId;

    /**
     * La caja del turno.
     */
    @JsonProperty("register_id")
    private String registerId;

    /**
     * Folio del ticket.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * Código del ticket con su dígito verificador: con él se factura.
     */
    @JsonProperty("code")
    private String code;

    /**
     * Cuándo se vendió.
     */
    @JsonProperty("sold_at")
    private String soldAt;

    /**
     * RFC del cliente.
     */
    @JsonProperty("customer_tax_id")
    private String customerTaxId;

    /**
     * Nombre del cliente.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * Correo del cliente.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * Los renglones, con los precios e impuestos de la caja.
     */
    @JsonProperty("lines")
    private List<PosSaleLine> lines;

    /**
     * Suma sin impuestos.
     */
    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    /**
     * Descuentos, con impuestos.
     */
    @JsonProperty("discount_total")
    private BigDecimal discountTotal;

    /**
     * IEPS trasladado.
     */
    @JsonProperty("ieps_total")
    private BigDecimal iepsTotal;

    /**
     * IVA trasladado.
     */
    @JsonProperty("iva_total")
    private BigDecimal ivaTotal;

    /**
     * Impuestos locales.
     */
    @JsonProperty("local_tax_total")
    private BigDecimal localTaxTotal;

    /**
     * Total de la venta (sin propina).
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Propina.
     */
    @JsonProperty("tip")
    private BigDecimal tip;

    /**
     * Cómo se pagó.
     */
    @JsonProperty("payments")
    private List<PosSalePayment> payments;

    /**
     * Lo que entregó el cliente en total.
     */
    @JsonProperty("amount_tendered")
    private BigDecimal amountTendered;

    /**
     * El cambio.
     */
    @JsonProperty("change")
    private BigDecimal change;

    /**
     * La liga para que el cliente facture el ticket en el portal de autofactura, o null si el emisor no lo tiene.
     */
    @JsonProperty("self_invoice_url")
    private String selfInvoiceUrl;

    /**
     * A quién se mandó el ticket por correo (receipt_email), o null.
     */
    @JsonProperty("receipt_emailed_to")
    private String receiptEmailedTo;

    /**
     * Si se pidió receipt_email y no se pudo mandar, por qué (la venta queda hecha).
     */
    @JsonProperty("receipt_email_error")
    private String receiptEmailError;

    /**
     * La venta: su `ticket_id` al devolverla (POST /v1/pos/sessions/{id}/returns).
     */
    public String getId() {
        return id;
    }

    public PosSale setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_sale`).
     */
    public String getObject() {
        return object;
    }

    public PosSale setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosSale setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) que vendió.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosSale setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosSale setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosSale setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Su ticket (tkt_…): se ve en GET /v1/tickets/{id} y se factura a un cliente con POST /v1/tickets/{id}/invoice.
     */
    public StringOr<Ticket> getTicket() {
        return ticket;
    }

    public PosSale setTicket(StringOr<Ticket> ticket) {
        this.ticket = ticket;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosSale setTicket(String id) {
        return setTicket(StringOr.<Ticket>id(id));
    }

    @JsonIgnore
    public PosSale setTicket(Ticket ticket) {
        return setTicket(StringOr.of(ticket));
    }

    /**
     * El turno donde se cobró.
     */
    public String getSessionId() {
        return sessionId;
    }

    public PosSale setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    /**
     * La caja del turno.
     */
    public String getRegisterId() {
        return registerId;
    }

    public PosSale setRegisterId(String registerId) {
        this.registerId = registerId;
        return this;
    }

    /**
     * Folio del ticket.
     */
    public String getFolio() {
        return folio;
    }

    public PosSale setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * Código del ticket con su dígito verificador: con él se factura.
     */
    public String getCode() {
        return code;
    }

    public PosSale setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Cuándo se vendió.
     */
    public String getSoldAt() {
        return soldAt;
    }

    public PosSale setSoldAt(String soldAt) {
        this.soldAt = soldAt;
        return this;
    }

    /**
     * RFC del cliente.
     */
    public String getCustomerTaxId() {
        return customerTaxId;
    }

    public PosSale setCustomerTaxId(String customerTaxId) {
        this.customerTaxId = customerTaxId;
        return this;
    }

    /**
     * Nombre del cliente.
     */
    public String getCustomerName() {
        return customerName;
    }

    public PosSale setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * Correo del cliente.
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    public PosSale setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        return this;
    }

    /**
     * Los renglones, con los precios e impuestos de la caja.
     */
    public List<PosSaleLine> getLines() {
        return lines;
    }

    public PosSale setLines(List<PosSaleLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Suma sin impuestos.
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public PosSale setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
        return this;
    }

    @JsonIgnore
    public PosSale setSubtotal(double subtotal) {
        return setSubtotal(BigDecimal.valueOf(subtotal));
    }

    /**
     * Descuentos, con impuestos.
     */
    public BigDecimal getDiscountTotal() {
        return discountTotal;
    }

    public PosSale setDiscountTotal(BigDecimal discountTotal) {
        this.discountTotal = discountTotal;
        return this;
    }

    @JsonIgnore
    public PosSale setDiscountTotal(double discountTotal) {
        return setDiscountTotal(BigDecimal.valueOf(discountTotal));
    }

    /**
     * IEPS trasladado.
     */
    public BigDecimal getIepsTotal() {
        return iepsTotal;
    }

    public PosSale setIepsTotal(BigDecimal iepsTotal) {
        this.iepsTotal = iepsTotal;
        return this;
    }

    @JsonIgnore
    public PosSale setIepsTotal(double iepsTotal) {
        return setIepsTotal(BigDecimal.valueOf(iepsTotal));
    }

    /**
     * IVA trasladado.
     */
    public BigDecimal getIvaTotal() {
        return ivaTotal;
    }

    public PosSale setIvaTotal(BigDecimal ivaTotal) {
        this.ivaTotal = ivaTotal;
        return this;
    }

    @JsonIgnore
    public PosSale setIvaTotal(double ivaTotal) {
        return setIvaTotal(BigDecimal.valueOf(ivaTotal));
    }

    /**
     * Impuestos locales.
     */
    public BigDecimal getLocalTaxTotal() {
        return localTaxTotal;
    }

    public PosSale setLocalTaxTotal(BigDecimal localTaxTotal) {
        this.localTaxTotal = localTaxTotal;
        return this;
    }

    @JsonIgnore
    public PosSale setLocalTaxTotal(double localTaxTotal) {
        return setLocalTaxTotal(BigDecimal.valueOf(localTaxTotal));
    }

    /**
     * Total de la venta (sin propina).
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PosSale setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PosSale setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Propina.
     */
    public BigDecimal getTip() {
        return tip;
    }

    public PosSale setTip(BigDecimal tip) {
        this.tip = tip;
        return this;
    }

    @JsonIgnore
    public PosSale setTip(double tip) {
        return setTip(BigDecimal.valueOf(tip));
    }

    /**
     * Cómo se pagó.
     */
    public List<PosSalePayment> getPayments() {
        return payments;
    }

    public PosSale setPayments(List<PosSalePayment> payments) {
        this.payments = payments;
        return this;
    }

    /**
     * Lo que entregó el cliente en total.
     */
    public BigDecimal getAmountTendered() {
        return amountTendered;
    }

    public PosSale setAmountTendered(BigDecimal amountTendered) {
        this.amountTendered = amountTendered;
        return this;
    }

    @JsonIgnore
    public PosSale setAmountTendered(double amountTendered) {
        return setAmountTendered(BigDecimal.valueOf(amountTendered));
    }

    /**
     * El cambio.
     */
    public BigDecimal getChange() {
        return change;
    }

    public PosSale setChange(BigDecimal change) {
        this.change = change;
        return this;
    }

    @JsonIgnore
    public PosSale setChange(double change) {
        return setChange(BigDecimal.valueOf(change));
    }

    /**
     * La liga para que el cliente facture el ticket en el portal de autofactura, o null si el emisor no lo tiene.
     */
    public String getSelfInvoiceUrl() {
        return selfInvoiceUrl;
    }

    public PosSale setSelfInvoiceUrl(String selfInvoiceUrl) {
        this.selfInvoiceUrl = selfInvoiceUrl;
        return this;
    }

    /**
     * A quién se mandó el ticket por correo (receipt_email), o null.
     */
    public String getReceiptEmailedTo() {
        return receiptEmailedTo;
    }

    public PosSale setReceiptEmailedTo(String receiptEmailedTo) {
        this.receiptEmailedTo = receiptEmailedTo;
        return this;
    }

    /**
     * Si se pidió receipt_email y no se pudo mandar, por qué (la venta queda hecha).
     */
    public String getReceiptEmailError() {
        return receiptEmailError;
    }

    public PosSale setReceiptEmailError(String receiptEmailError) {
        this.receiptEmailError = receiptEmailError;
        return this;
    }
}
