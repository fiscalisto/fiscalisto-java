// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateInvoiceParamsNotariosNotary: Datos del notario público (DatosNotario).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsNotariosNotary {
    /**
     * CURP, 18 caracteres.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("curp")
    private String curp;

    /**
     * Número de notaría (NumNotaria).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("notary_number")
    private Long notaryNumber;

    /**
     * Entidad federativa donde trabaja (ClaveEntFed): JAL, CMX, NLE…
     * <p>
     * Obligatorio.
     */
    @JsonProperty("state")
    private String state;

    /**
     * Adscripción del notario (Adscripcion).
     */
    @JsonProperty("adscription")
    private String adscription;

    /**
     * CURP, 18 caracteres.
     * <p>
     * Obligatorio.
     */
    public String getCurp() {
        return curp;
    }

    public UpdateInvoiceParamsNotariosNotary setCurp(String curp) {
        this.curp = curp;
        return this;
    }

    /**
     * Número de notaría (NumNotaria).
     * <p>
     * Obligatorio.
     */
    public Long getNotaryNumber() {
        return notaryNumber;
    }

    public UpdateInvoiceParamsNotariosNotary setNotaryNumber(Long notaryNumber) {
        this.notaryNumber = notaryNumber;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsNotariosNotary setNotaryNumber(long notaryNumber) {
        return setNotaryNumber(Long.valueOf(notaryNumber));
    }

    /**
     * Entidad federativa donde trabaja (ClaveEntFed): JAL, CMX, NLE…
     * <p>
     * Obligatorio.
     */
    public String getState() {
        return state;
    }

    public UpdateInvoiceParamsNotariosNotary setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * Adscripción del notario (Adscripcion).
     */
    public String getAdscription() {
        return adscription;
    }

    public UpdateInvoiceParamsNotariosNotary setAdscription(String adscription) {
        this.adscription = adscription;
        return this;
    }
}
