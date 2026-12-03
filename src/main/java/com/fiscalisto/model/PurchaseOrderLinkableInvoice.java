// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PurchaseOrderLinkableInvoice: Una factura recibida del proveedor de la orden (de 90 días antes de la orden en adelante) que se puede vincular a ella.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderLinkableInvoice {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * Su folio fiscal.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * Qué es, como en PurchaseOrderInvoice.
     * <p>
     * Valores: advance, invoice, advance_application, credit_note.
     */
    @JsonProperty("type")
    private String type;

    /**
     * Con IVA.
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
     * La orden (pur_…) de la que ya es, si es de otra: no se puede vincular a esta.
     */
    @JsonProperty("other_purchase_order")
    private String otherPurchaseOrder;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderLinkableInvoice setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Su folio fiscal.
     */
    public String getUuid() {
        return uuid;
    }

    public PurchaseOrderLinkableInvoice setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * Qué es, como en PurchaseOrderInvoice.
     * <p>
     * Valores: advance, invoice, advance_application, credit_note.
     */
    public String getType() {
        return type;
    }

    public PurchaseOrderLinkableInvoice setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Con IVA.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PurchaseOrderLinkableInvoice setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderLinkableInvoice setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Su fecha (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public PurchaseOrderLinkableInvoice setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Su serie y folio.
     */
    public String getSeriesFolio() {
        return seriesFolio;
    }

    public PurchaseOrderLinkableInvoice setSeriesFolio(String seriesFolio) {
        this.seriesFolio = seriesFolio;
        return this;
    }

    /**
     * La orden (pur_…) de la que ya es, si es de otra: no se puede vincular a esta.
     */
    public String getOtherPurchaseOrder() {
        return otherPurchaseOrder;
    }

    public PurchaseOrderLinkableInvoice setOtherPurchaseOrder(String otherPurchaseOrder) {
        this.otherPurchaseOrder = otherPurchaseOrder;
        return this;
    }
}
