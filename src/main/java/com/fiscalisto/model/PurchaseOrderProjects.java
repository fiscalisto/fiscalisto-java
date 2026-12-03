// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseOrderProjects: A qué proyectos va una orden de compra.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderProjects {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * La orden (pur_…).
     */
    @JsonProperty("purchase_order")
    private String purchaseOrder;

    /**
     * El proyecto de la orden (o de lo que no se reparte).
     */
    @JsonProperty("project")
    private String project;

    /**
     * Partes de líneas a otros proyectos.
     */
    @JsonProperty("lines")
    private List<PurchaseOrderProjectsLine> lines;

    /**
     * Cómo queda repartida.
     */
    @JsonProperty("projects")
    private List<PurchaseOrderProjectsProject> projects;

    /**
     * Lo que no es de ningún proyecto. null sin inventario:costos.
     */
    @JsonProperty("unassigned")
    private BigDecimal unassigned;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrderProjects setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * La orden (pur_…).
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public PurchaseOrderProjects setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }

    /**
     * El proyecto de la orden (o de lo que no se reparte).
     */
    public String getProject() {
        return project;
    }

    public PurchaseOrderProjects setProject(String project) {
        this.project = project;
        return this;
    }

    /**
     * Partes de líneas a otros proyectos.
     */
    public List<PurchaseOrderProjectsLine> getLines() {
        return lines;
    }

    public PurchaseOrderProjects setLines(List<PurchaseOrderProjectsLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Cómo queda repartida.
     */
    public List<PurchaseOrderProjectsProject> getProjects() {
        return projects;
    }

    public PurchaseOrderProjects setProjects(List<PurchaseOrderProjectsProject> projects) {
        this.projects = projects;
        return this;
    }

    /**
     * Lo que no es de ningún proyecto. null sin inventario:costos.
     */
    public BigDecimal getUnassigned() {
        return unassigned;
    }

    public PurchaseOrderProjects setUnassigned(BigDecimal unassigned) {
        this.unassigned = unassigned;
        return this;
    }

    @JsonIgnore
    public PurchaseOrderProjects setUnassigned(double unassigned) {
        return setUnassigned(BigDecimal.valueOf(unassigned));
    }
}
