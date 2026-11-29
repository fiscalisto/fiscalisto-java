// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateInvoiceParamsNotariosBuyer: Datos del adquirente o copropietarios adquirentes (DatosAdquiriente).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsNotariosBuyer {
    /**
     * true si hay copropiedad o sociedad conyugal (CoproSocConyugalE).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("co_ownership")
    private Boolean coOwnership;

    /**
     * Personas que intervienen como enajenantes o adquirentes.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("parties")
    private List<UpdateInvoiceParamsNotariosBuyerParty> parties;

    /**
     * true si hay copropiedad o sociedad conyugal (CoproSocConyugalE).
     * <p>
     * Obligatorio.
     */
    public Boolean getCoOwnership() {
        return coOwnership;
    }

    public UpdateInvoiceParamsNotariosBuyer setCoOwnership(Boolean coOwnership) {
        this.coOwnership = coOwnership;
        return this;
    }

    /**
     * Personas que intervienen como enajenantes o adquirentes.
     * <p>
     * Obligatorio.
     */
    public List<UpdateInvoiceParamsNotariosBuyerParty> getParties() {
        return parties;
    }

    public UpdateInvoiceParamsNotariosBuyer setParties(List<UpdateInvoiceParamsNotariosBuyerParty> parties) {
        this.parties = parties;
        return this;
    }
}
