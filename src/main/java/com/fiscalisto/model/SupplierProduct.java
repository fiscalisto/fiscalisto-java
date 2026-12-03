// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * SupplierProduct: Un producto en el catálogo de un proveedor, con su precio y condiciones.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierProduct {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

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
     * El nombre del producto.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Su SKU.
     */
    @JsonProperty("sku")
    private String sku;

    /**
     * El código del proveedor para el producto.
     */
    @JsonProperty("supplier_code")
    private String supplierCode;

    /**
     * Su último precio por unidad sin impuestos.
     */
    @JsonProperty("price")
    private BigDecimal price;

    /**
     * El precio de antes, para ver cuánto subió.
     */
    @JsonProperty("previous_price")
    private BigDecimal previousPrice;

    /**
     * La moneda del precio (null: MXN).
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Desde cuándo tiene ese precio (AAAA-MM-DD).
     */
    @JsonProperty("price_date")
    private String priceDate;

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
     * Si es a quien se le compra este producto.
     */
    @JsonProperty("preferred")
    private Boolean preferred;

    /**
     * El descuento que da, en %.
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * Su IEPS como % del precio.
     */
    @JsonProperty("ieps_rate")
    private BigDecimal iepsRate;

    /**
     * Su IEPS en pesos por unidad.
     */
    @JsonProperty("ieps_quota")
    private BigDecimal iepsQuota;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public SupplierProduct setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public SupplierProduct setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public SupplierProduct setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierProduct setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public SupplierProduct setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El proveedor (su RFC).
     */
    public String getSupplier() {
        return supplier;
    }

    public SupplierProduct setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public SupplierProduct setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierProduct setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public SupplierProduct setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * El nombre del producto.
     */
    public String getDescription() {
        return description;
    }

    public SupplierProduct setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Su SKU.
     */
    public String getSku() {
        return sku;
    }

    public SupplierProduct setSku(String sku) {
        this.sku = sku;
        return this;
    }

    /**
     * El código del proveedor para el producto.
     */
    public String getSupplierCode() {
        return supplierCode;
    }

    public SupplierProduct setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
        return this;
    }

    /**
     * Su último precio por unidad sin impuestos.
     */
    public BigDecimal getPrice() {
        return price;
    }

    public SupplierProduct setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setPrice(double price) {
        return setPrice(BigDecimal.valueOf(price));
    }

    /**
     * El precio de antes, para ver cuánto subió.
     */
    public BigDecimal getPreviousPrice() {
        return previousPrice;
    }

    public SupplierProduct setPreviousPrice(BigDecimal previousPrice) {
        this.previousPrice = previousPrice;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setPreviousPrice(double previousPrice) {
        return setPreviousPrice(BigDecimal.valueOf(previousPrice));
    }

    /**
     * La moneda del precio (null: MXN).
     */
    public String getCurrency() {
        return currency;
    }

    public SupplierProduct setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Desde cuándo tiene ese precio (AAAA-MM-DD).
     */
    public String getPriceDate() {
        return priceDate;
    }

    public SupplierProduct setPriceDate(String priceDate) {
        this.priceDate = priceDate;
        return this;
    }

    /**
     * Lo mínimo que vende.
     */
    public BigDecimal getMinQuantity() {
        return minQuantity;
    }

    public SupplierProduct setMinQuantity(BigDecimal minQuantity) {
        this.minQuantity = minQuantity;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setMinQuantity(double minQuantity) {
        return setMinQuantity(BigDecimal.valueOf(minQuantity));
    }

    /**
     * En cuántos días entrega.
     */
    public Long getLeadDays() {
        return leadDays;
    }

    public SupplierProduct setLeadDays(Long leadDays) {
        this.leadDays = leadDays;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setLeadDays(long leadDays) {
        return setLeadDays(Long.valueOf(leadDays));
    }

    /**
     * Si es a quien se le compra este producto.
     */
    public Boolean getPreferred() {
        return preferred;
    }

    public SupplierProduct setPreferred(Boolean preferred) {
        this.preferred = preferred;
        return this;
    }

    /**
     * El descuento que da, en %.
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public SupplierProduct setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * Su IEPS como % del precio.
     */
    public BigDecimal getIepsRate() {
        return iepsRate;
    }

    public SupplierProduct setIepsRate(BigDecimal iepsRate) {
        this.iepsRate = iepsRate;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setIepsRate(double iepsRate) {
        return setIepsRate(BigDecimal.valueOf(iepsRate));
    }

    /**
     * Su IEPS en pesos por unidad.
     */
    public BigDecimal getIepsQuota() {
        return iepsQuota;
    }

    public SupplierProduct setIepsQuota(BigDecimal iepsQuota) {
        this.iepsQuota = iepsQuota;
        return this;
    }

    @JsonIgnore
    public SupplierProduct setIepsQuota(double iepsQuota) {
        return setIepsQuota(BigDecimal.valueOf(iepsQuota));
    }
}
