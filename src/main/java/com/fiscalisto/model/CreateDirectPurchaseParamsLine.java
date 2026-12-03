// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * CreateDirectPurchaseParamsLine: CreateDirectPurchaseParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateDirectPurchaseParamsLine {
    /**
     * El producto (prd_…) de su catálogo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * Cuánto, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Precio por unidad antes de impuestos, en la moneda de la orden.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * Tasa de IVA: 0.16, 0.08, 0 o exempt. Por omisión, la del producto.
     * <p>
     * Valores: 0, 0.16, 0.08, exempt.
     */
    @JsonProperty("iva_rate")
    private String ivaRate;

    /**
     * Descuento de la línea, en %.
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * IEPS como % del importe. Por omisión, el del producto.
     */
    @JsonProperty("ieps_rate")
    private BigDecimal iepsRate;

    /**
     * IEPS en pesos por unidad (cuota), en vez de ieps_rate.
     */
    @JsonProperty("ieps_quota")
    private BigDecimal iepsQuota;

    /**
     * El código del proveedor para el producto (su NoIdentificacion).
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * El lote, si el producto lleva lotes.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * La caducidad de ese lote (AAAA-MM-DD).
     */
    @JsonProperty("expires_on")
    private String expiresOn;

    /**
     * Los números de serie, si el producto lleva series: uno por pieza.
     */
    @JsonProperty("serials")
    private List<String> serials;

    /**
     * El producto (prd_…) de su catálogo.
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public CreateDirectPurchaseParamsLine setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * Cuánto, en la unidad del producto.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreateDirectPurchaseParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreateDirectPurchaseParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Precio por unidad antes de impuestos, en la moneda de la orden.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public CreateDirectPurchaseParamsLine setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public CreateDirectPurchaseParamsLine setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * Tasa de IVA: 0.16, 0.08, 0 o exempt. Por omisión, la del producto.
     * <p>
     * Valores: 0, 0.16, 0.08, exempt.
     */
    public String getIvaRate() {
        return ivaRate;
    }

    public CreateDirectPurchaseParamsLine setIvaRate(String ivaRate) {
        this.ivaRate = ivaRate;
        return this;
    }

    /**
     * Descuento de la línea, en %.
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public CreateDirectPurchaseParamsLine setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public CreateDirectPurchaseParamsLine setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * IEPS como % del importe. Por omisión, el del producto.
     */
    public BigDecimal getIepsRate() {
        return iepsRate;
    }

    public CreateDirectPurchaseParamsLine setIepsRate(BigDecimal iepsRate) {
        this.iepsRate = iepsRate;
        return this;
    }

    @JsonIgnore
    public CreateDirectPurchaseParamsLine setIepsRate(double iepsRate) {
        return setIepsRate(BigDecimal.valueOf(iepsRate));
    }

    /**
     * IEPS en pesos por unidad (cuota), en vez de ieps_rate.
     */
    public BigDecimal getIepsQuota() {
        return iepsQuota;
    }

    public CreateDirectPurchaseParamsLine setIepsQuota(BigDecimal iepsQuota) {
        this.iepsQuota = iepsQuota;
        return this;
    }

    @JsonIgnore
    public CreateDirectPurchaseParamsLine setIepsQuota(double iepsQuota) {
        return setIepsQuota(BigDecimal.valueOf(iepsQuota));
    }

    /**
     * El código del proveedor para el producto (su NoIdentificacion).
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public CreateDirectPurchaseParamsLine setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }

    /**
     * El lote, si el producto lleva lotes.
     */
    public String getLot() {
        return lot;
    }

    public CreateDirectPurchaseParamsLine setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * La caducidad de ese lote (AAAA-MM-DD).
     */
    public String getExpiresOn() {
        return expiresOn;
    }

    public CreateDirectPurchaseParamsLine setExpiresOn(String expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    /**
     * Los números de serie, si el producto lleva series: uno por pieza.
     */
    public List<String> getSerials() {
        return serials;
    }

    public CreateDirectPurchaseParamsLine setSerials(List<String> serials) {
        this.serials = serials;
        return this;
    }
}
