// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SavePaymentPlanTemplateParams: los campos de «Guardar un plan de pagos de la empresa».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SavePaymentPlanTemplateParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nombre. Uno con el mismo nombre se reemplaza.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Sus pagos, como los de un plan de pagos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("steps")
    private List<SavePaymentPlanTemplateParamsStep> steps;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public SavePaymentPlanTemplateParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nombre. Uno con el mismo nombre se reemplaza.
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public SavePaymentPlanTemplateParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Sus pagos, como los de un plan de pagos.
     * <p>
     * Obligatorio.
     */
    public List<SavePaymentPlanTemplateParamsStep> getSteps() {
        return steps;
    }

    public SavePaymentPlanTemplateParams setSteps(List<SavePaymentPlanTemplateParamsStep> steps) {
        this.steps = steps;
        return this;
    }
}
