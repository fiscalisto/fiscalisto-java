// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * IdseSync: Resultado de una revisión manual del IDSE para un emisor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseSync {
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
     * Timbres consumidos por esta revisión (1 en producción, 0 en pruebas).
     */
    @JsonProperty("timbres_charged")
    private Long timbresCharged;

    /**
     * Lotes nuevos encontrados en el IDSE.
     */
    @JsonProperty("new_lotes")
    private Long newLotes;

    /**
     * Envíos sin confirmar que se emparejaron con su lote.
     */
    @JsonProperty("settled_sends")
    private Long settledSends;

    /**
     * Lotes procesados cuyo resultado se aplicó a los movimientos.
     */
    @JsonProperty("applied_lotes")
    private Long appliedLotes;

    /**
     * Movimientos aceptados por el IMSS en esta revisión.
     */
    @JsonProperty("accepted_movements")
    private Long acceptedMovements;

    /**
     * Movimientos rechazados por el IMSS en esta revisión.
     */
    @JsonProperty("rejected_movements")
    private Long rejectedMovements;

    /**
     * Periodo (AAAA-MM) de la emisión EMA/EBA descargada, si hubo nueva.
     */
    @JsonProperty("emision_period")
    private String emisionPeriod;

    /**
     * connection.
     */
    @JsonProperty("connection")
    private IdseConnection connection;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseSync setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public IdseSync setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IdseSync setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseSync setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IdseSync setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Timbres consumidos por esta revisión (1 en producción, 0 en pruebas).
     */
    public Long getTimbresCharged() {
        return timbresCharged;
    }

    public IdseSync setTimbresCharged(Long timbresCharged) {
        this.timbresCharged = timbresCharged;
        return this;
    }

    @JsonIgnore
    public IdseSync setTimbresCharged(long timbresCharged) {
        return setTimbresCharged(Long.valueOf(timbresCharged));
    }

    /**
     * Lotes nuevos encontrados en el IDSE.
     */
    public Long getNewLotes() {
        return newLotes;
    }

    public IdseSync setNewLotes(Long newLotes) {
        this.newLotes = newLotes;
        return this;
    }

    @JsonIgnore
    public IdseSync setNewLotes(long newLotes) {
        return setNewLotes(Long.valueOf(newLotes));
    }

    /**
     * Envíos sin confirmar que se emparejaron con su lote.
     */
    public Long getSettledSends() {
        return settledSends;
    }

    public IdseSync setSettledSends(Long settledSends) {
        this.settledSends = settledSends;
        return this;
    }

    @JsonIgnore
    public IdseSync setSettledSends(long settledSends) {
        return setSettledSends(Long.valueOf(settledSends));
    }

    /**
     * Lotes procesados cuyo resultado se aplicó a los movimientos.
     */
    public Long getAppliedLotes() {
        return appliedLotes;
    }

    public IdseSync setAppliedLotes(Long appliedLotes) {
        this.appliedLotes = appliedLotes;
        return this;
    }

    @JsonIgnore
    public IdseSync setAppliedLotes(long appliedLotes) {
        return setAppliedLotes(Long.valueOf(appliedLotes));
    }

    /**
     * Movimientos aceptados por el IMSS en esta revisión.
     */
    public Long getAcceptedMovements() {
        return acceptedMovements;
    }

    public IdseSync setAcceptedMovements(Long acceptedMovements) {
        this.acceptedMovements = acceptedMovements;
        return this;
    }

    @JsonIgnore
    public IdseSync setAcceptedMovements(long acceptedMovements) {
        return setAcceptedMovements(Long.valueOf(acceptedMovements));
    }

    /**
     * Movimientos rechazados por el IMSS en esta revisión.
     */
    public Long getRejectedMovements() {
        return rejectedMovements;
    }

    public IdseSync setRejectedMovements(Long rejectedMovements) {
        this.rejectedMovements = rejectedMovements;
        return this;
    }

    @JsonIgnore
    public IdseSync setRejectedMovements(long rejectedMovements) {
        return setRejectedMovements(Long.valueOf(rejectedMovements));
    }

    /**
     * Periodo (AAAA-MM) de la emisión EMA/EBA descargada, si hubo nueva.
     */
    public String getEmisionPeriod() {
        return emisionPeriod;
    }

    public IdseSync setEmisionPeriod(String emisionPeriod) {
        this.emisionPeriod = emisionPeriod;
        return this;
    }

    /**
     * connection.
     */
    public IdseConnection getConnection() {
        return connection;
    }

    public IdseSync setConnection(IdseConnection connection) {
        this.connection = connection;
        return this;
    }
}
