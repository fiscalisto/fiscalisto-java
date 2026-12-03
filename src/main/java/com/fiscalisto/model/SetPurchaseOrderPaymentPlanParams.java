// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SetPurchaseOrderPaymentPlanParams: los campos de «Poner el plan de pagos de una orden».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseOrderPaymentPlanParams {
    /**
     * Los pagos, en orden: deben sumar el total (o terminar con share rest). Reemplazan el plan que tenía.
     */
    @JsonProperty("steps")
    private List<SetPurchaseOrderPaymentPlanParamsStep> steps;

    /**
     * En vez de steps, un plan listo (anticipo-50, anticipo-30, mitades, antes, tres-meses, obra) o uno de la empresa por su id (GET /v1/payment_plan_templates).
     */
    @JsonProperty("template")
    private String template;

    /**
     * true: también es el plan del proveedor: sus órdenes nuevas empiezan con él (como «Usar en sus próximas órdenes»).
     */
    @JsonProperty("for_supplier")
    private Boolean forSupplier;

    /**
     * Los pagos, en orden: deben sumar el total (o terminar con share rest). Reemplazan el plan que tenía.
     */
    public List<SetPurchaseOrderPaymentPlanParamsStep> getSteps() {
        return steps;
    }

    public SetPurchaseOrderPaymentPlanParams setSteps(List<SetPurchaseOrderPaymentPlanParamsStep> steps) {
        this.steps = steps;
        return this;
    }

    /**
     * En vez de steps, un plan listo (anticipo-50, anticipo-30, mitades, antes, tres-meses, obra) o uno de la empresa por su id (GET /v1/payment_plan_templates).
     */
    public String getTemplate() {
        return template;
    }

    public SetPurchaseOrderPaymentPlanParams setTemplate(String template) {
        this.template = template;
        return this;
    }

    /**
     * true: también es el plan del proveedor: sus órdenes nuevas empiezan con él (como «Usar en sus próximas órdenes»).
     */
    public Boolean getForSupplier() {
        return forSupplier;
    }

    public SetPurchaseOrderPaymentPlanParams setForSupplier(Boolean forSupplier) {
        this.forSupplier = forSupplier;
        return this;
    }
}
