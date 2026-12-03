// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateApprovalPolicyParams: los campos de «Cambiar las aprobaciones de facturas».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateApprovalPolicyParams {
    /**
     * El emisor (iss_…) de la empresa. Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * true: las facturas de quien no puede aprobar esperan a quien sí (Por aprobar) antes de timbrarse.
     */
    @JsonProperty("invoices")
    private Boolean invoices;

    /**
     * Solo las de más de este total (en pesos); null o 0: todas.
     */
    @JsonProperty("threshold")
    private BigDecimal threshold;

    /**
     * true: también las cancelaciones esperan aprobación.
     */
    @JsonProperty("cancellations")
    private Boolean cancellations;

    /**
     * El emisor (iss_…) de la empresa. Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateApprovalPolicyParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * true: las facturas de quien no puede aprobar esperan a quien sí (Por aprobar) antes de timbrarse.
     */
    public Boolean getInvoices() {
        return invoices;
    }

    public UpdateApprovalPolicyParams setInvoices(Boolean invoices) {
        this.invoices = invoices;
        return this;
    }

    /**
     * Solo las de más de este total (en pesos); null o 0: todas.
     */
    public BigDecimal getThreshold() {
        return threshold;
    }

    public UpdateApprovalPolicyParams setThreshold(BigDecimal threshold) {
        this.threshold = threshold;
        return this;
    }

    @JsonIgnore
    public UpdateApprovalPolicyParams setThreshold(double threshold) {
        return setThreshold(BigDecimal.valueOf(threshold));
    }

    /**
     * true: también las cancelaciones esperan aprobación.
     */
    public Boolean getCancellations() {
        return cancellations;
    }

    public UpdateApprovalPolicyParams setCancellations(Boolean cancellations) {
        this.cancellations = cancellations;
        return this;
    }
}
