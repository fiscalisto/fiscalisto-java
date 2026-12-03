// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * StockCount: Un conteo físico de un almacén: lo que se cuenta de cada producto contra lo que dice el sistema; al aplicarlo, las diferencias son un ajuste «Conteo físico».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockCount {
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
     * Siempre stock_count.
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * El almacén que se cuenta (whs_…).
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * open (contando), pending_approval (sus diferencias esperan aprobación en su ajuste), applied o canceled.
     * <p>
     * Valores: open, pending_approval, applied, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * true si es a ciegas: la app no muestra lo esperado a quien cuenta.
     */
    @JsonProperty("blind")
    private Boolean blind;

    /**
     * Cuántas líneas tiene (producto y lote).
     */
    @JsonProperty("lines")
    private Long lines;

    /**
     * Cuántas ya se contaron.
     */
    @JsonProperty("counted")
    private Long counted;

    /**
     * El ajuste (adj_…) con sus diferencias, al aplicarlo; null si no hubo o no se ha aplicado.
     */
    @JsonProperty("adjustment")
    private String adjustment;

    /**
     * Cuándo se empezó.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo se aplicó, o null.
     */
    @JsonProperty("applied_at")
    private String appliedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public StockCount setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public StockCount setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre stock_count.
     */
    public String getObject() {
        return object;
    }

    public StockCount setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public StockCount setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public StockCount setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public StockCount setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El almacén que se cuenta (whs_…).
     */
    public String getWarehouse() {
        return warehouse;
    }

    public StockCount setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public StockCount setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * open (contando), pending_approval (sus diferencias esperan aprobación en su ajuste), applied o canceled.
     * <p>
     * Valores: open, pending_approval, applied, canceled.
     */
    public String getStatus() {
        return status;
    }

    public StockCount setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * true si es a ciegas: la app no muestra lo esperado a quien cuenta.
     */
    public Boolean getBlind() {
        return blind;
    }

    public StockCount setBlind(Boolean blind) {
        this.blind = blind;
        return this;
    }

    /**
     * Cuántas líneas tiene (producto y lote).
     */
    public Long getLines() {
        return lines;
    }

    public StockCount setLines(Long lines) {
        this.lines = lines;
        return this;
    }

    @JsonIgnore
    public StockCount setLines(long lines) {
        return setLines(Long.valueOf(lines));
    }

    /**
     * Cuántas ya se contaron.
     */
    public Long getCounted() {
        return counted;
    }

    public StockCount setCounted(Long counted) {
        this.counted = counted;
        return this;
    }

    @JsonIgnore
    public StockCount setCounted(long counted) {
        return setCounted(Long.valueOf(counted));
    }

    /**
     * El ajuste (adj_…) con sus diferencias, al aplicarlo; null si no hubo o no se ha aplicado.
     */
    public String getAdjustment() {
        return adjustment;
    }

    public StockCount setAdjustment(String adjustment) {
        this.adjustment = adjustment;
        return this;
    }

    /**
     * Cuándo se empezó.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public StockCount setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo se aplicó, o null.
     */
    public String getAppliedAt() {
        return appliedAt;
    }

    public StockCount setAppliedAt(String appliedAt) {
        this.appliedAt = appliedAt;
        return this;
    }
}
