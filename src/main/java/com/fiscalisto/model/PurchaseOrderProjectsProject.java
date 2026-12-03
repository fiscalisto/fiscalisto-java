// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PurchaseOrderProjectsProject: PurchaseOrderProjectsProject.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderProjectsProject {
    /**
     * El proyecto.
     */
    @JsonProperty("project")
    private String project;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Cuánto de la orden es suyo, sin impuestos. null sin inventario:costos.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * El proyecto.
     */
    public String getProject() {
        return project;
    }

    public PurchaseOrderProjectsProject setProject(String project) {
        this.project = project;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public PurchaseOrderProjectsProject setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Cuánto de la orden es suyo, sin impuestos. null sin inventario:costos.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public PurchaseOrderProjectsProject setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderProjectsProject setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }
}
