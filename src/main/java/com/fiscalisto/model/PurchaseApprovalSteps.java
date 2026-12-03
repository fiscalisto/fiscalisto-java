// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * PurchaseApprovalSteps: Los «Pasos de aprobación» de las órdenes de compra de la empresa (Configurar compras): en qué orden y quién aprueba, y cuándo aplica cada paso.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseApprovalSteps {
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
     * Una persona aprueba un solo paso de una orden.
     */
    @JsonProperty("separate_duties")
    private Boolean separateDuties;

    /**
     * Los pasos, en orden.
     */
    @JsonProperty("steps")
    private List<PurchaseApprovalStepsStep> steps;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseApprovalSteps setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PurchaseApprovalSteps setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Una persona aprueba un solo paso de una orden.
     */
    public Boolean getSeparateDuties() {
        return separateDuties;
    }

    public PurchaseApprovalSteps setSeparateDuties(Boolean separateDuties) {
        this.separateDuties = separateDuties;
        return this;
    }

    /**
     * Los pasos, en orden.
     */
    public List<PurchaseApprovalStepsStep> getSteps() {
        return steps;
    }

    public PurchaseApprovalSteps setSteps(List<PurchaseApprovalStepsStep> steps) {
        this.steps = steps;
        return this;
    }
}
