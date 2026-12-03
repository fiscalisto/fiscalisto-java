// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreateOrgChartAreaParams: los campos de «Crear un área».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateOrgChartAreaParams {
    /**
     * El emisor (iss_…) de la empresa. Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nombre: «Compras».
     * <p>
     * Obligatorio.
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
     * El emisor (iss_…) de la empresa. Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateOrgChartAreaParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nombre: «Compras».
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public CreateOrgChartAreaParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El área de arriba (su id), o null: va hasta arriba.
     */
    public String getParent() {
        return parent;
    }

    public CreateOrgChartAreaParams setParent(String parent) {
        this.parent = parent;
        return this;
    }

    /**
     * Quien la encabeza (mem_…), o null.
     */
    public String getLead() {
        return lead;
    }

    public CreateOrgChartAreaParams setLead(String lead) {
        this.lead = lead;
        return this;
    }
}
