// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * SetPurchaseApprovalStepsParamsStepGroupRow: SetPurchaseApprovalStepsParamsStepGroupRow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseApprovalStepsParamsStepGroupRow {
    /**
     * La condición: una de conditions, amount (un rango del total) o price_rise, foreign_supplier, new_supplier (sí o no).
     * <p>
     * Valores: categories, products, suppliers, rfcs, warehouses, projects, members, areas, currencies, payment, amount, price_rise, foreign_supplier, new_supplier.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("field")
    private String field;

    /**
     * Con listas: is (por omisión) o not.
     * <p>
     * Valores: is, not.
     */
    @JsonProperty("operator")
    private String operator;

    /**
     * Con listas: sus valores, como en conditions.
     */
    @JsonProperty("values")
    private List<String> values;

    /**
     * Con amount: desde (MXN, con IVA).
     */
    @JsonProperty("min")
    private BigDecimal min;

    /**
     * Con amount: hasta.
     */
    @JsonProperty("max")
    private BigDecimal max;

    /**
     * La condición: una de conditions, amount (un rango del total) o price_rise, foreign_supplier, new_supplier (sí o no).
     * <p>
     * Valores: categories, products, suppliers, rfcs, warehouses, projects, members, areas, currencies, payment, amount, price_rise, foreign_supplier, new_supplier.
     * <p>
     * Obligatorio.
     */
    public String getField() {
        return field;
    }

    public SetPurchaseApprovalStepsParamsStepGroupRow setField(String field) {
        this.field = field;
        return this;
    }

    /**
     * Con listas: is (por omisión) o not.
     * <p>
     * Valores: is, not.
     */
    public String getOperator() {
        return operator;
    }

    public SetPurchaseApprovalStepsParamsStepGroupRow setOperator(String operator) {
        this.operator = operator;
        return this;
    }

    /**
     * Con listas: sus valores, como en conditions.
     */
    public List<String> getValues() {
        return values;
    }

    public SetPurchaseApprovalStepsParamsStepGroupRow setValues(List<String> values) {
        this.values = values;
        return this;
    }

    /**
     * Con amount: desde (MXN, con IVA).
     */
    public BigDecimal getMin() {
        return min;
    }

    public SetPurchaseApprovalStepsParamsStepGroupRow setMin(BigDecimal min) {
        this.min = min;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStepGroupRow setMin(double min) {
        return setMin(BigDecimal.valueOf(min));
    }

    /**
     * Con amount: hasta.
     */
    public BigDecimal getMax() {
        return max;
    }

    public SetPurchaseApprovalStepsParamsStepGroupRow setMax(BigDecimal max) {
        this.max = max;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStepGroupRow setMax(double max) {
        return setMax(BigDecimal.valueOf(max));
    }
}
