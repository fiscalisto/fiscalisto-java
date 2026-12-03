// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateRecurringInvoiceInpcParams: los campos de «Actualizar con el INPC cada año».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateRecurringInvoiceInpcParams {
    /**
     * El mes del ajuste (1 a 12). Obligatorio la primera vez.
     */
    @JsonProperty("month")
    private Long month;

    /**
     * El INPC base (el del contrato o del último ajuste), AAAA-MM, desde 2018-07. Obligatorio la primera vez.
     */
    @JsonProperty("base_period")
    private String basePeriod;

    /**
     * Cómo se redondea el precio nuevo: al centavo, al peso o a la decena. Por omisión cent.
     * <p>
     * Valores: cent, peso, ten.
     */
    @JsonProperty("rounding")
    private String rounding;

    /**
     * Tope anual en %; null: sin tope.
     */
    @JsonProperty("cap_percent")
    private BigDecimal capPercent;

    /**
     * Mínimo anual en %; null: sin mínimo.
     */
    @JsonProperty("floor_percent")
    private BigDecimal floorPercent;

    /**
     * propose: deja el ajuste para aceptarlo, cambiarlo o mantener el precio (GET /v1/inpc_adjustments); auto: lo aplica solo. Por omisión propose.
     * <p>
     * Valores: propose, auto.
     */
    @JsonProperty("apply")
    private String apply;

    /**
     * Escribirle al cliente con el precio nuevo y cómo se calculó. Por omisión false.
     */
    @JsonProperty("notify_customer")
    private Boolean notifyCustomer;

    /**
     * El mes del ajuste (1 a 12). Obligatorio la primera vez.
     */
    public Long getMonth() {
        return month;
    }

    public UpdateRecurringInvoiceInpcParams setMonth(Long month) {
        this.month = month;
        return this;
    }

    @JsonIgnore
    public UpdateRecurringInvoiceInpcParams setMonth(long month) {
        return setMonth(Long.valueOf(month));
    }

    /**
     * El INPC base (el del contrato o del último ajuste), AAAA-MM, desde 2018-07. Obligatorio la primera vez.
     */
    public String getBasePeriod() {
        return basePeriod;
    }

    public UpdateRecurringInvoiceInpcParams setBasePeriod(String basePeriod) {
        this.basePeriod = basePeriod;
        return this;
    }

    /**
     * Cómo se redondea el precio nuevo: al centavo, al peso o a la decena. Por omisión cent.
     * <p>
     * Valores: cent, peso, ten.
     */
    public String getRounding() {
        return rounding;
    }

    public UpdateRecurringInvoiceInpcParams setRounding(String rounding) {
        this.rounding = rounding;
        return this;
    }

    /**
     * Tope anual en %; null: sin tope.
     */
    public BigDecimal getCapPercent() {
        return capPercent;
    }

    public UpdateRecurringInvoiceInpcParams setCapPercent(BigDecimal capPercent) {
        this.capPercent = capPercent;
        return this;
    }

    @JsonIgnore
    public UpdateRecurringInvoiceInpcParams setCapPercent(double capPercent) {
        return setCapPercent(BigDecimal.valueOf(capPercent));
    }

    /**
     * Mínimo anual en %; null: sin mínimo.
     */
    public BigDecimal getFloorPercent() {
        return floorPercent;
    }

    public UpdateRecurringInvoiceInpcParams setFloorPercent(BigDecimal floorPercent) {
        this.floorPercent = floorPercent;
        return this;
    }

    @JsonIgnore
    public UpdateRecurringInvoiceInpcParams setFloorPercent(double floorPercent) {
        return setFloorPercent(BigDecimal.valueOf(floorPercent));
    }

    /**
     * propose: deja el ajuste para aceptarlo, cambiarlo o mantener el precio (GET /v1/inpc_adjustments); auto: lo aplica solo. Por omisión propose.
     * <p>
     * Valores: propose, auto.
     */
    public String getApply() {
        return apply;
    }

    public UpdateRecurringInvoiceInpcParams setApply(String apply) {
        this.apply = apply;
        return this;
    }

    /**
     * Escribirle al cliente con el precio nuevo y cómo se calculó. Por omisión false.
     */
    public Boolean getNotifyCustomer() {
        return notifyCustomer;
    }

    public UpdateRecurringInvoiceInpcParams setNotifyCustomer(Boolean notifyCustomer) {
        this.notifyCustomer = notifyCustomer;
        return this;
    }
}
