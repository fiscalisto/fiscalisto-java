// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * InvoiceNumbering: Las series y folios de un emisor, como Ajustes › Series y folios: la serie predeterminada de cada tipo de CFDI y el siguiente folio de cada serie.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InvoiceNumbering {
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
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * La serie que usa cada tipo de CFDI cuando no se manda una; null: sin serie.
     */
    @JsonProperty("default_series")
    private InvoiceNumberingDefaultSeries defaultSeries;

    /**
     * Cada serie en uso, con su siguiente folio.
     */
    @JsonProperty("series")
    private List<InvoiceNumberingSery> series;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public InvoiceNumbering setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public InvoiceNumbering setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public InvoiceNumbering setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InvoiceNumbering setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public InvoiceNumbering setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * La serie que usa cada tipo de CFDI cuando no se manda una; null: sin serie.
     */
    public InvoiceNumberingDefaultSeries getDefaultSeries() {
        return defaultSeries;
    }

    public InvoiceNumbering setDefaultSeries(InvoiceNumberingDefaultSeries defaultSeries) {
        this.defaultSeries = defaultSeries;
        return this;
    }

    /**
     * Cada serie en uso, con su siguiente folio.
     */
    public List<InvoiceNumberingSery> getSeries() {
        return series;
    }

    public InvoiceNumbering setSeries(List<InvoiceNumberingSery> series) {
        this.series = series;
        return this;
    }
}
