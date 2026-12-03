// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * ApprovalRequestSteps: ApprovalRequestSteps.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovalRequestSteps {
    /**
     * El paso que espera (1 es el primero).
     */
    @JsonProperty("current")
    private Long current;

    /**
     * Cuántos pasos tiene.
     */
    @JsonProperty("total")
    private Long total;

    /**
     * El nombre del paso que espera.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Quiénes pueden aprobar el paso que espera (nombre o correo).
     */
    @JsonProperty("waiting_for")
    private List<String> waitingFor;

    /**
     * true si aprobar este paso la termina.
     */
    @JsonProperty("last")
    private Boolean last;

    /**
     * Por qué esta llave no puede aprobar el paso que espera, o null.
     */
    @JsonProperty("why_not")
    private String whyNot;

    /**
     * El paso que espera (1 es el primero).
     */
    public Long getCurrent() {
        return current;
    }

    public ApprovalRequestSteps setCurrent(Long current) {
        this.current = current;
        return this;
    }

    @JsonIgnore
    public ApprovalRequestSteps setCurrent(long current) {
        return setCurrent(Long.valueOf(current));
    }

    /**
     * Cuántos pasos tiene.
     */
    public Long getTotal() {
        return total;
    }

    public ApprovalRequestSteps setTotal(Long total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public ApprovalRequestSteps setTotal(long total) {
        return setTotal(Long.valueOf(total));
    }

    /**
     * El nombre del paso que espera.
     */
    public String getName() {
        return name;
    }

    public ApprovalRequestSteps setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Quiénes pueden aprobar el paso que espera (nombre o correo).
     */
    public List<String> getWaitingFor() {
        return waitingFor;
    }

    public ApprovalRequestSteps setWaitingFor(List<String> waitingFor) {
        this.waitingFor = waitingFor;
        return this;
    }

    /**
     * true si aprobar este paso la termina.
     */
    public Boolean getLast() {
        return last;
    }

    public ApprovalRequestSteps setLast(Boolean last) {
        this.last = last;
        return this;
    }

    /**
     * Por qué esta llave no puede aprobar el paso que espera, o null.
     */
    public String getWhyNot() {
        return whyNot;
    }

    public ApprovalRequestSteps setWhyNot(String whyNot) {
        this.whyNot = whyNot;
        return this;
    }
}
