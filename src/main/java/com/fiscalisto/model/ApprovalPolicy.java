// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * ApprovalPolicy: Las aprobaciones de facturas de la empresa (Aprobaciones › Facturas).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovalPolicy {
    /**
     * Siempre approval_policy.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) de la empresa.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true si las facturas de quien no puede aprobar esperan aprobación.
     */
    @JsonProperty("invoices")
    private Boolean invoices;

    /**
     * Solo las de más de este total, en pesos; null: todas.
     */
    @JsonProperty("threshold")
    private BigDecimal threshold;

    /**
     * true si las cancelaciones también esperan aprobación.
     */
    @JsonProperty("cancellations")
    private Boolean cancellations;

    /**
     * Siempre approval_policy.
     */
    public String getObject() {
        return object;
    }

    public ApprovalPolicy setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public ApprovalPolicy setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) de la empresa.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public ApprovalPolicy setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ApprovalPolicy setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public ApprovalPolicy setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true si las facturas de quien no puede aprobar esperan aprobación.
     */
    public Boolean getInvoices() {
        return invoices;
    }

    public ApprovalPolicy setInvoices(Boolean invoices) {
        this.invoices = invoices;
        return this;
    }

    /**
     * Solo las de más de este total, en pesos; null: todas.
     */
    public BigDecimal getThreshold() {
        return threshold;
    }

    public ApprovalPolicy setThreshold(BigDecimal threshold) {
        this.threshold = threshold;
        return this;
    }

    @JsonIgnore
    public ApprovalPolicy setThreshold(double threshold) {
        return setThreshold(BigDecimal.valueOf(threshold));
    }

    /**
     * true si las cancelaciones también esperan aprobación.
     */
    public Boolean getCancellations() {
        return cancellations;
    }

    public ApprovalPolicy setCancellations(Boolean cancellations) {
        this.cancellations = cancellations;
        return this;
    }
}
