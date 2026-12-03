// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseOrderPaymentPlan: El plan de pagos de una orden de compra: en cuántas partes la factura el proveedor, cuándo se paga cada una y cuánto lleva facturado.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderPaymentPlan {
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
     * La orden (pur_…).
     */
    @JsonProperty("purchase_order")
    private String purchaseOrder;

    /**
     * La moneda de la orden.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * El total de la orden.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Sus pagos, en orden; [] sin plan (se factura y paga conforme llega).
     */
    @JsonProperty("steps")
    private List<PurchaseOrderPaymentPlanStep> steps;

    /**
     * Lo facturado de la orden (sin anticipos aplicados ni notas).
     */
    @JsonProperty("invoiced")
    private BigDecimal invoiced;

    /**
     * Lo que falta por facturar.
     */
    @JsonProperty("pending")
    private BigDecimal pending;

    /**
     * Lo facturado de más (p. ej. la factura del total que espera su aplicación).
     */
    @JsonProperty("over")
    private BigDecimal over;

    /**
     * Anticipos que la factura del total relaciona con 07 y aún no aplica un egreso.
     */
    @JsonProperty("advances_awaiting_application")
    private List<PurchaseOrderPaymentPlanAdvancesAwaitingApplicationItem> advancesAwaitingApplication;

    /**
     * Los CFDI de la orden.
     */
    @JsonProperty("invoices")
    private List<PurchaseOrderInvoice> invoices;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderPaymentPlan setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PurchaseOrderPaymentPlan setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * La orden (pur_…).
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public PurchaseOrderPaymentPlan setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }

    /**
     * La moneda de la orden.
     */
    public String getCurrency() {
        return currency;
    }

    public PurchaseOrderPaymentPlan setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * El total de la orden.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PurchaseOrderPaymentPlan setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlan setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Sus pagos, en orden; [] sin plan (se factura y paga conforme llega).
     */
    public List<PurchaseOrderPaymentPlanStep> getSteps() {
        return steps;
    }

    public PurchaseOrderPaymentPlan setSteps(List<PurchaseOrderPaymentPlanStep> steps) {
        this.steps = steps;
        return this;
    }

    /**
     * Lo facturado de la orden (sin anticipos aplicados ni notas).
     */
    public BigDecimal getInvoiced() {
        return invoiced;
    }

    public PurchaseOrderPaymentPlan setInvoiced(BigDecimal invoiced) {
        this.invoiced = invoiced;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlan setInvoiced(double invoiced) {
        return setInvoiced(BigDecimal.valueOf(invoiced));
    }

    /**
     * Lo que falta por facturar.
     */
    public BigDecimal getPending() {
        return pending;
    }

    public PurchaseOrderPaymentPlan setPending(BigDecimal pending) {
        this.pending = pending;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlan setPending(double pending) {
        return setPending(BigDecimal.valueOf(pending));
    }

    /**
     * Lo facturado de más (p. ej. la factura del total que espera su aplicación).
     */
    public BigDecimal getOver() {
        return over;
    }

    public PurchaseOrderPaymentPlan setOver(BigDecimal over) {
        this.over = over;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderPaymentPlan setOver(double over) {
        return setOver(BigDecimal.valueOf(over));
    }

    /**
     * Anticipos que la factura del total relaciona con 07 y aún no aplica un egreso.
     */
    public List<PurchaseOrderPaymentPlanAdvancesAwaitingApplicationItem> getAdvancesAwaitingApplication() {
        return advancesAwaitingApplication;
    }

    public PurchaseOrderPaymentPlan setAdvancesAwaitingApplication(List<PurchaseOrderPaymentPlanAdvancesAwaitingApplicationItem> advancesAwaitingApplication) {
        this.advancesAwaitingApplication = advancesAwaitingApplication;
        return this;
    }

    /**
     * Los CFDI de la orden.
     */
    public List<PurchaseOrderInvoice> getInvoices() {
        return invoices;
    }

    public PurchaseOrderPaymentPlan setInvoices(List<PurchaseOrderInvoice> invoices) {
        this.invoices = invoices;
        return this;
    }
}
