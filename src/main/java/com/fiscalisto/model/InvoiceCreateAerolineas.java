// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * InvoiceCreateAerolineas: Complemento Aerolíneas 1.0 (TUA y otros cargos de transporte aéreo).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceCreateAerolineas {
    /**
     * Tarifa de Uso de Aeropuerto (TUA).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tua")
    private BigDecimal tua;

    /**
     * Otros cargos de la aerolínea (OtrosCargos / Cargo).
     */
    @JsonProperty("other_charges")
    private List<InvoiceCreateAerolineasOtherCharge> otherCharges;

    /**
     * Tarifa de Uso de Aeropuerto (TUA).
     * <p>
     * Obligatorio.
     */
    public BigDecimal getTua() {
        return tua;
    }

    public InvoiceCreateAerolineas setTua(BigDecimal tua) {
        this.tua = tua;
        return this;
    }

    @JsonIgnore
    public InvoiceCreateAerolineas setTua(double tua) {
        return setTua(BigDecimal.valueOf(tua));
    }

    /**
     * Otros cargos de la aerolínea (OtrosCargos / Cargo).
     */
    public List<InvoiceCreateAerolineasOtherCharge> getOtherCharges() {
        return otherCharges;
    }

    public InvoiceCreateAerolineas setOtherCharges(List<InvoiceCreateAerolineasOtherCharge> otherCharges) {
        this.otherCharges = otherCharges;
        return this;
    }
}
