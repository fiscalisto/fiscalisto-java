// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreateStockCountParams: los campos de «Empezar un conteo físico».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateStockCountParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El almacén que se cuenta (whs_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Su nombre. Por omisión, «Conteo de &lt;almacén&gt;».
     */
    @JsonProperty("name")
    private String name;

    /**
     * Solo estos productos (prd_…). Por omisión, los que llevan existencias y han tenido algo en el almacén.
     */
    @JsonProperty("products")
    private List<String> products;

    /**
     * true para un conteo a ciegas: la app no muestra lo esperado a quien cuenta. Por omisión false.
     */
    @JsonProperty("blind")
    private Boolean blind;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateStockCountParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El almacén que se cuenta (whs_…).
     * <p>
     * Obligatorio.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public CreateStockCountParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Su nombre. Por omisión, «Conteo de &lt;almacén&gt;».
     */
    public String getName() {
        return name;
    }

    public CreateStockCountParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Solo estos productos (prd_…). Por omisión, los que llevan existencias y han tenido algo en el almacén.
     */
    public List<String> getProducts() {
        return products;
    }

    public CreateStockCountParams setProducts(List<String> products) {
        this.products = products;
        return this;
    }

    /**
     * true para un conteo a ciegas: la app no muestra lo esperado a quien cuenta. Por omisión false.
     */
    public Boolean getBlind() {
        return blind;
    }

    public CreateStockCountParams setBlind(Boolean blind) {
        this.blind = blind;
        return this;
    }
}
