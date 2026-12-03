// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SetPurchaseApprovalStepsParamsStepGroup: SetPurchaseApprovalStepsParamsStepGroup.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseApprovalStepsParamsStepGroup {
    /**
     * all: todas sus filas; any: basta una.
     * <p>
     * Valores: all, any.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("match")
    private String match;

    /**
     * Sus condiciones.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("rows")
    private List<SetPurchaseApprovalStepsParamsStepGroupRow> rows;

    /**
     * all: todas sus filas; any: basta una.
     * <p>
     * Valores: all, any.
     * <p>
     * Obligatorio.
     */
    public String getMatch() {
        return match;
    }

    public SetPurchaseApprovalStepsParamsStepGroup setMatch(String match) {
        this.match = match;
        return this;
    }

    /**
     * Sus condiciones.
     * <p>
     * Obligatorio.
     */
    public List<SetPurchaseApprovalStepsParamsStepGroupRow> getRows() {
        return rows;
    }

    public SetPurchaseApprovalStepsParamsStepGroup setRows(List<SetPurchaseApprovalStepsParamsStepGroupRow> rows) {
        this.rows = rows;
        return this;
    }
}
