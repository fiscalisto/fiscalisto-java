// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * RejectPortalSupplierBankAccountParams: los campos de «Rechazar la cuenta bancaria nueva de un proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectPortalSupplierBankAccountParams {
    /**
     * La CLABE que espera aprobación (bank_account.clabe), como la revisó: si el proveedor la cambió después, no se rechaza la nueva.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("clabe")
    private String clabe;

    /**
     * La CLABE que espera aprobación (bank_account.clabe), como la revisó: si el proveedor la cambió después, no se rechaza la nueva.
     * <p>
     * Obligatorio.
     */
    public String getClabe() {
        return clabe;
    }

    public RejectPortalSupplierBankAccountParams setClabe(String clabe) {
        this.clabe = clabe;
        return this;
    }
}
