// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreateRequisitionParams: los campos de «Crear una requisición».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateRequisitionParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El almacén que lo pide (whs_…). Por omisión, el de la Matriz.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Para cuándo (AAAA-MM-DD).
     */
    @JsonProperty("needed_by")
    private String neededBy;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que se pide.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("lines")
    private List<CreateRequisitionParamsLine> lines;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateRequisitionParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El almacén que lo pide (whs_…). Por omisión, el de la Matriz.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public CreateRequisitionParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Para cuándo (AAAA-MM-DD).
     */
    public String getNeededBy() {
        return neededBy;
    }

    public CreateRequisitionParams setNeededBy(String neededBy) {
        this.neededBy = neededBy;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CreateRequisitionParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo que se pide.
     * <p>
     * Obligatorio.
     */
    public List<CreateRequisitionParamsLine> getLines() {
        return lines;
    }

    public CreateRequisitionParams setLines(List<CreateRequisitionParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
