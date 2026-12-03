// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SetPurchaseApprovalStepsParams: los campos de «Cambiar los pasos de aprobación de compras».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseApprovalStepsParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Una persona aprueba un solo paso de una orden (por omisión true).
     */
    @JsonProperty("separate_duties")
    private Boolean separateDuties;

    /**
     * Todos los pasos, en orden: reemplazan los guardados ([] los quita).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("steps")
    private List<SetPurchaseApprovalStepsParamsStep> steps;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public SetPurchaseApprovalStepsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Una persona aprueba un solo paso de una orden (por omisión true).
     */
    public Boolean getSeparateDuties() {
        return separateDuties;
    }

    public SetPurchaseApprovalStepsParams setSeparateDuties(Boolean separateDuties) {
        this.separateDuties = separateDuties;
        return this;
    }

    /**
     * Todos los pasos, en orden: reemplazan los guardados ([] los quita).
     * <p>
     * Obligatorio.
     */
    public List<SetPurchaseApprovalStepsParamsStep> getSteps() {
        return steps;
    }

    public SetPurchaseApprovalStepsParams setSteps(List<SetPurchaseApprovalStepsParamsStep> steps) {
        this.steps = steps;
        return this;
    }
}
