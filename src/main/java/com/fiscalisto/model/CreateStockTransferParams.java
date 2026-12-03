// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreateStockTransferParams: los campos de «Crear un traspaso».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateStockTransferParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El almacén de donde sale (whs_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("from_warehouse")
    private String fromWarehouse;

    /**
     * El almacén al que llega (whs_…), del mismo emisor.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("to_warehouse")
    private String toWarehouse;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * true para mandarlo de una vez (status in_transit: sale del origen). Por omisión queda en borrador.
     */
    @JsonProperty("send")
    private Boolean send;

    /**
     * Lo que se traspasa, hasta 500 líneas.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("lines")
    private List<CreateStockTransferParamsLine> lines;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateStockTransferParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El almacén de donde sale (whs_…).
     * <p>
     * Obligatorio.
     */
    public String getFromWarehouse() {
        return fromWarehouse;
    }

    public CreateStockTransferParams setFromWarehouse(String fromWarehouse) {
        this.fromWarehouse = fromWarehouse;
        return this;
    }

    /**
     * El almacén al que llega (whs_…), del mismo emisor.
     * <p>
     * Obligatorio.
     */
    public String getToWarehouse() {
        return toWarehouse;
    }

    public CreateStockTransferParams setToWarehouse(String toWarehouse) {
        this.toWarehouse = toWarehouse;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CreateStockTransferParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * true para mandarlo de una vez (status in_transit: sale del origen). Por omisión queda en borrador.
     */
    public Boolean getSend() {
        return send;
    }

    public CreateStockTransferParams setSend(Boolean send) {
        this.send = send;
        return this;
    }

    /**
     * Lo que se traspasa, hasta 500 líneas.
     * <p>
     * Obligatorio.
     */
    public List<CreateStockTransferParamsLine> getLines() {
        return lines;
    }

    public CreateStockTransferParams setLines(List<CreateStockTransferParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
