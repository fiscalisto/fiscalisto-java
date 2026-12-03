// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * IdseEmisionDifferenceInfonavit: IdseEmisionDifferenceInfonavit.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionDifferenceInfonavit {
    /**
     * Motivo de la diferencia del crédito Infonavit.
     * <p>
     * Valores: missing_discount, no_credit, credit_number_mismatch, discount_type_mismatch, discount_value_mismatch.
     */
    @JsonProperty("problem")
    private String problem;

    /**
     * Datos del crédito Infonavit facturados en la EBA.
     */
    @JsonProperty("imss")
    private IdseEmisionDifferenceInfonavitImss imss;

    /**
     * El recibo de nómina 1.2: empleado, periodo, percepciones, deducciones y otros pagos.
     */
    @JsonProperty("payroll")
    private IdseEmisionDifferenceInfonavitPayroll payroll;

    /**
     * Motivo de la diferencia del crédito Infonavit.
     * <p>
     * Valores: missing_discount, no_credit, credit_number_mismatch, discount_type_mismatch, discount_value_mismatch.
     */
    public String getProblem() {
        return problem;
    }

    public IdseEmisionDifferenceInfonavit setProblem(String problem) {
        this.problem = problem;
        return this;
    }

    /**
     * Datos del crédito Infonavit facturados en la EBA.
     */
    public IdseEmisionDifferenceInfonavitImss getImss() {
        return imss;
    }

    public IdseEmisionDifferenceInfonavit setImss(IdseEmisionDifferenceInfonavitImss imss) {
        this.imss = imss;
        return this;
    }

    /**
     * El recibo de nómina 1.2: empleado, periodo, percepciones, deducciones y otros pagos.
     */
    public IdseEmisionDifferenceInfonavitPayroll getPayroll() {
        return payroll;
    }

    public IdseEmisionDifferenceInfonavit setPayroll(IdseEmisionDifferenceInfonavitPayroll payroll) {
        this.payroll = payroll;
        return this;
    }
}
