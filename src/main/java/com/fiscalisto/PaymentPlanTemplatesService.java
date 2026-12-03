// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.DeletePaymentPlanTemplateParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.ListPaymentPlanTemplatesParams;
import com.fiscalisto.model.PaymentPlanTemplate;
import com.fiscalisto.model.PaymentPlanTemplateList;
import com.fiscalisto.model.SavePaymentPlanTemplateParams;

/**
 * Órdenes de compra: client.paymentPlanTemplates().
 */
public final class PaymentPlanTemplatesService {
    private final ApiClient api;

    PaymentPlanTemplatesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar los planes de pago
     * <p>
     * Los planes listos de Fiscalisto (built_in) y los de la empresa (Configurar compras › Planes de pago), para template en POST /v1/purchase_orders/{id}/payment_plan.
     * <p>
     * GET /v1/payment_plan_templates
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-payment-plan-templates
     */
    public PaymentPlanTemplateList list(ListPaymentPlanTemplatesParams params, RequestOptions options) {
        return api.request("GET", "/v1/payment_plan_templates", null, params, false, PaymentPlanTemplateList.class, options);
    }

    public PaymentPlanTemplateList list(ListPaymentPlanTemplatesParams params) {
        return list(params, null);
    }

    public PaymentPlanTemplateList list() {
        return list(null, null);
    }

    /**
     * Guardar un plan de pagos de la empresa
     * <p>
     * Agrega un plan a los de la empresa, o reemplaza el que tiene ese nombre. Son de toda la empresa: necesita una llave de todos sus RFC y, en una empresa, que quien creó la llave pueda configurar compras (inventario:configurar).
     * <p>
     * POST /v1/payment_plan_templates
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/save-payment-plan-template
     */
    public PaymentPlanTemplate create(SavePaymentPlanTemplateParams params, RequestOptions options) {
        return api.request("POST", "/v1/payment_plan_templates", params, null, true, PaymentPlanTemplate.class, options);
    }

    public PaymentPlanTemplate create(SavePaymentPlanTemplateParams params) {
        return create(params, null);
    }

    /**
     * Borrar un plan de pagos de la empresa
     * <p>
     * Las órdenes que ya lo usan conservan sus pagos. Los planes listos no se borran.
     * <p>
     * DELETE /v1/payment_plan_templates/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/delete-payment-plan-template
     */
    public Deleted delete(String id, DeletePaymentPlanTemplateParams params, RequestOptions options) {
        return api.request("DELETE", "/v1/payment_plan_templates/" + ApiClient.encode(id), null, params, false, Deleted.class, options);
    }

    public Deleted delete(String id, DeletePaymentPlanTemplateParams params) {
        return delete(id, params, null);
    }

    public Deleted delete(String id) {
        return delete(id, null, null);
    }
}
