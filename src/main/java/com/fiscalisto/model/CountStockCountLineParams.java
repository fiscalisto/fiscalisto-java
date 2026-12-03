// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CountStockCountLineParams: los campos de «Registrar lo contado».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CountStockCountLineParams {
    /**
     * El producto contado (prd_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * El lote o número de serie contado, si el producto los lleva.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * Cuánto hay, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("counted")
    private BigDecimal counted;

    /**
     * true para sumarlo a lo ya contado (como un escáner). Por omisión lo reemplaza.
     */
    @JsonProperty("add")
    private Boolean add;

    /**
     * El producto contado (prd_…).
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public CountStockCountLineParams setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * El lote o número de serie contado, si el producto los lleva.
     */
    public String getLot() {
        return lot;
    }

    public CountStockCountLineParams setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * Cuánto hay, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getCounted() {
        return counted;
    }

    public CountStockCountLineParams setCounted(BigDecimal counted) {
        this.counted = counted;
        return this;
    }

    @JsonIgnore
    public CountStockCountLineParams setCounted(double counted) {
        return setCounted(BigDecimal.valueOf(counted));
    }

    /**
     * true para sumarlo a lo ya contado (como un escáner). Por omisión lo reemplaza.
     */
    public Boolean getAdd() {
        return add;
    }

    public CountStockCountLineParams setAdd(Boolean add) {
        this.add = add;
        return this;
    }
}
