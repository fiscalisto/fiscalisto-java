// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ClosedPeriodChangesAccount: ClosedPeriodChangesAccount.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClosedPeriodChangesAccount {
    /**
     * El número de cuenta.
     */
    @JsonProperty("number")
    private String number;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Al cerrar.
     */
    @JsonProperty("before")
    private ClosedPeriodChangesAccountBefore before;

    /**
     * Ahora.
     */
    @JsonProperty("now")
    private ClosedPeriodChangesAccountNow now;

    /**
     * El número de cuenta.
     */
    public String getNumber() {
        return number;
    }

    public ClosedPeriodChangesAccount setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public ClosedPeriodChangesAccount setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Al cerrar.
     */
    public ClosedPeriodChangesAccountBefore getBefore() {
        return before;
    }

    public ClosedPeriodChangesAccount setBefore(ClosedPeriodChangesAccountBefore before) {
        this.before = before;
        return this;
    }

    /**
     * Ahora.
     */
    public ClosedPeriodChangesAccountNow getNow() {
        return now;
    }

    public ClosedPeriodChangesAccount setNow(ClosedPeriodChangesAccountNow now) {
        this.now = now;
        return this;
    }
}
