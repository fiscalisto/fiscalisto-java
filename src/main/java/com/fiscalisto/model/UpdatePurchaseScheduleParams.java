// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdatePurchaseScheduleParams: los campos de «Cambiar una compra frecuente».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePurchaseScheduleParams {
    /**
     * Su nombre: «Verduras de los lunes».
     */
    @JsonProperty("name")
    private String name;

    /**
     * El almacén donde se recibe (whs_…).
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * El proveedor.
     */
    @JsonProperty("supplier")
    private UpdatePurchaseScheduleParamsSupplier supplier;

    /**
     * Lo que se pide.
     */
    @JsonProperty("lines")
    private List<UpdatePurchaseScheduleParamsLine> lines;

    /**
     * weekly (cada semana), monthly (cada mes) o none (solo a mano).
     * <p>
     * Valores: weekly, monthly, none.
     */
    @JsonProperty("repeat")
    private String repeat;

    /**
     * weekly: días de la semana (0 domingo … 6 sábado); monthly: días del mes (31 = el último).
     */
    @JsonProperty("days")
    private List<Long> days;

    /**
     * remind: recuerda hacer la orden; draft: hace la orden en borrador.
     * <p>
     * Valores: remind, draft.
     */
    @JsonProperty("action")
    private String action;

    /**
     * A quién avisarle (mem_…, solo en una empresa). Por omisión, a nadie más.
     */
    @JsonProperty("notify")
    private List<String> notify;

    /**
     * true: pausada (no corre).
     */
    @JsonProperty("paused")
    private Boolean paused;

    /**
     * Su nombre: «Verduras de los lunes».
     */
    public String getName() {
        return name;
    }

    public UpdatePurchaseScheduleParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El almacén donde se recibe (whs_…).
     */
    public String getWarehouse() {
        return warehouse;
    }

    public UpdatePurchaseScheduleParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * El proveedor.
     */
    public UpdatePurchaseScheduleParamsSupplier getSupplier() {
        return supplier;
    }

    public UpdatePurchaseScheduleParams setSupplier(UpdatePurchaseScheduleParamsSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * Lo que se pide.
     */
    public List<UpdatePurchaseScheduleParamsLine> getLines() {
        return lines;
    }

    public UpdatePurchaseScheduleParams setLines(List<UpdatePurchaseScheduleParamsLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * weekly (cada semana), monthly (cada mes) o none (solo a mano).
     * <p>
     * Valores: weekly, monthly, none.
     */
    public String getRepeat() {
        return repeat;
    }

    public UpdatePurchaseScheduleParams setRepeat(String repeat) {
        this.repeat = repeat;
        return this;
    }

    /**
     * weekly: días de la semana (0 domingo … 6 sábado); monthly: días del mes (31 = el último).
     */
    public List<Long> getDays() {
        return days;
    }

    public UpdatePurchaseScheduleParams setDays(List<Long> days) {
        this.days = days;
        return this;
    }

    /**
     * remind: recuerda hacer la orden; draft: hace la orden en borrador.
     * <p>
     * Valores: remind, draft.
     */
    public String getAction() {
        return action;
    }

    public UpdatePurchaseScheduleParams setAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * A quién avisarle (mem_…, solo en una empresa). Por omisión, a nadie más.
     */
    public List<String> getNotify() {
        return notify;
    }

    public UpdatePurchaseScheduleParams setNotify(List<String> notify) {
        this.notify = notify;
        return this;
    }

    /**
     * true: pausada (no corre).
     */
    public Boolean getPaused() {
        return paused;
    }

    public UpdatePurchaseScheduleParams setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }
}
