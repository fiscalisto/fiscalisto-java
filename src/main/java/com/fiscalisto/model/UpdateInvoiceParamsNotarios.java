// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateInvoiceParamsNotarios: Complemento Notarios Públicos 1.0 (enajenación o adquisición de bienes inmuebles).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsNotarios {
    /**
     * Inmuebles objeto de la operación (DescInmuebles).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("properties")
    private List<UpdateInvoiceParamsNotariosProperty> properties;

    /**
     * Datos de la operación notarial (DatosOperacion).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("operation")
    private UpdateInvoiceParamsNotariosOperation operation;

    /**
     * Datos del notario público (DatosNotario).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("notary")
    private UpdateInvoiceParamsNotariosNotary notary;

    /**
     * Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("seller")
    private UpdateInvoiceParamsNotariosSeller seller;

    /**
     * Datos del adquirente o copropietarios adquirentes (DatosAdquiriente).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("buyer")
    private UpdateInvoiceParamsNotariosBuyer buyer;

    /**
     * Inmuebles objeto de la operación (DescInmuebles).
     * <p>
     * Obligatorio.
     */
    public List<UpdateInvoiceParamsNotariosProperty> getProperties() {
        return properties;
    }

    public UpdateInvoiceParamsNotarios setProperties(List<UpdateInvoiceParamsNotariosProperty> properties) {
        this.properties = properties;
        return this;
    }

    /**
     * Datos de la operación notarial (DatosOperacion).
     * <p>
     * Obligatorio.
     */
    public UpdateInvoiceParamsNotariosOperation getOperation() {
        return operation;
    }

    public UpdateInvoiceParamsNotarios setOperation(UpdateInvoiceParamsNotariosOperation operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Datos del notario público (DatosNotario).
     * <p>
     * Obligatorio.
     */
    public UpdateInvoiceParamsNotariosNotary getNotary() {
        return notary;
    }

    public UpdateInvoiceParamsNotarios setNotary(UpdateInvoiceParamsNotariosNotary notary) {
        this.notary = notary;
        return this;
    }

    /**
     * Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
     * <p>
     * Obligatorio.
     */
    public UpdateInvoiceParamsNotariosSeller getSeller() {
        return seller;
    }

    public UpdateInvoiceParamsNotarios setSeller(UpdateInvoiceParamsNotariosSeller seller) {
        this.seller = seller;
        return this;
    }

    /**
     * Datos del adquirente o copropietarios adquirentes (DatosAdquiriente).
     * <p>
     * Obligatorio.
     */
    public UpdateInvoiceParamsNotariosBuyer getBuyer() {
        return buyer;
    }

    public UpdateInvoiceParamsNotarios setBuyer(UpdateInvoiceParamsNotariosBuyer buyer) {
        this.buyer = buyer;
        return this;
    }
}
