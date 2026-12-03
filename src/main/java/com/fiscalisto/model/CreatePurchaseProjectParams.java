// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePurchaseProjectParams: los campos de «Crear un proyecto de compras».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseProjectParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nombre (no se repite).
     * <p>
     * Obligatorio.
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
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePurchaseProjectParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nombre (no se repite).
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public CreatePurchaseProjectParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Para quién es.
     */
    public String getClient() {
        return client;
    }

    public CreatePurchaseProjectParams setClient(String client) {
        this.client = client;
        return this;
    }

    /**
     * Su presupuesto, en pesos sin impuestos.
     */
    public BigDecimal getBudget() {
        return budget;
    }

    public CreatePurchaseProjectParams setBudget(BigDecimal budget) {
        this.budget = budget;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseProjectParams setBudget(double budget) {
        return setBudget(BigDecimal.valueOf(budget));
    }

    /**
     * Cuándo empieza (AAAA-MM-DD).
     */
    public String getStartsOn() {
        return startsOn;
    }

    public CreatePurchaseProjectParams setStartsOn(String startsOn) {
        this.startsOn = startsOn;
        return this;
    }

    /**
     * Cuándo termina.
     */
    public String getEndsOn() {
        return endsOn;
    }

    public CreatePurchaseProjectParams setEndsOn(String endsOn) {
        this.endsOn = endsOn;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CreatePurchaseProjectParams setNote(String note) {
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

    public CreatePurchaseProjectParams setColor(String color) {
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

    public CreatePurchaseProjectParams setStatus(String status) {
        this.status = status;
        return this;
    }
}
