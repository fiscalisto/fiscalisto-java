// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * InvoiceShareLink: Un enlace temporal para descargar el PDF y el XML de una factura timbrada, como «Compartir» en la app.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceShareLink {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * La factura (inv_…).
     */
    @JsonProperty("invoice")
    private StringOr<Invoice> invoice;

    /**
     * La página con su PDF y su XML, que abre cualquiera con el enlace.
     */
    @JsonProperty("url")
    private String url;

    /**
     * Descarga directa del PDF.
     */
    @JsonProperty("pdf_url")
    private String pdfUrl;

    /**
     * Descarga directa del XML.
     */
    @JsonProperty("xml_url")
    private String xmlUrl;

    /**
     * Cuándo deja de servir.
     */
    @JsonProperty("expires_at")
    private String expiresAt;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public InvoiceShareLink setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public InvoiceShareLink setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * La factura (inv_…).
     */
    public StringOr<Invoice> getInvoice() {
        return invoice;
    }

    public InvoiceShareLink setInvoice(StringOr<Invoice> invoice) {
        this.invoice = invoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InvoiceShareLink setInvoice(String id) {
        return setInvoice(StringOr.<Invoice>id(id));
    }

    @JsonIgnore
    public InvoiceShareLink setInvoice(Invoice invoice) {
        return setInvoice(StringOr.of(invoice));
    }

    /**
     * La página con su PDF y su XML, que abre cualquiera con el enlace.
     */
    public String getUrl() {
        return url;
    }

    public InvoiceShareLink setUrl(String url) {
        this.url = url;
        return this;
    }

    /**
     * Descarga directa del PDF.
     */
    public String getPdfUrl() {
        return pdfUrl;
    }

    public InvoiceShareLink setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
        return this;
    }

    /**
     * Descarga directa del XML.
     */
    public String getXmlUrl() {
        return xmlUrl;
    }

    public InvoiceShareLink setXmlUrl(String xmlUrl) {
        this.xmlUrl = xmlUrl;
        return this;
    }

    /**
     * Cuándo deja de servir.
     */
    public String getExpiresAt() {
        return expiresAt;
    }

    public InvoiceShareLink setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
}
