// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreatePurchaseScheduleParams: los campos de «Crear una compra frecuente».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseScheduleParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nombre: «Verduras de los lunes».
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * El almacén donde se recibe (whs_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * El proveedor.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("supplier")
    private CreatePurchaseScheduleParamsSupplier supplier;

    /**
     * Lo que se pide.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("lines")
    private List<CreatePurchaseScheduleParamsLine> lines;

    /**
     * weekly (cada semana), monthly (cada mes) o none (solo a mano).
     * <p>
     * Valores: weekly, monthly, none.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("repeat")
    private String repeat;

    /**
     * weekly: días de la semana (0 domingo … 6 sábado); monthly: días del mes (31 = el último).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("days")
    private List<Long> days;

    /**
     * remind: recuerda hacer la orden; draft: hace la orden en borrador.
     * <p>
     * Valores: remind, draft.
     * <p>
     * Obligatorio.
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
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePurchaseScheduleParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nombre: «Verduras de los lunes».
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public CreatePurchaseScheduleParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El almacén donde se recibe (whs_…).
     * <p>
     * Obligatorio.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public CreatePurchaseScheduleParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * El proveedor.
     * <p>
     * Obligatorio.
     */
    public CreatePurchaseScheduleParamsSupplier getSupplier() {
        return supplier;
    }

    public CreatePurchaseScheduleParams setSupplier(CreatePurchaseScheduleParamsSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * Lo que se pide.
     * <p>
     * Obligatorio.
     */
    public List<CreatePurchaseScheduleParamsLine> getLines() {
        return lines;
    }

    public CreatePurchaseScheduleParams setLines(List<CreatePurchaseScheduleParamsLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * weekly (cada semana), monthly (cada mes) o none (solo a mano).
     * <p>
     * Valores: weekly, monthly, none.
     * <p>
     * Obligatorio.
     */
    public String getRepeat() {
        return repeat;
    }

    public CreatePurchaseScheduleParams setRepeat(String repeat) {
        this.repeat = repeat;
        return this;
    }

    /**
     * weekly: días de la semana (0 domingo … 6 sábado); monthly: días del mes (31 = el último).
     * <p>
     * Obligatorio.
     */
    public List<Long> getDays() {
        return days;
    }

    public CreatePurchaseScheduleParams setDays(List<Long> days) {
        this.days = days;
        return this;
    }

    /**
     * remind: recuerda hacer la orden; draft: hace la orden en borrador.
     * <p>
     * Valores: remind, draft.
     * <p>
     * Obligatorio.
     */
    public String getAction() {
        return action;
    }

    public CreatePurchaseScheduleParams setAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * A quién avisarle (mem_…, solo en una empresa). Por omisión, a nadie más.
     */
    public List<String> getNotify() {
        return notify;
    }

    public CreatePurchaseScheduleParams setNotify(List<String> notify) {
        this.notify = notify;
        return this;
    }

    /**
     * true: pausada (no corre).
     */
    public Boolean getPaused() {
        return paused;
    }

    public CreatePurchaseScheduleParams setPaused(Boolean paused) {
        this.paused = paused;
        return this;
    }
}
