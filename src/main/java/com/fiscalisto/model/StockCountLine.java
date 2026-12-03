// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * StockCountLine: Un producto (y lote) de un conteo: lo esperado y lo contado.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockCountLine {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Siempre stock_count_line.
     */
    @JsonProperty("object")
    private String object;

    /**
     * El conteo (cnt_…).
     */
    @JsonProperty("count")
    private String count;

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
     * Lo que el sistema esperaba al empezar el conteo.
     */
    @JsonProperty("expected")
    private BigDecimal expected;

    /**
     * Lo que se contó, o null si falta contarlo.
     */
    @JsonProperty("counted")
    private BigDecimal counted;

    /**
     * counted − expected, o null si falta contarlo.
     */
    @JsonProperty("difference")
    private BigDecimal difference;

    /**
     * Cuándo se contó, o null.
     */
    @JsonProperty("counted_at")
    private String countedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public StockCountLine setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public StockCountLine setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre stock_count_line.
     */
    public String getObject() {
        return object;
    }

    public StockCountLine setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El conteo (cnt_…).
     */
    public String getCount() {
        return count;
    }

    public StockCountLine setCount(String count) {
        this.count = count;
        return this;
    }

    /**
     * El producto (prd_…).
     */
    public StringOr<Product> getProduct() {
        return product;
    }

    public StockCountLine setProduct(StringOr<Product> product) {
        this.product = product;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public StockCountLine setProduct(String id) {
        return setProduct(StringOr.<Product>id(id));
    }

    @JsonIgnore
    public StockCountLine setProduct(Product product) {
        return setProduct(StringOr.of(product));
    }

    /**
     * El lote o número de serie, o null.
     */
    public String getLot() {
        return lot;
    }

    public StockCountLine setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * Lo que el sistema esperaba al empezar el conteo.
     */
    public BigDecimal getExpected() {
        return expected;
    }

    public StockCountLine setExpected(BigDecimal expected) {
        this.expected = expected;
        return this;
    }

    @JsonIgnore
    public StockCountLine setExpected(double expected) {
        return setExpected(BigDecimal.valueOf(expected));
    }

    /**
     * Lo que se contó, o null si falta contarlo.
     */
    public BigDecimal getCounted() {
        return counted;
    }

    public StockCountLine setCounted(BigDecimal counted) {
        this.counted = counted;
        return this;
    }

    @JsonIgnore
    public StockCountLine setCounted(double counted) {
        return setCounted(BigDecimal.valueOf(counted));
    }

    /**
     * counted − expected, o null si falta contarlo.
     */
    public BigDecimal getDifference() {
        return difference;
    }

    public StockCountLine setDifference(BigDecimal difference) {
        this.difference = difference;
        return this;
    }

    @JsonIgnore
    public StockCountLine setDifference(double difference) {
        return setDifference(BigDecimal.valueOf(difference));
    }

    /**
     * Cuándo se contó, o null.
     */
    public String getCountedAt() {
        return countedAt;
    }

    public StockCountLine setCountedAt(String countedAt) {
        this.countedAt = countedAt;
        return this;
    }
}
