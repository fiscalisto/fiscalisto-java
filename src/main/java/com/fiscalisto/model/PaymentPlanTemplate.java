// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * PaymentPlanTemplate: Un plan de pagos listo o de la empresa (Configurar compras › Planes de pago), para usar en sus órdenes.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentPlanTemplate {
    /**
     * Su id (para template).
     */
    @JsonProperty("id")
    private String id;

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
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * true si viene listo en Fiscalisto (no se borra).
     */
    @JsonProperty("built_in")
    private Boolean builtIn;

    /**
     * Sus pagos.
     */
    @JsonProperty("steps")
    private List<PaymentPlanTemplateStep> steps;

    /**
     * Su id (para template).
     */
    public String getId() {
        return id;
    }

    public PaymentPlanTemplate setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PaymentPlanTemplate setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PaymentPlanTemplate setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public PaymentPlanTemplate setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * true si viene listo en Fiscalisto (no se borra).
     */
    public Boolean getBuiltIn() {
        return builtIn;
    }

    public PaymentPlanTemplate setBuiltIn(Boolean builtIn) {
        this.builtIn = builtIn;
        return this;
    }

    /**
     * Sus pagos.
     */
    public List<PaymentPlanTemplateStep> getSteps() {
        return steps;
    }

    public PaymentPlanTemplate setSteps(List<PaymentPlanTemplateStep> steps) {
        this.steps = steps;
        return this;
    }
}
