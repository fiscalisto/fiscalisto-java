// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * InventoryReportRow: InventoryReportRow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InventoryReportRow {
    /**
     * El producto (prd_…).
     */
    @JsonProperty("product")
    private StringOr<Product> product;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su SKU, o null.
     */
    @JsonProperty("sku")
    private String sku;

    /**
     * Lo que hay (al día, en valuation).
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Lo que vale, en pesos sin IVA.
     */
    @JsonProperty("value")
    private BigDecimal value;

    /**
     * valuation: su precio de lista sin IVA.
     */
    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    /**
     * rotation, slow_moving: lo vendido en el periodo.
     */
    @JsonProperty("sold")
    private BigDecimal sold;

    /**
     * rotation, slow_moving, abc: lo que costó lo vendido en el periodo.
     */
    @JsonProperty("cost_of_sales")
    private BigDecimal costOfSales;

    /**
     * rotation: cuántos días dura lo que hay al ritmo del periodo.
     */
    @JsonProperty("days_of_stock")
    private BigDecimal daysOfStock;

    /**
     * rotation: cuántas veces rotó en el periodo.
     */
    @JsonProperty("turns")
    private BigDecimal turns;

    /**
     * rotation, slow_moving: su última salida (AAAA-MM-DD).
     */
    @JsonProperty("last_exit")
    private String lastExit;

    /**
     * rotation: un mínimo que cubre su tiempo de entrega más una semana.
     */
    @JsonProperty("suggested_min")
    private BigDecimal suggestedMin;

    /**
     * expiring: el lote.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * expiring: su caducidad (AAAA-MM-DD).
     */
    @JsonProperty("expires_on")
    private String expiresOn;

    /**
     * expiring: el almacén (whs_…) donde está.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * abc: su parte del costo de ventas, en %.
     */
    @JsonProperty("share")
    private BigDecimal share;

    /**
     * abc: la parte acumulada, en %.
     */
    @JsonProperty("cumulative_share")
    private BigDecimal cumulativeShare;

    /**
     * abc: su grupo.
     * <p>
     * Valores: A, B, C.
     */
    @JsonProperty("group")
    private String group;

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public InventoryReportRow setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InventoryReportRow setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public InventoryReportRow setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public InventoryReportRow setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Su SKU, o null.
     */
    public String getSku() {
        return sku;
    }

    public InventoryReportRow setSku(String sku) {
        this.sku = sku;
        return this;
    }

    /**
     * Lo que hay (al día, en valuation).
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public InventoryReportRow setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Lo que vale, en pesos sin IVA.
     */
    public BigDecimal getValue() {
        return value;
    }

    public InventoryReportRow setValue(BigDecimal value) {
        this.value = value;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setValue(double value) {
        return setValue(BigDecimal.valueOf(value));
    }

    /**
     * valuation: su precio de lista sin IVA.
     */
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public InventoryReportRow setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setUnitPrice(double unitPrice) {
        return setUnitPrice(BigDecimal.valueOf(unitPrice));
    }

    /**
     * rotation, slow_moving: lo vendido en el periodo.
     */
    public BigDecimal getSold() {
        return sold;
    }

    public InventoryReportRow setSold(BigDecimal sold) {
        this.sold = sold;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setSold(double sold) {
        return setSold(BigDecimal.valueOf(sold));
    }

    /**
     * rotation, slow_moving, abc: lo que costó lo vendido en el periodo.
     */
    public BigDecimal getCostOfSales() {
        return costOfSales;
    }

    public InventoryReportRow setCostOfSales(BigDecimal costOfSales) {
        this.costOfSales = costOfSales;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setCostOfSales(double costOfSales) {
        return setCostOfSales(BigDecimal.valueOf(costOfSales));
    }

    /**
     * rotation: cuántos días dura lo que hay al ritmo del periodo.
     */
    public BigDecimal getDaysOfStock() {
        return daysOfStock;
    }

    public InventoryReportRow setDaysOfStock(BigDecimal daysOfStock) {
        this.daysOfStock = daysOfStock;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setDaysOfStock(double daysOfStock) {
        return setDaysOfStock(BigDecimal.valueOf(daysOfStock));
    }

    /**
     * rotation: cuántas veces rotó en el periodo.
     */
    public BigDecimal getTurns() {
        return turns;
    }

    public InventoryReportRow setTurns(BigDecimal turns) {
        this.turns = turns;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setTurns(double turns) {
        return setTurns(BigDecimal.valueOf(turns));
    }

    /**
     * rotation, slow_moving: su última salida (AAAA-MM-DD).
     */
    public String getLastExit() {
        return lastExit;
    }

    public InventoryReportRow setLastExit(String lastExit) {
        this.lastExit = lastExit;
        return this;
    }

    /**
     * rotation: un mínimo que cubre su tiempo de entrega más una semana.
     */
    public BigDecimal getSuggestedMin() {
        return suggestedMin;
    }

    public InventoryReportRow setSuggestedMin(BigDecimal suggestedMin) {
        this.suggestedMin = suggestedMin;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setSuggestedMin(double suggestedMin) {
        return setSuggestedMin(BigDecimal.valueOf(suggestedMin));
    }

    /**
     * expiring: el lote.
     */
    public String getLot() {
        return lot;
    }

    public InventoryReportRow setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * expiring: su caducidad (AAAA-MM-DD).
     */
    public String getExpiresOn() {
        return expiresOn;
    }

    public InventoryReportRow setExpiresOn(String expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    /**
     * expiring: el almacén (whs_…) donde está.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public InventoryReportRow setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * abc: su parte del costo de ventas, en %.
     */
    public BigDecimal getShare() {
        return share;
    }

    public InventoryReportRow setShare(BigDecimal share) {
        this.share = share;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setShare(double share) {
        return setShare(BigDecimal.valueOf(share));
    }

    /**
     * abc: la parte acumulada, en %.
     */
    public BigDecimal getCumulativeShare() {
        return cumulativeShare;
    }

    public InventoryReportRow setCumulativeShare(BigDecimal cumulativeShare) {
        this.cumulativeShare = cumulativeShare;
        return this;
    }

    @JsonIgnore
    public InventoryReportRow setCumulativeShare(double cumulativeShare) {
        return setCumulativeShare(BigDecimal.valueOf(cumulativeShare));
    }

    /**
     * abc: su grupo.
     * <p>
     * Valores: A, B, C.
     */
    public String getGroup() {
        return group;
    }

    public InventoryReportRow setGroup(String group) {
        this.group = group;
        return this;
    }
}
