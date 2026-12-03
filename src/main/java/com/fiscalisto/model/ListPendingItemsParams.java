// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListPendingItemsParams: los campos de «Listar pendientes».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListPendingItemsParams {
    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Solo los de este grupo: ready, ask, waiting, scheduled o suggested.
     * <p>
     * Valores: ready, ask, waiting, scheduled, suggested.
     */
    @JsonProperty("group")
    private String group;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListPendingItemsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Solo los de este grupo: ready, ask, waiting, scheduled o suggested.
     * <p>
     * Valores: ready, ask, waiting, scheduled, suggested.
     */
    public String getGroup() {
        return group;
    }

    public ListPendingItemsParams setGroup(String group) {
        this.group = group;
        return this;
    }
}
