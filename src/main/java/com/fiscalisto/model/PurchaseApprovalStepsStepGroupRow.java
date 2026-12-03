// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseApprovalStepsStepGroupRow: PurchaseApprovalStepsStepGroupRow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseApprovalStepsStepGroupRow {
    /**
     * La condición.
     */
    @JsonProperty("field")
    private String field;

    /**
     * is o not.
     * <p>
     * Valores: is, not.
     */
    @JsonProperty("operator")
    private String operator;

    /**
     * Sus valores.
     */
    @JsonProperty("values")
    private List<String> values;

    /**
     * Con amount: desde.
     */
    @JsonProperty("min")
    private BigDecimal min;

    /**
     * Con amount: hasta.
     */
    @JsonProperty("max")
    private BigDecimal max;

    /**
     * La condición.
     */
    public String getField() {
        return field;
    }

    public PurchaseApprovalStepsStepGroupRow setField(String field) {
        this.field = field;
        return this;
    }

    /**
     * is o not.
     * <p>
     * Valores: is, not.
     */
    public String getOperator() {
        return operator;
    }

    public PurchaseApprovalStepsStepGroupRow setOperator(String operator) {
        this.operator = operator;
        return this;
    }

    /**
     * Sus valores.
     */
    public List<String> getValues() {
        return values;
    }

    public PurchaseApprovalStepsStepGroupRow setValues(List<String> values) {
        this.values = values;
        return this;
    }

    /**
     * Con amount: desde.
     */
    public BigDecimal getMin() {
        return min;
    }

    public PurchaseApprovalStepsStepGroupRow setMin(BigDecimal min) {
        this.min = min;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStepGroupRow setMin(double min) {
        return setMin(BigDecimal.valueOf(min));
    }

    /**
     * Con amount: hasta.
     */
    public BigDecimal getMax() {
        return max;
    }

    public PurchaseApprovalStepsStepGroupRow setMax(BigDecimal max) {
        this.max = max;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStepGroupRow setMax(double max) {
        return setMax(BigDecimal.valueOf(max));
    }
}
