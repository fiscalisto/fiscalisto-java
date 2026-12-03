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
 * CollectionReminder: Un recordatorio de cobro a un cliente: el que le toca en los próximos días o uno que no salió, con por qué.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionReminder {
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
     * upcoming: le toca en los próximos 14 días; not_sent: le tocaba y no salió.
     * <p>
     * Valores: upcoming, not_sent.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El día en que sale (o en que tocaba), AAAA-MM-DD.
     */
    @JsonProperty("date")
    private String date;

    /**
     * A quién.
     */
    @JsonProperty("customer")
    private CollectionReminderCustomer customer;

    /**
     * Qué mensaje: before_due antes de que venza, due_today el día que vence, overdue ya vencida, thank_you gracias por su pago.
     * <p>
     * Valores: before_due, due_today, overdue, thank_you.
     */
    @JsonProperty("message")
    private String message;

    /**
     * A qué correos sale.
     */
    @JsonProperty("emails")
    private List<String> emails;

    /**
     * El WhatsApp al que se manda a mano (reason whatsapp); si no, null.
     */
    @JsonProperty("whatsapp")
    private String whatsapp;

    /**
     * Lo que debe de las facturas que lista.
     */
    @JsonProperty("amount_due")
    private BigDecimal amountDue;

    /**
     * El vencimiento más antiguo de las que lista.
     */
    @JsonProperty("due_date")
    private String dueDate;

    /**
     * Cuántos días va vencida la más antigua.
     */
    @JsonProperty("days_late")
    private Long daysLate;

    /**
     * Cuántas facturas lista.
     */
    @JsonProperty("invoice_count")
    private Long invoiceCount;

    /**
     * Las facturas que lista (vacía en not_sent).
     */
    @JsonProperty("invoices")
    private List<CollectionReminderInvoice> invoices;

    /**
     * Por qué no sale (o no salió): off no se le recuerda, paused en pausa, no_email sin correo, no_whatsapp sin WhatsApp (Solo WhatsApp), below_minimum debe menos del mínimo, recently se le escribió hace poco, whatsapp se le manda a mano por WhatsApp, no_mail el correo no estaba configurado, failed el envío falló. null: sale.
     * <p>
     * Valores: off, paused, no_email, no_whatsapp, below_minimum, recently, whatsapp, no_mail, failed.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * En pausa hasta este día, o null.
     */
    @JsonProperty("paused_until")
    private String pausedUntil;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public CollectionReminder setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public CollectionReminder setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CollectionReminder setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public CollectionReminder setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public CollectionReminder setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * upcoming: le toca en los próximos 14 días; not_sent: le tocaba y no salió.
     * <p>
     * Valores: upcoming, not_sent.
     */
    public String getStatus() {
        return status;
    }

    public CollectionReminder setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El día en que sale (o en que tocaba), AAAA-MM-DD.
     */
    public String getDate() {
        return date;
    }

    public CollectionReminder setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * A quién.
     */
    public CollectionReminderCustomer getCustomer() {
        return customer;
    }

    public CollectionReminder setCustomer(CollectionReminderCustomer customer) {
        this.customer = customer;
        return this;
    }

    /**
     * Qué mensaje: before_due antes de que venza, due_today el día que vence, overdue ya vencida, thank_you gracias por su pago.
     * <p>
     * Valores: before_due, due_today, overdue, thank_you.
     */
    public String getMessage() {
        return message;
    }

    public CollectionReminder setMessage(String message) {
        this.message = message;
        return this;
    }

    /**
     * A qué correos sale.
     */
    public List<String> getEmails() {
        return emails;
    }

    public CollectionReminder setEmails(List<String> emails) {
        this.emails = emails;
        return this;
    }

    /**
     * El WhatsApp al que se manda a mano (reason whatsapp); si no, null.
     */
    public String getWhatsapp() {
        return whatsapp;
    }

    public CollectionReminder setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
        return this;
    }

    /**
     * Lo que debe de las facturas que lista.
     */
    public BigDecimal getAmountDue() {
        return amountDue;
    }

    public CollectionReminder setAmountDue(BigDecimal amountDue) {
        this.amountDue = amountDue;
        return this;
    }

    @JsonIgnore
    public CollectionReminder setAmountDue(double amountDue) {
        return setAmountDue(BigDecimal.valueOf(amountDue));
    }

    /**
     * El vencimiento más antiguo de las que lista.
     */
    public String getDueDate() {
        return dueDate;
    }

    public CollectionReminder setDueDate(String dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    /**
     * Cuántos días va vencida la más antigua.
     */
    public Long getDaysLate() {
        return daysLate;
    }

    public CollectionReminder setDaysLate(Long daysLate) {
        this.daysLate = daysLate;
        return this;
    }

    @JsonIgnore
    public CollectionReminder setDaysLate(long daysLate) {
        return setDaysLate(Long.valueOf(daysLate));
    }

    /**
     * Cuántas facturas lista.
     */
    public Long getInvoiceCount() {
        return invoiceCount;
    }

    public CollectionReminder setInvoiceCount(Long invoiceCount) {
        this.invoiceCount = invoiceCount;
        return this;
    }

    @JsonIgnore
    public CollectionReminder setInvoiceCount(long invoiceCount) {
        return setInvoiceCount(Long.valueOf(invoiceCount));
    }

    /**
     * Las facturas que lista (vacía en not_sent).
     */
    public List<CollectionReminderInvoice> getInvoices() {
        return invoices;
    }

    public CollectionReminder setInvoices(List<CollectionReminderInvoice> invoices) {
        this.invoices = invoices;
        return this;
    }

    /**
     * Por qué no sale (o no salió): off no se le recuerda, paused en pausa, no_email sin correo, no_whatsapp sin WhatsApp (Solo WhatsApp), below_minimum debe menos del mínimo, recently se le escribió hace poco, whatsapp se le manda a mano por WhatsApp, no_mail el correo no estaba configurado, failed el envío falló. null: sale.
     * <p>
     * Valores: off, paused, no_email, no_whatsapp, below_minimum, recently, whatsapp, no_mail, failed.
     */
    public String getReason() {
        return reason;
    }

    public CollectionReminder setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * En pausa hasta este día, o null.
     */
    public String getPausedUntil() {
        return pausedUntil;
    }

    public CollectionReminder setPausedUntil(String pausedUntil) {
        this.pausedUntil = pausedUntil;
        return this;
    }
}
