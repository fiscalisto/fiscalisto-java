// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ListSupplierProductsParams: los campos de «Listar productos de proveedores».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListSupplierProductsParams {
    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Lo que vende este proveedor (su RFC).
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * Quién vende este producto (prd_…).
     */
    @JsonProperty("product")
    private String product;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListSupplierProductsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Lo que vende este proveedor (su RFC).
     */
    public String getSupplier() {
        return supplier;
    }

    public ListSupplierProductsParams setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * Quién vende este producto (prd_…).
     */
    public String getProduct() {
        return product;
    }

    public ListSupplierProductsParams setProduct(String product) {
        this.product = product;
        return this;
    }
}
