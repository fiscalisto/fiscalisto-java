// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * SetCloseStepParams: los campos de «Marcar un paso del cierre o una obligación».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetCloseStepParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El periodo: AAAA-MM, o AAAA para una obligación anual.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("period")
    private String period;

    /**
     * El paso del Cierre del mes o el step de una obligación de GET /v1/accounting/deadlines (impuestos, diot, contabilidad, anual…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("step")
    private String step;

    /**
     * true lo marca hecho; false lo desmarca.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("done")
    private Boolean done;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public SetCloseStepParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El periodo: AAAA-MM, o AAAA para una obligación anual.
     * <p>
     * Obligatorio.
     */
    public String getPeriod() {
        return period;
    }

    public SetCloseStepParams setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * El paso del Cierre del mes o el step de una obligación de GET /v1/accounting/deadlines (impuestos, diot, contabilidad, anual…).
     * <p>
     * Obligatorio.
     */
    public String getStep() {
        return step;
    }

    public SetCloseStepParams setStep(String step) {
        this.step = step;
        return this;
    }

    /**
     * true lo marca hecho; false lo desmarca.
     * <p>
     * Obligatorio.
     */
    public Boolean getDone() {
        return done;
    }

    public SetCloseStepParams setDone(Boolean done) {
        this.done = done;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public SetCloseStepParams setNote(String note) {
        this.note = note;
        return this;
    }
}
