// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SetPurchaseOrderProjectsParams: los campos de «Repartir una orden entre proyectos».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseOrderProjectsParams {
    /**
     * El proyecto (prj_…) de toda la orden, o de lo que lines no reparta; null: ninguno.
     */
    @JsonProperty("project")
    private String project;

    /**
     * Partes de líneas a otros proyectos. Reemplaza el reparto anterior.
     */
    @JsonProperty("lines")
    private List<SetPurchaseOrderProjectsParamsLine> lines;

    /**
     * El proyecto (prj_…) de toda la orden, o de lo que lines no reparta; null: ninguno.
     */
    public String getProject() {
        return project;
    }

    public SetPurchaseOrderProjectsParams setProject(String project) {
        this.project = project;
        return this;
    }

    /**
     * Partes de líneas a otros proyectos. Reemplaza el reparto anterior.
     */
    public List<SetPurchaseOrderProjectsParamsLine> getLines() {
        return lines;
    }

    public SetPurchaseOrderProjectsParams setLines(List<SetPurchaseOrderProjectsParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
