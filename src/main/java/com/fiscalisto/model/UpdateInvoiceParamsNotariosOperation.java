// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateInvoiceParamsNotariosOperation: Datos de la operación notarial (DatosOperacion).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsNotariosOperation {
    /**
     * Número de instrumento notarial (NumInstrumentoNotarial).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("instrument_number")
    private Long instrumentNumber;

    /**
     * Fecha de emisión (Fecha), hora de la Ciudad de México.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("date")
    private String date;

    /**
     * Importe.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Suma de los importes antes de impuestos y descuentos (SubTotal).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    /**
     * IVA trasladado en la operación inmobiliaria (IVA), importe en pesos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("iva")
    private BigDecimal iva;

    /**
     * Número de instrumento notarial (NumInstrumentoNotarial).
     * <p>
     * Obligatorio.
     */
    public Long getInstrumentNumber() {
        return instrumentNumber;
    }

    public UpdateInvoiceParamsNotariosOperation setInstrumentNumber(Long instrumentNumber) {
        this.instrumentNumber = instrumentNumber;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsNotariosOperation setInstrumentNumber(long instrumentNumber) {
        return setInstrumentNumber(Long.valueOf(instrumentNumber));
    }

    /**
     * Fecha de emisión (Fecha), hora de la Ciudad de México.
     * <p>
     * Obligatorio.
     */
    public String getDate() {
        return date;
    }

    public UpdateInvoiceParamsNotariosOperation setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Importe.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public UpdateInvoiceParamsNotariosOperation setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsNotariosOperation setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Suma de los importes antes de impuestos y descuentos (SubTotal).
     * <p>
     * Obligatorio.
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public UpdateInvoiceParamsNotariosOperation setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsNotariosOperation setSubtotal(double subtotal) {
        return setSubtotal(BigDecimal.valueOf(subtotal));
    }

    /**
     * IVA trasladado en la operación inmobiliaria (IVA), importe en pesos.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getIva() {
        return iva;
    }

    public UpdateInvoiceParamsNotariosOperation setIva(BigDecimal iva) {
        this.iva = iva;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsNotariosOperation setIva(double iva) {
        return setIva(BigDecimal.valueOf(iva));
    }
}
