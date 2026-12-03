// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * CreatePosSaleParamsItem: CreatePosSaleParamsItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosSaleParamsItem {
    /**
     * Un producto del catálogo: su descripción, claves, impuestos y precio (o su lista de precios) son los del catálogo.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * Sin product_id (concepto libre): qué se vende.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Cantidad.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Sin product_id, o de un producto de precio abierto: el precio unitario, con impuestos salvo que price_includes_tax sea false.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * Si unit_price ya trae impuestos. Por omisión true.
     */
    @JsonProperty("price_includes_tax")
    private Boolean priceIncludesTax;

    /**
     * Concepto libre: su clave de producto del SAT. Por omisión 01010101.
     */
    @JsonProperty("product_key")
    private String productKey;

    /**
     * Concepto libre: su clave de unidad del SAT. Por omisión H87.
     */
    @JsonProperty("unit_key")
    private String unitKey;

    /**
     * Concepto libre: su tasa de IVA. Por omisión 0.16.
     * <p>
     * Valores: 0, 0.16, 0.08, exento.
     */
    @JsonProperty("iva")
    private String iva;

    /**
     * Descuento del renglón, en porcentaje.
     */
    @JsonProperty("discount_pct")
    private BigDecimal discountPct;

    /**
     * Descuento del renglón, en pesos.
     */
    @JsonProperty("discount_amount")
    private BigDecimal discountAmount;

    /**
     * La variante elegida del producto (talla, tamaño…).
     */
    @JsonProperty("variant_id")
    private String variantId;

    /**
     * Los modificadores elegidos del producto.
     */
    @JsonProperty("modifier_option_ids")
    private List<String> modifierOptionIds;

    /**
     * Nota del renglón (cocina, empaque…).
     */
    @JsonProperty("note")
    private String note;

    /**
     * Un producto del catálogo: su descripción, claves, impuestos y precio (o su lista de precios) son los del catálogo.
     */
    public Long getProductId() {
        return productId;
    }

    public CreatePosSaleParamsItem setProductId(Long productId) {
        this.productId = productId;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsItem setProductId(long productId) {
        return setProductId(Long.valueOf(productId));
    }

    /**
     * Sin product_id (concepto libre): qué se vende.
     */
    public String getDescription() {
        return description;
    }

    public CreatePosSaleParamsItem setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Cantidad.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public CreatePosSaleParamsItem setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsItem setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Sin product_id, o de un producto de precio abierto: el precio unitario, con impuestos salvo que price_includes_tax sea false.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public CreatePosSaleParamsItem setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsItem setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * Si unit_price ya trae impuestos. Por omisión true.
     */
    public Boolean getPriceIncludesTax() {
        return priceIncludesTax;
    }

    public CreatePosSaleParamsItem setPriceIncludesTax(Boolean priceIncludesTax) {
        this.priceIncludesTax = priceIncludesTax;
        return this;
    }

    /**
     * Concepto libre: su clave de producto del SAT. Por omisión 01010101.
     */
    public String getProductKey() {
        return productKey;
    }

    public CreatePosSaleParamsItem setProductKey(String productKey) {
        this.productKey = productKey;
        return this;
    }

    /**
     * Concepto libre: su clave de unidad del SAT. Por omisión H87.
     */
    public String getUnitKey() {
        return unitKey;
    }

    public CreatePosSaleParamsItem setUnitKey(String unitKey) {
        this.unitKey = unitKey;
        return this;
    }

    /**
     * Concepto libre: su tasa de IVA. Por omisión 0.16.
     * <p>
     * Valores: 0, 0.16, 0.08, exento.
     */
    public String getIva() {
        return iva;
    }

    public CreatePosSaleParamsItem setIva(String iva) {
        this.iva = iva;
        return this;
    }

    /**
     * Descuento del renglón, en porcentaje.
     */
    public BigDecimal getDiscountPct() {
        return discountPct;
    }

    public CreatePosSaleParamsItem setDiscountPct(BigDecimal discountPct) {
        this.discountPct = discountPct;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsItem setDiscountPct(double discountPct) {
        return setDiscountPct(BigDecimal.valueOf(discountPct));
    }

    /**
     * Descuento del renglón, en pesos.
     */
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public CreatePosSaleParamsItem setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsItem setDiscountAmount(double discountAmount) {
        return setDiscountAmount(BigDecimal.valueOf(discountAmount));
    }

    /**
     * La variante elegida del producto (talla, tamaño…).
     */
    public String getVariantId() {
        return variantId;
    }

    public CreatePosSaleParamsItem setVariantId(String variantId) {
        this.variantId = variantId;
        return this;
    }

    /**
     * Los modificadores elegidos del producto.
     */
    public List<String> getModifierOptionIds() {
        return modifierOptionIds;
    }

    public CreatePosSaleParamsItem setModifierOptionIds(List<String> modifierOptionIds) {
        this.modifierOptionIds = modifierOptionIds;
        return this;
    }

    /**
     * Nota del renglón (cocina, empaque…).
     */
    public String getNote() {
        return note;
    }

    public CreatePosSaleParamsItem setNote(String note) {
        this.note = note;
        return this;
    }
}
