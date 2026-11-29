// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * InvoiceCreateNotarios: Complemento Notarios Públicos 1.0 (enajenación o adquisición de bienes inmuebles).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceCreateNotarios {
    /**
     * Inmuebles objeto de la operación (DescInmuebles).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("properties")
    private List<InvoiceCreateNotariosProperty> properties;

    /**
     * Datos de la operación notarial (DatosOperacion).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("operation")
    private InvoiceCreateNotariosOperation operation;

    /**
     * Datos del notario público (DatosNotario).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("notary")
    private InvoiceCreateNotariosNotary notary;

    /**
     * Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("seller")
    private InvoiceCreateNotariosSeller seller;

    /**
     * Datos del adquirente o copropietarios adquirentes (DatosAdquiriente).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("buyer")
    private InvoiceCreateNotariosBuyer buyer;

    /**
     * Inmuebles objeto de la operación (DescInmuebles).
     * <p>
     * Obligatorio.
     */
    public List<InvoiceCreateNotariosProperty> getProperties() {
        return properties;
    }

    public InvoiceCreateNotarios setProperties(List<InvoiceCreateNotariosProperty> properties) {
        this.properties = properties;
        return this;
    }

    /**
     * Datos de la operación notarial (DatosOperacion).
     * <p>
     * Obligatorio.
     */
    public InvoiceCreateNotariosOperation getOperation() {
        return operation;
    }

    public InvoiceCreateNotarios setOperation(InvoiceCreateNotariosOperation operation) {
        this.operation = operation;
        return this;
    }

    /**
     * Datos del notario público (DatosNotario).
     * <p>
     * Obligatorio.
     */
    public InvoiceCreateNotariosNotary getNotary() {
        return notary;
    }

    public InvoiceCreateNotarios setNotary(InvoiceCreateNotariosNotary notary) {
        this.notary = notary;
        return this;
    }

    /**
     * Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
     * <p>
     * Obligatorio.
     */
    public InvoiceCreateNotariosSeller getSeller() {
        return seller;
    }

    public InvoiceCreateNotarios setSeller(InvoiceCreateNotariosSeller seller) {
        this.seller = seller;
        return this;
    }

    /**
     * Datos del adquirente o copropietarios adquirentes (DatosAdquiriente).
     * <p>
     * Obligatorio.
     */
    public InvoiceCreateNotariosBuyer getBuyer() {
        return buyer;
    }

    public InvoiceCreateNotarios setBuyer(InvoiceCreateNotariosBuyer buyer) {
        this.buyer = buyer;
        return this;
    }
}
