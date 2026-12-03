// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * ImportSupplierPricesParamsRow: ImportSupplierPricesParamsRow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImportSupplierPricesParamsRow {
    /**
     * El código del proveedor.
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * Su SKU o código de barras, para encontrar el producto.
     */
    @JsonProperty("code")
    private String code;

    /**
     * Su descripción, si no hay código.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Precio por unidad sin impuestos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("price")
    private BigDecimal price;

    /**
     * La unidad.
     */
    @JsonProperty("unit")
    private String unit;

    /**
     * Lo mínimo que vende.
     */
    @JsonProperty("min_quantity")
    private BigDecimal minQuantity;

    /**
     * En cuántos días entrega.
     */
    @JsonProperty("lead_days")
    private Long leadDays;

    /**
     * El código del proveedor.
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public ImportSupplierPricesParamsRow setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }

    /**
     * Su SKU o código de barras, para encontrar el producto.
     */
    public String getCode() {
        return code;
    }

    public ImportSupplierPricesParamsRow setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Su descripción, si no hay código.
     */
    public String getDescription() {
        return description;
    }

    public ImportSupplierPricesParamsRow setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Precio por unidad sin impuestos.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getPrice() {
        return price;
    }

    public ImportSupplierPricesParamsRow setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    @JsonIgnore
    public ImportSupplierPricesParamsRow setPrice(double price) {
        return setPrice(BigDecimal.valueOf(price));
    }

    /**
     * La unidad.
     */
    public String getUnit() {
        return unit;
    }

    public ImportSupplierPricesParamsRow setUnit(String unit) {
        this.unit = unit;
        return this;
    }

    /**
     * Lo mínimo que vende.
     */
    public BigDecimal getMinQuantity() {
        return minQuantity;
    }

    public ImportSupplierPricesParamsRow setMinQuantity(BigDecimal minQuantity) {
        this.minQuantity = minQuantity;
        return this;
    }

    @JsonIgnore
    public ImportSupplierPricesParamsRow setMinQuantity(double minQuantity) {
        return setMinQuantity(BigDecimal.valueOf(minQuantity));
    }

    /**
     * En cuántos días entrega.
     */
    public Long getLeadDays() {
        return leadDays;
    }

    public ImportSupplierPricesParamsRow setLeadDays(Long leadDays) {
        this.leadDays = leadDays;
        return this;
    }

    @JsonIgnore
    public ImportSupplierPricesParamsRow setLeadDays(long leadDays) {
        return setLeadDays(Long.valueOf(leadDays));
    }
}
