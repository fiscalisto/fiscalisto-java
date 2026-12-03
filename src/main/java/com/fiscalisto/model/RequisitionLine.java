// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * RequisitionLine: RequisitionLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RequisitionLine {
    /**
     * La línea (rql_…).
     */
    @JsonProperty("id")
    private String id;

    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * El nombre del producto.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Cuánto se pide.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Su nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * La orden de compra a la que fue (pur_…), o null si aún espera.
     */
    @JsonProperty("purchase_order")
    private String purchaseOrder;

    /**
     * La línea (rql_…).
     */
    public String getId() {
        return id;
    }

    public RequisitionLine setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public RequisitionLine setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public RequisitionLine setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public RequisitionLine setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * El nombre del producto.
     */
    public String getDescription() {
        return description;
    }

    public RequisitionLine setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Cuánto se pide.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public RequisitionLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public RequisitionLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Su nota.
     */
    public String getNote() {
        return note;
    }

    public RequisitionLine setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * La orden de compra a la que fue (pur_…), o null si aún espera.
     */
    public String getPurchaseOrder() {
        return purchaseOrder;
    }

    public RequisitionLine setPurchaseOrder(String purchaseOrder) {
        this.purchaseOrder = purchaseOrder;
        return this;
    }
}
