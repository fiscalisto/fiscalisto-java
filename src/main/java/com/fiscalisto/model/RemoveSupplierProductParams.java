// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RemoveSupplierProductParams: los campos de «Quitar un producto de un proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RemoveSupplierProductParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El proveedor (su RFC).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * El producto (prd_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public RemoveSupplierProductParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El proveedor (su RFC).
     * <p>
     * Obligatorio.
     */
    public String getSupplier() {
        return supplier;
    }

    public RemoveSupplierProductParams setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El producto (prd_…).
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public RemoveSupplierProductParams setProduct(String product) {
        this.product = product;
        return this;
    }
}
