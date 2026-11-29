// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateInvoiceParamsNotariosProperty: UpdateInvoiceParamsNotariosProperty.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsNotariosProperty {
    /**
     * Tipo de inmueble (TipoInmueble): 01 terreno, 02 terreno comercial, 03 construcción habitacional, 04 comercial, 05 otro.
     * <p>
     * Valores: 01, 02, 03, 04, 05.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("type")
    private String type;

    /**
     * Calle (Calle).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("street")
    private String street;

    /**
     * Número exterior (NumeroExterior).
     */
    @JsonProperty("exterior")
    private String exterior;

    /**
     * Número interior (NumeroInterior).
     */
    @JsonProperty("interior")
    private String interior;

    /**
     * Colonia (Colonia), en el extranjero como texto.
     */
    @JsonProperty("colony")
    private String colony;

    /**
     * Localidad (Localidad), en el extranjero como texto.
     */
    @JsonProperty("locality")
    private String locality;

    /**
     * Referencia de ubicación del inmueble (Referencia).
     */
    @JsonProperty("reference")
    private String reference;

    /**
     * Municipio (Municipio), en el extranjero como texto.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("municipality")
    private String municipality;

    /**
     * Entidad federativa donde trabaja (ClaveEntFed): JAL, CMX, NLE…
     * <p>
     * Obligatorio.
     */
    @JsonProperty("state")
    private String state;

    /**
     * Clave de país del inmueble (Pais), 3 letras de c_Pais (por omisión MEX).
     */
    @JsonProperty("country")
    private String country;

    /**
     * Código postal del domicilio fiscal, 5 dígitos, como en la constancia de situación fiscal. El de un emisor es el lugar de expedición (LugarExpedicion) de sus comprobantes.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("zip")
    private String zip;

    /**
     * Tipo de inmueble (TipoInmueble): 01 terreno, 02 terreno comercial, 03 construcción habitacional, 04 comercial, 05 otro.
     * <p>
     * Valores: 01, 02, 03, 04, 05.
     * <p>
     * Obligatorio.
     */
    public String getType() {
        return type;
    }

    public UpdateInvoiceParamsNotariosProperty setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Calle (Calle).
     * <p>
     * Obligatorio.
     */
    public String getStreet() {
        return street;
    }

    public UpdateInvoiceParamsNotariosProperty setStreet(String street) {
        this.street = street;
        return this;
    }

    /**
     * Número exterior (NumeroExterior).
     */
    public String getExterior() {
        return exterior;
    }

    public UpdateInvoiceParamsNotariosProperty setExterior(String exterior) {
        this.exterior = exterior;
        return this;
    }

    /**
     * Número interior (NumeroInterior).
     */
    public String getInterior() {
        return interior;
    }

    public UpdateInvoiceParamsNotariosProperty setInterior(String interior) {
        this.interior = interior;
        return this;
    }

    /**
     * Colonia (Colonia), en el extranjero como texto.
     */
    public String getColony() {
        return colony;
    }

    public UpdateInvoiceParamsNotariosProperty setColony(String colony) {
        this.colony = colony;
        return this;
    }

    /**
     * Localidad (Localidad), en el extranjero como texto.
     */
    public String getLocality() {
        return locality;
    }

    public UpdateInvoiceParamsNotariosProperty setLocality(String locality) {
        this.locality = locality;
        return this;
    }

    /**
     * Referencia de ubicación del inmueble (Referencia).
     */
    public String getReference() {
        return reference;
    }

    public UpdateInvoiceParamsNotariosProperty setReference(String reference) {
        this.reference = reference;
        return this;
    }

    /**
     * Municipio (Municipio), en el extranjero como texto.
     * <p>
     * Obligatorio.
     */
    public String getMunicipality() {
        return municipality;
    }

    public UpdateInvoiceParamsNotariosProperty setMunicipality(String municipality) {
        this.municipality = municipality;
        return this;
    }

    /**
     * Entidad federativa donde trabaja (ClaveEntFed): JAL, CMX, NLE…
     * <p>
     * Obligatorio.
     */
    public String getState() {
        return state;
    }

    public UpdateInvoiceParamsNotariosProperty setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * Clave de país del inmueble (Pais), 3 letras de c_Pais (por omisión MEX).
     */
    public String getCountry() {
        return country;
    }

    public UpdateInvoiceParamsNotariosProperty setCountry(String country) {
        this.country = country;
        return this;
    }

    /**
     * Código postal del domicilio fiscal, 5 dígitos, como en la constancia de situación fiscal. El de un emisor es el lugar de expedición (LugarExpedicion) de sus comprobantes.
     * <p>
     * Obligatorio.
     */
    public String getZip() {
        return zip;
    }

    public UpdateInvoiceParamsNotariosProperty setZip(String zip) {
        this.zip = zip;
        return this;
    }
}
