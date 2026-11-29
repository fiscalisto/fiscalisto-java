// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateInvoiceParamsDivisas: Complemento Compra-Venta de Divisas 1.0 (centros cambiarios y casas de cambio).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsDivisas {
    /**
     * Tipo de operación cambiaria (tipoOperacion): compra o venta.
     * <p>
     * Valores: compra, venta.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("operation_type")
    private String operationType;

    /**
     * Tipo de operación cambiaria (tipoOperacion): compra o venta.
     * <p>
     * Valores: compra, venta.
     * <p>
     * Obligatorio.
     */
    public String getOperationType() {
        return operationType;
    }

    public UpdateInvoiceParamsDivisas setOperationType(String operationType) {
        this.operationType = operationType;
        return this;
    }
}
