// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PosSaleLine: PosSaleLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosSaleLine {
    /**
     * Su número de renglón: el que se manda al devolverlo.
     */
    @JsonProperty("line_index")
    private Long lineIndex;

    /**
     * El producto del catálogo, o null en un concepto libre.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * Descripción.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Clave de producto del SAT.
     */
    @JsonProperty("product_key")
    private String productKey;

    /**
     * Clave de unidad del SAT.
     */
    @JsonProperty("unit_key")
    private String unitKey;

    /**
     * Cantidad.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Precio unitario con impuestos, antes de descuentos.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * Descuento del renglón, con impuestos.
     */
    @JsonProperty("discount")
    private BigDecimal discount;

    /**
     * Importe sin impuestos.
     */
    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    /**
     * IVA trasladado.
     */
    @JsonProperty("iva")
    private BigDecimal iva;

    /**
     * IEPS trasladado.
     */
    @JsonProperty("ieps")
    private BigDecimal ieps;

    /**
     * Lo que se cobró del renglón.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Su número de renglón: el que se manda al devolverlo.
     */
    public Long getLineIndex() {
        return lineIndex;
    }

    public PosSaleLine setLineIndex(Long lineIndex) {
        this.lineIndex = lineIndex;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setLineIndex(long lineIndex) {
        return setLineIndex(Long.valueOf(lineIndex));
    }

    /**
     * El producto del catálogo, o null en un concepto libre.
     */
    public Long getProductId() {
        return productId;
    }

    public PosSaleLine setProductId(Long productId) {
        this.productId = productId;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setProductId(long productId) {
        return setProductId(Long.valueOf(productId));
    }

    /**
     * Descripción.
     */
    public String getDescription() {
        return description;
    }

    public PosSaleLine setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Clave de producto del SAT.
     */
    public String getProductKey() {
        return productKey;
    }

    public PosSaleLine setProductKey(String productKey) {
        this.productKey = productKey;
        return this;
    }

    /**
     * Clave de unidad del SAT.
     */
    public String getUnitKey() {
        return unitKey;
    }

    public PosSaleLine setUnitKey(String unitKey) {
        this.unitKey = unitKey;
        return this;
    }

    /**
     * Cantidad.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public PosSaleLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Precio unitario con impuestos, antes de descuentos.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public PosSaleLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * Descuento del renglón, con impuestos.
     */
    public BigDecimal getDiscount() {
        return discount;
    }

    public PosSaleLine setDiscount(BigDecimal discount) {
        this.discount = discount;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setDiscount(double discount) {
        return setDiscount(BigDecimal.valueOf(discount));
    }

    /**
     * Importe sin impuestos.
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public PosSaleLine setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setSubtotal(double subtotal) {
        return setSubtotal(BigDecimal.valueOf(subtotal));
    }

    /**
     * IVA trasladado.
     */
    public BigDecimal getIva() {
        return iva;
    }

    public PosSaleLine setIva(BigDecimal iva) {
        this.iva = iva;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setIva(double iva) {
        return setIva(BigDecimal.valueOf(iva));
    }

    /**
     * IEPS trasladado.
     */
    public BigDecimal getIeps() {
        return ieps;
    }

    public PosSaleLine setIeps(BigDecimal ieps) {
        this.ieps = ieps;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setIeps(double ieps) {
        return setIeps(BigDecimal.valueOf(ieps));
    }

    /**
     * Lo que se cobró del renglón.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PosSaleLine setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PosSaleLine setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }
}
