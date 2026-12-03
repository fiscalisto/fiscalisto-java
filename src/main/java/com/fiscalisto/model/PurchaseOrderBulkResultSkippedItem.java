// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PurchaseOrderBulkResultSkippedItem: PurchaseOrderBulkResultSkippedItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderBulkResultSkippedItem {
    /**
     * La orden (pur_…).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Su número.
     */
    @JsonProperty("number")
    private String number;

    /**
     * Por qué se quedó como estaba.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * La orden (pur_…).
     */
    public String getId() {
        return id;
    }

    public PurchaseOrderBulkResultSkippedItem setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Su número.
     */
    public String getNumber() {
        return number;
    }

    public PurchaseOrderBulkResultSkippedItem setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * Por qué se quedó como estaba.
     */
    public String getReason() {
        return reason;
    }

    public PurchaseOrderBulkResultSkippedItem setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
