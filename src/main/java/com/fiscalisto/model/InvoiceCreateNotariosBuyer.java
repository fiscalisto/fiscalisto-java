// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * InvoiceCreateNotariosBuyer: Datos del adquirente o copropietarios adquirentes (DatosAdquiriente).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceCreateNotariosBuyer {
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
    private List<InvoiceCreateNotariosBuyerParty> parties;

    /**
     * true si hay copropiedad o sociedad conyugal (CoproSocConyugalE).
     * <p>
     * Obligatorio.
     */
    public Boolean getCoOwnership() {
        return coOwnership;
    }

    public InvoiceCreateNotariosBuyer setCoOwnership(Boolean coOwnership) {
        this.coOwnership = coOwnership;
        return this;
    }

    /**
     * Personas que intervienen como enajenantes o adquirentes.
     * <p>
     * Obligatorio.
     */
    public List<InvoiceCreateNotariosBuyerParty> getParties() {
        return parties;
    }

    public InvoiceCreateNotariosBuyer setParties(List<InvoiceCreateNotariosBuyerParty> parties) {
        this.parties = parties;
        return this;
    }
}
