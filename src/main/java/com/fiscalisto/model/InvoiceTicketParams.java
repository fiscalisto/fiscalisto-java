// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * InvoiceTicketParams: los campos de «Facturar un ticket a un cliente».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceTicketParams {
    /**
     * RFC del cliente (XEXX010101000 para uno del extranjero).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * Su nombre o razón social, como en su constancia de situación fiscal.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("legal_name")
    private String legalName;

    /**
     * Su régimen fiscal (c_RegimenFiscal, ej. 612).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_system")
    private String taxSystem;

    /**
     * Su código postal fiscal. Vacío para uno del extranjero (lleva el del emisor).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("zip")
    private String zip;

    /**
     * Uno o más correos, separados por coma (hasta 5), a los que se manda la factura. En pruebas solo a las personas de su cuenta.
     */
    @JsonProperty("email")
    private String email;

    /**
     * Con XEXX010101000: de dónde es y su tax ID.
     */
    @JsonProperty("foreign")
    private InvoiceTicketParamsForeign foreign;

    /**
     * Uso del CFDI (c_UsoCFDI, ej. G03).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("cfdi_use")
    private String cfdiUse;

    /**
     * RFC del cliente (XEXX010101000 para uno del extranjero).
     * <p>
     * Obligatorio.
     */
    public String getTaxId() {
        return taxId;
    }

    public InvoiceTicketParams setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * Su nombre o razón social, como en su constancia de situación fiscal.
     * <p>
     * Obligatorio.
     */
    public String getLegalName() {
        return legalName;
    }

    public InvoiceTicketParams setLegalName(String legalName) {
        this.legalName = legalName;
        return this;
    }

    /**
     * Su régimen fiscal (c_RegimenFiscal, ej. 612).
     * <p>
     * Obligatorio.
     */
    public String getTaxSystem() {
        return taxSystem;
    }

    public InvoiceTicketParams setTaxSystem(String taxSystem) {
        this.taxSystem = taxSystem;
        return this;
    }

    /**
     * Su código postal fiscal. Vacío para uno del extranjero (lleva el del emisor).
     * <p>
     * Obligatorio.
     */
    public String getZip() {
        return zip;
    }

    public InvoiceTicketParams setZip(String zip) {
        this.zip = zip;
        return this;
    }

    /**
     * Uno o más correos, separados por coma (hasta 5), a los que se manda la factura. En pruebas solo a las personas de su cuenta.
     */
    public String getEmail() {
        return email;
    }

    public InvoiceTicketParams setEmail(String email) {
        this.email = email;
        return this;
    }

    /**
     * Con XEXX010101000: de dónde es y su tax ID.
     */
    public InvoiceTicketParamsForeign getForeign() {
        return foreign;
    }

    public InvoiceTicketParams setForeign(InvoiceTicketParamsForeign foreign) {
        this.foreign = foreign;
        return this;
    }

    /**
     * Uso del CFDI (c_UsoCFDI, ej. G03).
     * <p>
     * Obligatorio.
     */
    public String getCfdiUse() {
        return cfdiUse;
    }

    public InvoiceTicketParams setCfdiUse(String cfdiUse) {
        this.cfdiUse = cfdiUse;
        return this;
    }
}
