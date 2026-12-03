// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateLedgerAccountParams: los campos de «Cambiar una cuenta del catálogo».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateLedgerAccountParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nuevo número en el catálogo. Por omisión, el mismo.
     */
    @JsonProperty("number")
    private String number;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Una subcuenta del código agrupador del SAT (Anexo 24), por ejemplo 601.48.
     */
    @JsonProperty("grouping_code")
    private String groupingCode;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateLedgerAccountParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nuevo número en el catálogo. Por omisión, el mismo.
     */
    public String getNumber() {
        return number;
    }

    public UpdateLedgerAccountParams setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public UpdateLedgerAccountParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Una subcuenta del código agrupador del SAT (Anexo 24), por ejemplo 601.48.
     */
    public String getGroupingCode() {
        return groupingCode;
    }

    public UpdateLedgerAccountParams setGroupingCode(String groupingCode) {
        this.groupingCode = groupingCode;
        return this;
    }
}
