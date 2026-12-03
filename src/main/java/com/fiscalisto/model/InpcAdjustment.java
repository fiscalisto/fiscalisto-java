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
 * InpcAdjustment: El ajuste anual por INPC de una factura recurrente, por decidir: aceptarlo, cambiarlo o mantener el precio.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InpcAdjustment {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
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
     * La factura recurrente (rin_…).
     */
    @JsonProperty("recurring_invoice")
    private StringOr<RecurringInvoice> recurringInvoice;

    /**
     * El nombre de la recurrente.
     */
    @JsonProperty("name")
    private String name;

    /**
     * proposed: el ajuste calculado, por decidir; waiting_for_index: falta el INPC (acéptelo con factor); applied: aceptado; kept: se mantuvo el precio.
     * <p>
     * Valores: proposed, waiting_for_index, applied, kept.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El cliente.
     */
    @JsonProperty("customer")
    private InpcAdjustmentCustomer customer;

    /**
     * La fecha de la factura que sube.
     */
    @JsonProperty("invoice_date")
    private String invoiceDate;

    /**
     * El importe antes de impuestos, antes del ajuste.
     */
    @JsonProperty("old_amount")
    private BigDecimal oldAmount;

    /**
     * El importe nuevo antes de impuestos.
     */
    @JsonProperty("new_amount")
    private BigDecimal newAmount;

    /**
     * El total nuevo con impuestos.
     */
    @JsonProperty("new_total")
    private BigDecimal newTotal;

    /**
     * Cuánto sube, en %.
     */
    @JsonProperty("percent")
    private BigDecimal percent;

    /**
     * El factor de actualización.
     */
    @JsonProperty("factor")
    private BigDecimal factor;

    /**
     * El INPC base, AAAA-MM.
     */
    @JsonProperty("base_period")
    private String basePeriod;

    /**
     * El INPC más reciente usado, AAAA-MM.
     */
    @JsonProperty("latest_period")
    private String latestPeriod;

    /**
     * El ajuste en una línea.
     */
    @JsonProperty("headline")
    private String headline;

    /**
     * Cómo se calculó, línea por línea.
     */
    @JsonProperty("explanation")
    private List<String> explanation;

    /**
     * Al aceptarlo: por qué no se pudo avisar al cliente, o null.
     */
    @JsonProperty("customer_notice_error")
    private String customerNoticeError;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public InpcAdjustment setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public InpcAdjustment setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public InpcAdjustment setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public InpcAdjustment setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InpcAdjustment setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public InpcAdjustment setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * La factura recurrente (rin_…).
     */
    public StringOr<RecurringInvoice> getRecurringInvoice() {
        return recurringInvoice;
    }

    public InpcAdjustment setRecurringInvoice(StringOr<RecurringInvoice> recurringInvoice) {
        this.recurringInvoice = recurringInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InpcAdjustment setRecurringInvoice(String id) {
        return setRecurringInvoice(StringOr.<RecurringInvoice>id(id));
    }

    @JsonIgnore
    public InpcAdjustment setRecurringInvoice(RecurringInvoice recurringInvoice) {
        return setRecurringInvoice(StringOr.of(recurringInvoice));
    }

    /**
     * El nombre de la recurrente.
     */
    public String getName() {
        return name;
    }

    public InpcAdjustment setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * proposed: el ajuste calculado, por decidir; waiting_for_index: falta el INPC (acéptelo con factor); applied: aceptado; kept: se mantuvo el precio.
     * <p>
     * Valores: proposed, waiting_for_index, applied, kept.
     */
    public String getStatus() {
        return status;
    }

    public InpcAdjustment setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El cliente.
     */
    public InpcAdjustmentCustomer getCustomer() {
        return customer;
    }

    public InpcAdjustment setCustomer(InpcAdjustmentCustomer customer) {
        this.customer = customer;
        return this;
    }

    /**
     * La fecha de la factura que sube.
     */
    public String getInvoiceDate() {
        return invoiceDate;
    }

    public InpcAdjustment setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
        return this;
    }

    /**
     * El importe antes de impuestos, antes del ajuste.
     */
    public BigDecimal getOldAmount() {
        return oldAmount;
    }

    public InpcAdjustment setOldAmount(BigDecimal oldAmount) {
        this.oldAmount = oldAmount;
        return this;
    }

    @JsonIgnore
    public InpcAdjustment setOldAmount(double oldAmount) {
        return setOldAmount(BigDecimal.valueOf(oldAmount));
    }

    /**
     * El importe nuevo antes de impuestos.
     */
    public BigDecimal getNewAmount() {
        return newAmount;
    }

    public InpcAdjustment setNewAmount(BigDecimal newAmount) {
        this.newAmount = newAmount;
        return this;
    }

    @JsonIgnore
    public InpcAdjustment setNewAmount(double newAmount) {
        return setNewAmount(BigDecimal.valueOf(newAmount));
    }

    /**
     * El total nuevo con impuestos.
     */
    public BigDecimal getNewTotal() {
        return newTotal;
    }

    public InpcAdjustment setNewTotal(BigDecimal newTotal) {
        this.newTotal = newTotal;
        return this;
    }

    @JsonIgnore
    public InpcAdjustment setNewTotal(double newTotal) {
        return setNewTotal(BigDecimal.valueOf(newTotal));
    }

    /**
     * Cuánto sube, en %.
     */
    public BigDecimal getPercent() {
        return percent;
    }

    public InpcAdjustment setPercent(BigDecimal percent) {
        this.percent = percent;
        return this;
    }

    @JsonIgnore
    public InpcAdjustment setPercent(double percent) {
        return setPercent(BigDecimal.valueOf(percent));
    }

    /**
     * El factor de actualización.
     */
    public BigDecimal getFactor() {
        return factor;
    }

    public InpcAdjustment setFactor(BigDecimal factor) {
        this.factor = factor;
        return this;
    }

    @JsonIgnore
    public InpcAdjustment setFactor(double factor) {
        return setFactor(BigDecimal.valueOf(factor));
    }

    /**
     * El INPC base, AAAA-MM.
     */
    public String getBasePeriod() {
        return basePeriod;
    }

    public InpcAdjustment setBasePeriod(String basePeriod) {
        this.basePeriod = basePeriod;
        return this;
    }

    /**
     * El INPC más reciente usado, AAAA-MM.
     */
    public String getLatestPeriod() {
        return latestPeriod;
    }

    public InpcAdjustment setLatestPeriod(String latestPeriod) {
        this.latestPeriod = latestPeriod;
        return this;
    }

    /**
     * El ajuste en una línea.
     */
    public String getHeadline() {
        return headline;
    }

    public InpcAdjustment setHeadline(String headline) {
        this.headline = headline;
        return this;
    }

    /**
     * Cómo se calculó, línea por línea.
     */
    public List<String> getExplanation() {
        return explanation;
    }

    public InpcAdjustment setExplanation(List<String> explanation) {
        this.explanation = explanation;
        return this;
    }

    /**
     * Al aceptarlo: por qué no se pudo avisar al cliente, o null.
     */
    public String getCustomerNoticeError() {
        return customerNoticeError;
    }

    public InpcAdjustment setCustomerNoticeError(String customerNoticeError) {
        this.customerNoticeError = customerNoticeError;
        return this;
    }
}
