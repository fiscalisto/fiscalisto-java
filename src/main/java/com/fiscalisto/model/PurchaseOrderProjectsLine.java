// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PurchaseOrderProjectsLine: PurchaseOrderProjectsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderProjectsLine {
    /**
     * La línea (pol_…).
     */
    @JsonProperty("line")
    private String line;

    /**
     * Su proyecto.
     */
    @JsonProperty("project")
    private String project;

    /**
     * Cuánto; null: lo que queda de la línea.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * La línea (pol_…).
     */
    public String getLine() {
        return line;
    }

    public PurchaseOrderProjectsLine setLine(String line) {
        this.line = line;
        return this;
    }

    /**
     * Su proyecto.
     */
    public String getProject() {
        return project;
    }

    public PurchaseOrderProjectsLine setProject(String project) {
        this.project = project;
        return this;
    }

    /**
     * Cuánto; null: lo que queda de la línea.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public PurchaseOrderProjectsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderProjectsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }
}
