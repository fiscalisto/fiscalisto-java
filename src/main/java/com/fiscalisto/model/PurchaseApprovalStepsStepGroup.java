// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * PurchaseApprovalStepsStepGroup: PurchaseApprovalStepsStepGroup.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseApprovalStepsStepGroup {
    /**
     * all o any.
     * <p>
     * Valores: all, any.
     */
    @JsonProperty("match")
    private String match;

    /**
     * Sus filas.
     */
    @JsonProperty("rows")
    private List<PurchaseApprovalStepsStepGroupRow> rows;

    /**
     * all o any.
     * <p>
     * Valores: all, any.
     */
    public String getMatch() {
        return match;
    }

    public PurchaseApprovalStepsStepGroup setMatch(String match) {
        this.match = match;
        return this;
    }

    /**
     * Sus filas.
     */
    public List<PurchaseApprovalStepsStepGroupRow> getRows() {
        return rows;
    }

    public PurchaseApprovalStepsStepGroup setRows(List<PurchaseApprovalStepsStepGroupRow> rows) {
        this.rows = rows;
        return this;
    }
}
