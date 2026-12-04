// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * TaxDeadlinesDeadline: TaxDeadlinesDeadline.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TaxDeadlinesDeadline {
    /**
     * mensual, diot, balanza, anual, informativa, partes_relacionadas, constancias_retenciones…
     */
    @JsonProperty("obligation")
    private String obligation;

    /**
     * El paso que la marca en POST /v1/accounting/close_steps.
     */
    @JsonProperty("step")
    private String step;

    /**
     * AAAA-MM, o AAAA si es anual.
     */
    @JsonProperty("period")
    private String period;

    /**
     * Qué es, en palabras.
     */
    @JsonProperty("title")
    private String title;

    /**
     * Su fecha límite. Un pago que cae en viernes o día inhábil pasa al siguiente día hábil (CFF 12).
     */
    @JsonProperty("due_on")
    private String dueOn;

    /**
     * Con la prórroga por el sexto dígito del RFC, o null.
     */
    @JsonProperty("due_extended_on")
    private String dueExtendedOn;

    /**
     * Días hábiles hasta due_on; negativo si venció.
     */
    @JsonProperty("business_days_left")
    private Long businessDaysLeft;

    /**
     * Su fundamento.
     */
    @JsonProperty("basis")
    private String basis;

    /**
     * Lo que falta saber para decir si se debe, o null.
     */
    @JsonProperty("to_confirm")
    private String toConfirm;

    /**
     * Persona física: el año cuyos ingresos deciden si se presenta (regla 2.8.1.17), o null.
     */
    @JsonProperty("depends_on_income_of")
    private Long dependsOnIncomeOf;

    /**
     * Cuándo se presentó (por el SAT o la marca de una persona), o null.
     */
    @JsonProperty("filed_on")
    private String filedOn;

    /**
     * sat si lo muestra el SAT; manual si solo una persona lo marcó; null.
     * <p>
     * Valores: sat, manual.
     */
    @JsonProperty("filed_by")
    private String filedBy;

    /**
     * true si una persona la marcó presentada.
     */
    @JsonProperty("marked")
    private Boolean marked;

    /**
     * Lo que muestra el SAT de esa obligación, o null.
     */
    @JsonProperty("sat_record")
    private TaxDeadlinesDeadlineSatRecord satRecord;

    /**
     * mensual, diot, balanza, anual, informativa, partes_relacionadas, constancias_retenciones…
     */
    public String getObligation() {
        return obligation;
    }

    public TaxDeadlinesDeadline setObligation(String obligation) {
        this.obligation = obligation;
        return this;
    }

    /**
     * El paso que la marca en POST /v1/accounting/close_steps.
     */
    public String getStep() {
        return step;
    }

    public TaxDeadlinesDeadline setStep(String step) {
        this.step = step;
        return this;
    }

    /**
     * AAAA-MM, o AAAA si es anual.
     */
    public String getPeriod() {
        return period;
    }

    public TaxDeadlinesDeadline setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * Qué es, en palabras.
     */
    public String getTitle() {
        return title;
    }

    public TaxDeadlinesDeadline setTitle(String title) {
        this.title = title;
        return this;
    }

    /**
     * Su fecha límite. Un pago que cae en viernes o día inhábil pasa al siguiente día hábil (CFF 12).
     */
    public String getDueOn() {
        return dueOn;
    }

    public TaxDeadlinesDeadline setDueOn(String dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    /**
     * Con la prórroga por el sexto dígito del RFC, o null.
     */
    public String getDueExtendedOn() {
        return dueExtendedOn;
    }

    public TaxDeadlinesDeadline setDueExtendedOn(String dueExtendedOn) {
        this.dueExtendedOn = dueExtendedOn;
        return this;
    }

    /**
     * Días hábiles hasta due_on; negativo si venció.
     */
    public Long getBusinessDaysLeft() {
        return businessDaysLeft;
    }

    public TaxDeadlinesDeadline setBusinessDaysLeft(Long businessDaysLeft) {
        this.businessDaysLeft = businessDaysLeft;
        return this;
    }

    @JsonIgnore
    public TaxDeadlinesDeadline setBusinessDaysLeft(long businessDaysLeft) {
        return setBusinessDaysLeft(Long.valueOf(businessDaysLeft));
    }

    /**
     * Su fundamento.
     */
    public String getBasis() {
        return basis;
    }

    public TaxDeadlinesDeadline setBasis(String basis) {
        this.basis = basis;
        return this;
    }

    /**
     * Lo que falta saber para decir si se debe, o null.
     */
    public String getToConfirm() {
        return toConfirm;
    }

    public TaxDeadlinesDeadline setToConfirm(String toConfirm) {
        this.toConfirm = toConfirm;
        return this;
    }

    /**
     * Persona física: el año cuyos ingresos deciden si se presenta (regla 2.8.1.17), o null.
     */
    public Long getDependsOnIncomeOf() {
        return dependsOnIncomeOf;
    }

    public TaxDeadlinesDeadline setDependsOnIncomeOf(Long dependsOnIncomeOf) {
        this.dependsOnIncomeOf = dependsOnIncomeOf;
        return this;
    }

    @JsonIgnore
    public TaxDeadlinesDeadline setDependsOnIncomeOf(long dependsOnIncomeOf) {
        return setDependsOnIncomeOf(Long.valueOf(dependsOnIncomeOf));
    }

    /**
     * Cuándo se presentó (por el SAT o la marca de una persona), o null.
     */
    public String getFiledOn() {
        return filedOn;
    }

    public TaxDeadlinesDeadline setFiledOn(String filedOn) {
        this.filedOn = filedOn;
        return this;
    }

    /**
     * sat si lo muestra el SAT; manual si solo una persona lo marcó; null.
     * <p>
     * Valores: sat, manual.
     */
    public String getFiledBy() {
        return filedBy;
    }

    public TaxDeadlinesDeadline setFiledBy(String filedBy) {
        this.filedBy = filedBy;
        return this;
    }

    /**
     * true si una persona la marcó presentada.
     */
    public Boolean getMarked() {
        return marked;
    }

    public TaxDeadlinesDeadline setMarked(Boolean marked) {
        this.marked = marked;
        return this;
    }

    /**
     * Lo que muestra el SAT de esa obligación, o null.
     */
    public TaxDeadlinesDeadlineSatRecord getSatRecord() {
        return satRecord;
    }

    public TaxDeadlinesDeadline setSatRecord(TaxDeadlinesDeadlineSatRecord satRecord) {
        this.satRecord = satRecord;
        return this;
    }
}
