// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * CloseStep: Un paso del cierre marcado (o desmarcado).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CloseStep {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * AAAA-MM, o AAAA.
     */
    @JsonProperty("period")
    private String period;

    /**
     * El paso.
     */
    @JsonProperty("step")
    private String step;

    /**
     * true si quedó hecho.
     */
    @JsonProperty("done")
    private Boolean done;

    /**
     * Su nota, o null.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public CloseStep setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public CloseStep setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public CloseStep setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CloseStep setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public CloseStep setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * AAAA-MM, o AAAA.
     */
    public String getPeriod() {
        return period;
    }

    public CloseStep setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * El paso.
     */
    public String getStep() {
        return step;
    }

    public CloseStep setStep(String step) {
        this.step = step;
        return this;
    }

    /**
     * true si quedó hecho.
     */
    public Boolean getDone() {
        return done;
    }

    public CloseStep setDone(Boolean done) {
        this.done = done;
        return this;
    }

    /**
     * Su nota, o null.
     */
    public String getNote() {
        return note;
    }

    public CloseStep setNote(String note) {
        this.note = note;
        return this;
    }
}
