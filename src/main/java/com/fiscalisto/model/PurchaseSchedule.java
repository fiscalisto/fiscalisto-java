// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseSchedule: Una compra frecuente (Compras › Compras frecuentes): lo mismo al mismo proveedor en sus días, como recordatorio o como borrador de orden.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseSchedule {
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
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * El almacén (whs_…).
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * El proveedor.
     */
    @JsonProperty("supplier")
    private PurchaseScheduleSupplier supplier;

    /**
     * weekly, monthly o none.
     * <p>
     * Valores: weekly, monthly, none.
     */
    @JsonProperty("repeat")
    private String repeat;

    /**
     * Sus días.
     */
    @JsonProperty("days")
    private List<Long> days;

    /**
     * remind: recuerda; draft: hace el borrador.
     * <p>
     * Valores: remind, draft.
     */
    @JsonProperty("action")
    private String action;

    /**
     * A quién le avisa (mem_…).
     */
    @JsonProperty("notify")
    private List<String> notify;

    /**
     * true si está pausada.
     */
    @JsonProperty("paused")
    private Boolean paused;

    /**
     * Cuándo corre la siguiente vez.
     */
    @JsonProperty("next_on")
    private String nextOn;

    /**
     * Cuándo corrió la última vez.
     */
    @JsonProperty("last_run_on")
    private String lastRunOn;

    /**
     * La última orden que hizo (pur_…).
     */
    @JsonProperty("last_purchase_order")
    private String lastPurchaseOrder;

    /**
     * Lo que se pide.
     */
    @JsonProperty("lines")
    private List<PurchaseScheduleLine> lines;

    /**
     * Lo que costaría, antes de IVA, al último precio del proveedor. null sin inventario:costos.
     */
    @JsonProperty("estimate")
    private BigDecimal estimate;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public PurchaseSchedule setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PurchaseSchedule setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseSchedule setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public PurchaseSchedule setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El almacén (whs_…).
     */
    public String getWarehouse() {
        return warehouse;
    }

    public PurchaseSchedule setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * El proveedor.
     */
    public PurchaseScheduleSupplier getSupplier() {
        return supplier;
    }

    public PurchaseSchedule setSupplier(PurchaseScheduleSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * weekly, monthly o none.
     * <p>
     * Valores: weekly, monthly, none.
     */
    public String getRepeat() {
        return repeat;
    }

    public PurchaseSchedule setRepeat(String repeat) {
        this.repeat = repeat;
        return this;
    }

    /**
     * Sus días.
     */
    public List<Long> getDays() {
        return days;
    }

    public PurchaseSchedule setDays(List<Long> days) {
        this.days = days;
        return this;
    }

    /**
     * remind: recuerda; draft: hace el borrador.
     * <p>
     * Valores: remind, draft.
     */
    public String getAction() {
        return action;
    }

    public PurchaseSchedule setAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * A quién le avisa (mem_…).
     */
    public List<String> getNotify() {
        return notify;
    }

    public PurchaseSchedule setNotify(List<String> notify) {
        this.notify = notify;
        return this;
    }

    /**
     * true si está pausada.
     */
    public Boolean getPaused() {
        return paused;
    }

    public PurchaseSchedule setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }

    /**
     * Cuándo corre la siguiente vez.
     */
    public String getNextOn() {
        return nextOn;
    }

    public PurchaseSchedule setNextOn(String nextOn) {
        this.nextOn = nextOn;
        return this;
    }

    /**
     * Cuándo corrió la última vez.
     */
    public String getLastRunOn() {
        return lastRunOn;
    }

    public PurchaseSchedule setLastRunOn(String lastRunOn) {
        this.lastRunOn = lastRunOn;
        return this;
    }

    /**
     * La última orden que hizo (pur_…).
     */
    public String getLastPurchaseOrder() {
        return lastPurchaseOrder;
    }

    public PurchaseSchedule setLastPurchaseOrder(String lastPurchaseOrder) {
        this.lastPurchaseOrder = lastPurchaseOrder;
        return this;
    }

    /**
     * Lo que se pide.
     */
    public List<PurchaseScheduleLine> getLines() {
        return lines;
    }

    public PurchaseSchedule setLines(List<PurchaseScheduleLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Lo que costaría, antes de IVA, al último precio del proveedor. null sin inventario:costos.
     */
    public BigDecimal getEstimate() {
        return estimate;
    }

    public PurchaseSchedule setEstimate(BigDecimal estimate) {
        this.estimate = estimate;
        return this;
    }

    @JsonIgnore
    public PurchaseSchedule setEstimate(double estimate) {
        return setEstimate(BigDecimal.valueOf(estimate));
    }
}
