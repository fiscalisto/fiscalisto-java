// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateOrgChartAreaParams: los campos de «Actualizar un área».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOrgChartAreaParams {
    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * El área de arriba (su id), o null: va hasta arriba.
     */
    @JsonProperty("parent")
    private String parent;

    /**
     * Quien la encabeza (mem_…), o null.
     */
    @JsonProperty("lead")
    private String lead;

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public UpdateOrgChartAreaParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El área de arriba (su id), o null: va hasta arriba.
     */
    public String getParent() {
        return parent;
    }

    public UpdateOrgChartAreaParams setParent(String parent) {
        this.parent = parent;
        return this;
    }

    /**
     * Quien la encabeza (mem_…), o null.
     */
    public String getLead() {
        return lead;
    }

    public UpdateOrgChartAreaParams setLead(String lead) {
        this.lead = lead;
        return this;
    }
}
