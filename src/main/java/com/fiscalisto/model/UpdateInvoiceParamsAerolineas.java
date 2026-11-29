// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * UpdateInvoiceParamsAerolineas: Complemento Aerolíneas 1.0 (TUA y otros cargos de transporte aéreo).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsAerolineas {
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
    private List<UpdateInvoiceParamsAerolineasOtherCharge> otherCharges;

    /**
     * Tarifa de Uso de Aeropuerto (TUA).
     * <p>
     * Obligatorio.
     */
    public BigDecimal getTua() {
        return tua;
    }

    public UpdateInvoiceParamsAerolineas setTua(BigDecimal tua) {
        this.tua = tua;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsAerolineas setTua(double tua) {
        return setTua(BigDecimal.valueOf(tua));
    }

    /**
     * Otros cargos de la aerolínea (OtrosCargos / Cargo).
     */
    public List<UpdateInvoiceParamsAerolineasOtherCharge> getOtherCharges() {
        return otherCharges;
    }

    public UpdateInvoiceParamsAerolineas setOtherCharges(List<UpdateInvoiceParamsAerolineasOtherCharge> otherCharges) {
        this.otherCharges = otherCharges;
        return this;
    }
}
