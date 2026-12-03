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
 * PendingItem: Algo que ya pasó y necesita una factura o una decisión (Pendientes en la app), con por qué y su siguiente paso.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PendingItem {
    /**
     * Su clave (draft:…, quote:…, inpc:…): para esconderlo.
     */
    @JsonProperty("id")
    private String id;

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
     * Qué es: recurring un borrador de una recurrente, approved uno que el cliente aprobó, repeat un cliente que toca facturar, data datos fiscales que mandó, recurring_error una recurrente que falló, quote una cotización aceptada, portal_payment un pago que reportó, portal_correction una corrección que pidió, scheduled un borrador programado, global una factura global de tickets, inpc un ajuste por INPC, advance_note una nota de aplicación de anticipo que falta.
     * <p>
     * Valores: recurring, approved, repeat, data, recurring_error, quote, portal_payment, portal_correction, scheduled, global, inpc, advance_note.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * ready listo para hacerse, ask espera una decisión suya, waiting espera al cliente, scheduled se timbra solo, suggested una sugerencia.
     * <p>
     * Valores: ready, ask, waiting, scheduled, suggested.
     */
    @JsonProperty("group")
    private String group;

    /**
     * Cuándo o por qué apareció.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Qué es, en una línea.
     */
    @JsonProperty("title")
    private String title;

    /**
     * Por qué se lo proponemos.
     */
    @JsonProperty("why")
    private String why;

    /**
     * Cuánto, o null.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * El cliente, o null.
     */
    @JsonProperty("customer")
    private PendingItemCustomer customer;

    /**
     * Los conceptos del pendiente.
     */
    @JsonProperty("lines")
    private List<PendingItemLine> lines;

    /**
     * El borrador (inv_…): se timbra con POST /v1/invoices/{id}/stamp.
     */
    @JsonProperty("invoice")
    private StringOr<Invoice> invoice;

    /**
     * Su factura recurrente (rin_…), o null.
     */
    @JsonProperty("recurring_invoice")
    private StringOr<RecurringInvoice> recurringInvoice;

    /**
     * La cotización aceptada (quo_…), o null.
     */
    @JsonProperty("quote")
    private StringOr<Quote> quote;

    /**
     * El ajuste por INPC (ipa_…): se decide con POST /v1/inpc_adjustments/{id}/accept o …/keep.
     */
    @JsonProperty("inpc_adjustment")
    private String inpcAdjustment;

    /**
     * Cuándo se timbra solo, si está programado.
     */
    @JsonProperty("scheduled_at")
    private String scheduledAt;

    /**
     * Por qué falló su timbrado programado, o null.
     */
    @JsonProperty("error")
    private String error;

    /**
     * Si se puede esconder (POST /v1/pending_items/{id}/dismiss).
     */
    @JsonProperty("dismissible")
    private Boolean dismissible;

    /**
     * Solo al esconderlo: hasta cuándo.
     * <p>
     * Valores: next_month, one_week.
     */
    @JsonProperty("dismissed_until")
    private String dismissedUntil;

    /**
     * Su clave (draft:…, quote:…, inpc:…): para esconderlo.
     */
    public String getId() {
        return id;
    }

    public PendingItem setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PendingItem setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PendingItem setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PendingItem setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PendingItem setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PendingItem setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Qué es: recurring un borrador de una recurrente, approved uno que el cliente aprobó, repeat un cliente que toca facturar, data datos fiscales que mandó, recurring_error una recurrente que falló, quote una cotización aceptada, portal_payment un pago que reportó, portal_correction una corrección que pidió, scheduled un borrador programado, global una factura global de tickets, inpc un ajuste por INPC, advance_note una nota de aplicación de anticipo que falta.
     * <p>
     * Valores: recurring, approved, repeat, data, recurring_error, quote, portal_payment, portal_correction, scheduled, global, inpc, advance_note.
     */
    public String getKind() {
        return kind;
    }

    public PendingItem setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * ready listo para hacerse, ask espera una decisión suya, waiting espera al cliente, scheduled se timbra solo, suggested una sugerencia.
     * <p>
     * Valores: ready, ask, waiting, scheduled, suggested.
     */
    public String getGroup() {
        return group;
    }

    public PendingItem setGroup(String group) {
        this.group = group;
        return this;
    }

    /**
     * Cuándo o por qué apareció.
     */
    public String getLabel() {
        return label;
    }

    public PendingItem setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Qué es, en una línea.
     */
    public String getTitle() {
        return title;
    }

    public PendingItem setTitle(String title) {
        this.title = title;
        return this;
    }

    /**
     * Por qué se lo proponemos.
     */
    public String getWhy() {
        return why;
    }

    public PendingItem setWhy(String why) {
        this.why = why;
        return this;
    }

    /**
     * Cuánto, o null.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PendingItem setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PendingItem setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    public String getCurrency() {
        return currency;
    }

    public PendingItem setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * El cliente, o null.
     */
    public PendingItemCustomer getCustomer() {
        return customer;
    }

    public PendingItem setCustomer(PendingItemCustomer customer) {
        this.customer = customer;
        return this;
    }

    /**
     * Los conceptos del pendiente.
     */
    public List<PendingItemLine> getLines() {
        return lines;
    }

    public PendingItem setLines(List<PendingItemLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * El borrador (inv_…): se timbra con POST /v1/invoices/{id}/stamp.
     */
    public StringOr<Invoice> getInvoice() {
        return invoice;
    }

    public PendingItem setInvoice(StringOr<Invoice> invoice) {
        this.invoice = invoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PendingItem setInvoice(String id) {
        return setInvoice(StringOr.<Invoice>id(id));
    }

    @JsonIgnore
    public PendingItem setInvoice(Invoice invoice) {
        return setInvoice(StringOr.of(invoice));
    }

    /**
     * Su factura recurrente (rin_…), o null.
     */
    public StringOr<RecurringInvoice> getRecurringInvoice() {
        return recurringInvoice;
    }

    public PendingItem setRecurringInvoice(StringOr<RecurringInvoice> recurringInvoice) {
        this.recurringInvoice = recurringInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PendingItem setRecurringInvoice(String id) {
        return setRecurringInvoice(StringOr.<RecurringInvoice>id(id));
    }

    @JsonIgnore
    public PendingItem setRecurringInvoice(RecurringInvoice recurringInvoice) {
        return setRecurringInvoice(StringOr.of(recurringInvoice));
    }

    /**
     * La cotización aceptada (quo_…), o null.
     */
    public StringOr<Quote> getQuote() {
        return quote;
    }

    public PendingItem setQuote(StringOr<Quote> quote) {
        this.quote = quote;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PendingItem setQuote(String id) {
        return setQuote(StringOr.<Quote>id(id));
    }

    @JsonIgnore
    public PendingItem setQuote(Quote quote) {
        return setQuote(StringOr.of(quote));
    }

    /**
     * El ajuste por INPC (ipa_…): se decide con POST /v1/inpc_adjustments/{id}/accept o …/keep.
     */
    public String getInpcAdjustment() {
        return inpcAdjustment;
    }

    public PendingItem setInpcAdjustment(String inpcAdjustment) {
        this.inpcAdjustment = inpcAdjustment;
        return this;
    }

    /**
     * Cuándo se timbra solo, si está programado.
     */
    public String getScheduledAt() {
        return scheduledAt;
    }

    public PendingItem setScheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
        return this;
    }

    /**
     * Por qué falló su timbrado programado, o null.
     */
    public String getError() {
        return error;
    }

    public PendingItem setError(String error) {
        this.error = error;
        return this;
    }

    /**
     * Si se puede esconder (POST /v1/pending_items/{id}/dismiss).
     */
    public Boolean getDismissible() {
        return dismissible;
    }

    public PendingItem setDismissible(Boolean dismissible) {
        this.dismissible = dismissible;
        return this;
    }

    /**
     * Solo al esconderlo: hasta cuándo.
     * <p>
     * Valores: next_month, one_week.
     */
    public String getDismissedUntil() {
        return dismissedUntil;
    }

    public PendingItem setDismissedUntil(String dismissedUntil) {
        this.dismissedUntil = dismissedUntil;
        return this;
    }
}
