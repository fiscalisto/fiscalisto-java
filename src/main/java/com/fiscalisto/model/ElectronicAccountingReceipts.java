// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * ElectronicAccountingReceipts: La contabilidad electrónica que el SAT tiene recibida del RFC del emisor en un año, leída con su e.firma.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ElectronicAccountingReceipts {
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
     * El ejercicio.
     */
    @JsonProperty("year")
    private Long year;

    /**
     * Los envíos de ese año, por mes.
     */
    @JsonProperty("receipts")
    private List<ElectronicAccountingReceiptsReceipt> receipts;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public ElectronicAccountingReceipts setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public ElectronicAccountingReceipts setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public ElectronicAccountingReceipts setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ElectronicAccountingReceipts setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public ElectronicAccountingReceipts setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El ejercicio.
     */
    public Long getYear() {
        return year;
    }

    public ElectronicAccountingReceipts setYear(Long year) {
        this.year = year;
        return this;
    }

    @JsonIgnore
    public ElectronicAccountingReceipts setYear(long year) {
        return setYear(Long.valueOf(year));
    }

    /**
     * Los envíos de ese año, por mes.
     */
    public List<ElectronicAccountingReceiptsReceipt> getReceipts() {
        return receipts;
    }

    public ElectronicAccountingReceipts setReceipts(List<ElectronicAccountingReceiptsReceipt> receipts) {
        this.receipts = receipts;
        return this;
    }
}
