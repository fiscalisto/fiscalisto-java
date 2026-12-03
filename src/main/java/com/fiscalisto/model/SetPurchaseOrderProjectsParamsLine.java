// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * SetPurchaseOrderProjectsParamsLine: SetPurchaseOrderProjectsParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseOrderProjectsParamsLine {
    /**
     * La línea de la orden (pol_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("line")
    private String line;

    /**
     * Su proyecto (prj_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("project")
    private String project;

    /**
     * Cuánto de la línea; sin quantity, lo que quede de ella.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * La línea de la orden (pol_…).
     * <p>
     * Obligatorio.
     */
    public String getLine() {
        return line;
    }

    public SetPurchaseOrderProjectsParamsLine setLine(String line) {
        this.line = line;
        return this;
    }

    /**
     * Su proyecto (prj_…).
     * <p>
     * Obligatorio.
     */
    public String getProject() {
        return project;
    }

    public SetPurchaseOrderProjectsParamsLine setProject(String project) {
        this.project = project;
        return this;
    }

    /**
     * Cuánto de la línea; sin quantity, lo que quede de ella.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public SetPurchaseOrderProjectsParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public SetPurchaseOrderProjectsParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }
}
