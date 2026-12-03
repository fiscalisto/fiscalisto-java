// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * LinkPurchaseOrderInvoiceParams: los campos de «Vincular una factura a una orden».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LinkPurchaseOrderInvoiceParams {
    /**
     * El folio fiscal de una factura recibida del proveedor de la orden a su RFC (GET /v1/purchase_orders/{id}/linkable_invoices).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * El folio fiscal de una factura recibida del proveedor de la orden a su RFC (GET /v1/purchase_orders/{id}/linkable_invoices).
     * <p>
     * Obligatorio.
     */
    public String getUuid() {
        return uuid;
    }

    public LinkPurchaseOrderInvoiceParams setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
}
