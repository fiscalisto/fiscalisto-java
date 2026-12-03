// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateRequisitionParams: los campos de «Cambiar una requisición».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateRequisitionParams {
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
     * Todas sus líneas (reemplazan las que tenía). Sin mandarlas, se quedan.
     */
    @JsonProperty("lines")
    private List<UpdateRequisitionParamsLine> lines;

    /**
     * El almacén que lo pide (whs_…). Por omisión, el de la Matriz.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public UpdateRequisitionParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Para cuándo (AAAA-MM-DD).
     */
    public String getNeededBy() {
        return neededBy;
    }

    public UpdateRequisitionParams setNeededBy(String neededBy) {
        this.neededBy = neededBy;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public UpdateRequisitionParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Todas sus líneas (reemplazan las que tenía). Sin mandarlas, se quedan.
     */
    public List<UpdateRequisitionParamsLine> getLines() {
        return lines;
    }

    public UpdateRequisitionParams setLines(List<UpdateRequisitionParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
