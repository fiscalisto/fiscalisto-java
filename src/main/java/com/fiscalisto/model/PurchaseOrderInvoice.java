// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseOrderInvoice: Un CFDI recibido de una orden de compra: su anticipo, sus facturas, sus aplicaciones de anticipo y notas.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderInvoice {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * La orden (pur_…).
     */
    @JsonProperty("purchase_order")
    private String purchaseOrder;

    /**
     * Su folio fiscal.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * advance: CFDI de anticipo; invoice: factura; advance_application: egreso que aplica un anticipo (relación 07); credit_note: nota de crédito.
     * <p>
     * Valores: advance, invoice, advance_application, credit_note.
     */
    @JsonProperty("type")
    private String type;

    /**
     * Con IVA, en la moneda de la orden (o su parte, si cubre varias órdenes).
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Su fecha (AAAA-MM-DD).
     */
    @JsonProperty("date")
    private String date;

    /**
     * Su serie y folio.
     */
    @JsonProperty("series_folio")
    private String seriesFolio;

    /**
     * PUE o PPD.
     */
    @JsonProperty("payment_method")
    private String paymentMethod;

    /**
     * Su forma de pago del SAT.
     */
    @JsonProperty("payment_form")
    private String paymentForm;

    /**
     * Cómo llegó a la orden: con su recepción, por el Portal de proveedores, la encontró Fiscalisto (anticipos, aplicaciones, servicios con el folio de la orden) o se vinculó a mano. Solo las automatic y manual se desvinculan.
     * <p>
     * Valores: receipt, portal, automatic, manual.
     */
    @JsonProperty("source")
    private String source;

    /**
     * Los anticipos a los que se relaciona con 07.
     */
    @JsonProperty("related_advances")
    private List<String> relatedAdvances;

    /**
     * Lo que le falta según el SAT (Anexo 20, Apéndice 6): método PUE de un anticipo, la forma 30 de una aplicación…
     */
    @JsonProperty("notes")
    private List<String> notes;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderInvoice setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La orden (pur_…).
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public PurchaseOrderInvoice setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }

    /**
     * Su folio fiscal.
     */
    public String getUuid() {
        return uuid;
    }

    public PurchaseOrderInvoice setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * advance: CFDI de anticipo; invoice: factura; advance_application: egreso que aplica un anticipo (relación 07); credit_note: nota de crédito.
     * <p>
     * Valores: advance, invoice, advance_application, credit_note.
     */
    public String getType() {
        return type;
    }

    public PurchaseOrderInvoice setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Con IVA, en la moneda de la orden (o su parte, si cubre varias órdenes).
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PurchaseOrderInvoice setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderInvoice setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Su fecha (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public PurchaseOrderInvoice setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Su serie y folio.
     */
    public String getSeriesFolio() {
        return seriesFolio;
    }

    public PurchaseOrderInvoice setSeriesFolio(String seriesFolio) {
        this.seriesFolio = seriesFolio;
        return this;
    }

    /**
     * PUE o PPD.
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public PurchaseOrderInvoice setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
    }

    /**
     * Su forma de pago del SAT.
     */
    public String getPaymentForm() {
        return paymentForm;
    }

    public PurchaseOrderInvoice setPaymentForm(String paymentForm) {
        this.paymentForm = paymentForm;
        return this;
    }

    /**
     * Cómo llegó a la orden: con su recepción, por el Portal de proveedores, la encontró Fiscalisto (anticipos, aplicaciones, servicios con el folio de la orden) o se vinculó a mano. Solo las automatic y manual se desvinculan.
     * <p>
     * Valores: receipt, portal, automatic, manual.
     */
    public String getSource() {
        return source;
    }

    public PurchaseOrderInvoice setSource(String source) {
        this.source = source;
        return this;
    }

    /**
     * Los anticipos a los que se relaciona con 07.
     */
    public List<String> getRelatedAdvances() {
        return relatedAdvances;
    }

    public PurchaseOrderInvoice setRelatedAdvances(List<String> relatedAdvances) {
        this.relatedAdvances = relatedAdvances;
        return this;
    }

    /**
     * Lo que le falta según el SAT (Anexo 20, Apéndice 6): método PUE de un anticipo, la forma 30 de una aplicación…
     */
    public List<String> getNotes() {
        return notes;
    }

    public PurchaseOrderInvoice setNotes(List<String> notes) {
        this.notes = notes;
        return this;
    }
}
