// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListPurchaseProjectsParams: los campos de «Listar los proyectos de compras».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListPurchaseProjectsParams {
    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * active, done o canceled.
     * <p>
     * Valores: active, done, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListPurchaseProjectsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * active, done o canceled.
     * <p>
     * Valores: active, done, canceled.
     */
    public String getStatus() {
        return status;
    }

    public ListPurchaseProjectsParams setStatus(String status) {
        this.status = status;
        return this;
    }
}
