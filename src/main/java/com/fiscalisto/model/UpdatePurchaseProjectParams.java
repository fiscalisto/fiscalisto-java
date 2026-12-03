// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdatePurchaseProjectParams: los campos de «Cambiar un proyecto de compras».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePurchaseProjectParams {
    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Para quién es.
     */
    @JsonProperty("client")
    private String client;

    /**
     * Su presupuesto, en pesos sin impuestos.
     */
    @JsonProperty("budget")
    private BigDecimal budget;

    /**
     * Cuándo empieza (AAAA-MM-DD).
     */
    @JsonProperty("starts_on")
    private String startsOn;

    /**
     * Cuándo termina.
     */
    @JsonProperty("ends_on")
    private String endsOn;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Su color en la app.
     * <p>
     * Valores: blue, green, yellow, red, gray.
     */
    @JsonProperty("color")
    private String color;

    /**
     * active (en curso), done (terminado) o canceled. Sus órdenes siguen en él.
     * <p>
     * Valores: active, done, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public UpdatePurchaseProjectParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Para quién es.
     */
    public String getClient() {
        return client;
    }

    public UpdatePurchaseProjectParams setClient(String client) {
        this.client = client;
        return this;
    }

    /**
     * Su presupuesto, en pesos sin impuestos.
     */
    public BigDecimal getBudget() {
        return budget;
    }

    public UpdatePurchaseProjectParams setBudget(BigDecimal budget) {
        this.budget = budget;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseProjectParams setBudget(double budget) {
        return setBudget(BigDecimal.valueOf(budget));
    }

    /**
     * Cuándo empieza (AAAA-MM-DD).
     */
    public String getStartsOn() {
        return startsOn;
    }

    public UpdatePurchaseProjectParams setStartsOn(String startsOn) {
        this.startsOn = startsOn;
        return this;
    }

    /**
     * Cuándo termina.
     */
    public String getEndsOn() {
        return endsOn;
    }

    public UpdatePurchaseProjectParams setEndsOn(String endsOn) {
        this.endsOn = endsOn;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public UpdatePurchaseProjectParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Su color en la app.
     * <p>
     * Valores: blue, green, yellow, red, gray.
     */
    public String getColor() {
        return color;
    }

    public UpdatePurchaseProjectParams setColor(String color) {
        this.color = color;
        return this;
    }

    /**
     * active (en curso), done (terminado) o canceled. Sus órdenes siguen en él.
     * <p>
     * Valores: active, done, canceled.
     */
    public String getStatus() {
        return status;
    }

    public UpdatePurchaseProjectParams setStatus(String status) {
        this.status = status;
        return this;
    }
}
