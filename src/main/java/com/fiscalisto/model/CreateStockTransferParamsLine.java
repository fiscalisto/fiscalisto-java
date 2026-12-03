// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreateStockTransferParamsLine: CreateStockTransferParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateStockTransferParamsLine {
    /**
     * El producto (prd_…), con track_stock: true.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * Cuánto sale, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * El lote o número de serie, si el producto los lleva.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * El producto (prd_…), con track_stock: true.
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public CreateStockTransferParamsLine setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * Cuánto sale, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreateStockTransferParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreateStockTransferParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * El lote o número de serie, si el producto los lleva.
     */
    public String getLot() {
        return lot;
    }

    public CreateStockTransferParamsLine setLot(String lot) {
        this.lot = lot;
        return this;
    }
}
