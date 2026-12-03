// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DecideSupplierInvoiceEarlyPaymentParams: los campos de «Responder un pronto pago».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DecideSupplierInvoiceEarlyPaymentParams {
    /**
     * true: la acepta (queda programada ese día, con el descuento); false: la declina.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("accept")
    private Boolean accept;

    /**
     * Por qué la declina, si quiere (el proveedor lo ve).
     */
    @JsonProperty("note")
    private String note;

    /**
     * true: la acepta (queda programada ese día, con el descuento); false: la declina.
     * <p>
     * Obligatorio.
     */
    public Boolean getAccept() {
        return accept;
    }

    public DecideSupplierInvoiceEarlyPaymentParams setAccept(Boolean accept) {
        this.accept = accept;
        return this;
    }

    /**
     * Por qué la declina, si quiere (el proveedor lo ve).
     */
    public String getNote() {
        return note;
    }

    public DecideSupplierInvoiceEarlyPaymentParams setNote(String note) {
        this.note = note;
        return this;
    }
}
