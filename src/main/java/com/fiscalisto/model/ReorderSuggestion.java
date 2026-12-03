// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * ReorderSuggestion: Un producto bajo su mínimo («Por surtir»), con cuánto pedir y a quién.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReorderSuggestion {
    /**
     * Siempre reorder_suggestion.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * El almacén (whs_…) donde bajó de su mínimo.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Lo que hay.
     */
    @JsonProperty("on_hand")
    private BigDecimal onHand;

    /**
     * Su mínimo en ese almacén.
     */
    @JsonProperty("min_stock")
    private BigDecimal minStock;

    /**
     * Lo que ya viene en órdenes de compra abiertas.
     */
    @JsonProperty("on_order")
    private BigDecimal onOrder;

    /**
     * Cuánto pedir: hasta su máximo, su cantidad de reorden o su mínimo.
     */
    @JsonProperty("suggested_quantity")
    private BigDecimal suggestedQuantity;

    /**
     * El proveedor preferido (o el de la última compra), o null.
     */
    @JsonProperty("supplier")
    private ReorderSuggestionSupplier supplier;

    /**
     * Lo que costó por unidad con ese proveedor, sin IVA, o null.
     */
    @JsonProperty("last_cost")
    private BigDecimal lastCost;

    /**
     * Siempre reorder_suggestion.
     */
    public String getObject() {
        return object;
    }

    public ReorderSuggestion setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public ReorderSuggestion setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public ReorderSuggestion setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ReorderSuggestion setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public ReorderSuggestion setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * El almacén (whs_…) donde bajó de su mínimo.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public ReorderSuggestion setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Lo que hay.
     */
    public BigDecimal getOnHand() {
        return onHand;
    }

    public ReorderSuggestion setOnHand(BigDecimal onHand) {
        this.onHand = onHand;
        return this;
    }

    @JsonIgnore
    public ReorderSuggestion setOnHand(double onHand) {
        return setOnHand(BigDecimal.valueOf(onHand));
    }

    /**
     * Su mínimo en ese almacén.
     */
    public BigDecimal getMinStock() {
        return minStock;
    }

    public ReorderSuggestion setMinStock(BigDecimal minStock) {
        this.minStock = minStock;
        return this;
    }

    @JsonIgnore
    public ReorderSuggestion setMinStock(double minStock) {
        return setMinStock(BigDecimal.valueOf(minStock));
    }

    /**
     * Lo que ya viene en órdenes de compra abiertas.
     */
    public BigDecimal getOnOrder() {
        return onOrder;
    }

    public ReorderSuggestion setOnOrder(BigDecimal onOrder) {
        this.onOrder = onOrder;
        return this;
    }

    @JsonIgnore
    public ReorderSuggestion setOnOrder(double onOrder) {
        return setOnOrder(BigDecimal.valueOf(onOrder));
    }

    /**
     * Cuánto pedir: hasta su máximo, su cantidad de reorden o su mínimo.
     */
    public BigDecimal getSuggestedQuantity() {
        return suggestedQuantity;
    }

    public ReorderSuggestion setSuggestedQuantity(BigDecimal suggestedQuantity) {
        this.suggestedQuantity = suggestedQuantity;
        return this;
    }

    @JsonIgnore
    public ReorderSuggestion setSuggestedQuantity(double suggestedQuantity) {
        return setSuggestedQuantity(BigDecimal.valueOf(suggestedQuantity));
    }

    /**
     * El proveedor preferido (o el de la última compra), o null.
     */
    public ReorderSuggestionSupplier getSupplier() {
        return supplier;
    }

    public ReorderSuggestion setSupplier(ReorderSuggestionSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * Lo que costó por unidad con ese proveedor, sin IVA, o null.
     */
    public BigDecimal getLastCost() {
        return lastCost;
    }

    public ReorderSuggestion setLastCost(BigDecimal lastCost) {
        this.lastCost = lastCost;
        return this;
    }

    @JsonIgnore
    public ReorderSuggestion setLastCost(double lastCost) {
        return setLastCost(BigDecimal.valueOf(lastCost));
    }
}
