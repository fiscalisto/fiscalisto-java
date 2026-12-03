// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * StockTransferLine: StockTransferLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockTransferLine {
    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * El lote o número de serie, o null.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * Cuánto sale.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Cuánto llegó, o null si no ha llegado. Menos que quantity: se perdió en el camino.
     */
    @JsonProperty("quantity_received")
    private BigDecimal quantityReceived;

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public StockTransferLine setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public StockTransferLine setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public StockTransferLine setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * El lote o número de serie, o null.
     */
    public String getLot() {
        return lot;
    }

    public StockTransferLine setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * Cuánto sale.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public StockTransferLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public StockTransferLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Cuánto llegó, o null si no ha llegado. Menos que quantity: se perdió en el camino.
     */
    public BigDecimal getQuantityReceived() {
        return quantityReceived;
    }

    public StockTransferLine setQuantityReceived(BigDecimal quantityReceived) {
        this.quantityReceived = quantityReceived;
        return this;
    }

    @JsonIgnore
    public StockTransferLine setQuantityReceived(double quantityReceived) {
        return setQuantityReceived(BigDecimal.valueOf(quantityReceived));
    }
}
