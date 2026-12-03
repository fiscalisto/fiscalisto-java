// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * PurchaseOrderBulkResult: Lo que pasó con cada orden de una acción sobre varias.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderBulkResult {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * Lo que se hizo.
     * <p>
     * Valores: send, cancel, tag, untag.
     */
    @JsonProperty("action")
    private String action;

    /**
     * A cuántas.
     */
    @JsonProperty("done")
    private Long done;

    /**
     * cancel: a cuántos proveedores se avisó por correo.
     */
    @JsonProperty("suppliers_notified")
    private Long suppliersNotified;

    /**
     * Las que se quedaron como estaban, cada una con su motivo.
     */
    @JsonProperty("skipped")
    private List<PurchaseOrderBulkResultSkippedItem> skipped;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderBulkResult setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Lo que se hizo.
     * <p>
     * Valores: send, cancel, tag, untag.
     */
    public String getAction() {
        return action;
    }

    public PurchaseOrderBulkResult setAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * A cuántas.
     */
    public Long getDone() {
        return done;
    }

    public PurchaseOrderBulkResult setDone(Long done) {
        this.done = done;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderBulkResult setDone(long done) {
        return setDone(Long.valueOf(done));
    }

    /**
     * cancel: a cuántos proveedores se avisó por correo.
     */
    public Long getSuppliersNotified() {
        return suppliersNotified;
    }

    public PurchaseOrderBulkResult setSuppliersNotified(Long suppliersNotified) {
        this.suppliersNotified = suppliersNotified;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderBulkResult setSuppliersNotified(long suppliersNotified) {
        return setSuppliersNotified(Long.valueOf(suppliersNotified));
    }

    /**
     * Las que se quedaron como estaban, cada una con su motivo.
     */
    public List<PurchaseOrderBulkResultSkippedItem> getSkipped() {
        return skipped;
    }

    public PurchaseOrderBulkResult setSkipped(List<PurchaseOrderBulkResultSkippedItem> skipped) {
        this.skipped = skipped;
        return this;
    }
}
