// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * DeletedSupplierProduct: Un producto que salió del catálogo de un proveedor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeletedSupplierProduct {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El proveedor (su RFC).
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * Siempre true: ya no está en su catálogo.
     */
    @JsonProperty("deleted")
    private Boolean deleted;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public DeletedSupplierProduct setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El proveedor (su RFC).
     */
    public String getSupplier() {
        return supplier;
    }

    public DeletedSupplierProduct setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public DeletedSupplierProduct setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public DeletedSupplierProduct setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public DeletedSupplierProduct setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * Siempre true: ya no está en su catálogo.
     */
    public Boolean getDeleted() {
        return deleted;
    }

    public DeletedSupplierProduct setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
}
