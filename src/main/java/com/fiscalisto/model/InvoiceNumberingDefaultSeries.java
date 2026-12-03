// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * InvoiceNumberingDefaultSeries: La serie que usa cada tipo de CFDI cuando no se manda una; null: sin serie.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceNumberingDefaultSeries {
    /**
     * La serie predeterminada de las facturas de ingreso.
     */
    @JsonProperty("income")
    private String income;

    /**
     * La de las notas de crédito.
     */
    @JsonProperty("credit_note")
    private String creditNote;

    /**
     * La de los complementos de pago.
     */
    @JsonProperty("payment")
    private String payment;

    /**
     * La de los recibos de nómina.
     */
    @JsonProperty("payroll")
    private String payroll;

    /**
     * La serie predeterminada de las facturas de ingreso.
     */
    public String getIncome() {
        return income;
    }

    public InvoiceNumberingDefaultSeries setIncome(String income) {
        this.income = income;
        return this;
    }

    /**
     * La de las notas de crédito.
     */
    public String getCreditNote() {
        return creditNote;
    }

    public InvoiceNumberingDefaultSeries setCreditNote(String creditNote) {
        this.creditNote = creditNote;
        return this;
    }

    /**
     * La de los complementos de pago.
     */
    public String getPayment() {
        return payment;
    }

    public InvoiceNumberingDefaultSeries setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    /**
     * La de los recibos de nómina.
     */
    public String getPayroll() {
        return payroll;
    }

    public InvoiceNumberingDefaultSeries setPayroll(String payroll) {
        this.payroll = payroll;
        return this;
    }
}
