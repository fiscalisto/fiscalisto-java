// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateOrgChartPersonParams: los campos de «Cambiar el lugar de una persona en el organigrama».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateOrgChartPersonParams {
    /**
     * El emisor (iss_…) de la empresa. Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su jefe (mem_…), o null para ninguno.
     */
    @JsonProperty("manager")
    private String manager;

    /**
     * Su área (el id de GET /v1/org_chart), o null para ninguna.
     */
    @JsonProperty("area")
    private String area;

    /**
     * Su puesto («Gerente de compras»), o null.
     */
    @JsonProperty("title")
    private String title;

    /**
     * El emisor (iss_…) de la empresa. Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateOrgChartPersonParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su jefe (mem_…), o null para ninguno.
     */
    public String getManager() {
        return manager;
    }

    public UpdateOrgChartPersonParams setManager(String manager) {
        this.manager = manager;
        return this;
    }

    /**
     * Su área (el id de GET /v1/org_chart), o null para ninguna.
     */
    public String getArea() {
        return area;
    }

    public UpdateOrgChartPersonParams setArea(String area) {
        this.area = area;
        return this;
    }

    /**
     * Su puesto («Gerente de compras»), o null.
     */
    public String getTitle() {
        return title;
    }

    public UpdateOrgChartPersonParams setTitle(String title) {
        this.title = title;
        return this;
    }
}
