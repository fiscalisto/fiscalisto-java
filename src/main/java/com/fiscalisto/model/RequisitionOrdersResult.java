// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * RequisitionOrdersResult: Las órdenes de compra que salieron de unas requisiciones.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RequisitionOrdersResult {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * Las órdenes en borrador que se hicieron (pur_…).
     */
    @JsonProperty("purchase_orders")
    private List<String> purchaseOrders;

    /**
     * Las líneas sin proveedor conocido (rql_…): su requisición sigue esperando.
     */
    @JsonProperty("skipped_lines")
    private List<String> skippedLines;

    /**
     * Las requisiciones que quedaron atendidas (prq_…).
     */
    @JsonProperty("requisitions_done")
    private List<String> requisitionsDone;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public RequisitionOrdersResult setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Las órdenes en borrador que se hicieron (pur_…).
     */
    public List<String> getPurchaseOrders() {
        return purchaseOrders;
    }

    public RequisitionOrdersResult setPurchaseOrders(List<String> purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
        return this;
    }

    /**
     * Las líneas sin proveedor conocido (rql_…): su requisición sigue esperando.
     */
    public List<String> getSkippedLines() {
        return skippedLines;
    }

    public RequisitionOrdersResult setSkippedLines(List<String> skippedLines) {
        this.skippedLines = skippedLines;
        return this;
    }

    /**
     * Las requisiciones que quedaron atendidas (prq_…).
     */
    public List<String> getRequisitionsDone() {
        return requisitionsDone;
    }

    public RequisitionOrdersResult setRequisitionsDone(List<String> requisitionsDone) {
        this.requisitionsDone = requisitionsDone;
        return this;
    }
}
