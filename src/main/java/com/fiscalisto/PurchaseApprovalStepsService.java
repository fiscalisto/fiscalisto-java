// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.GetPurchaseApprovalStepsParams;
import com.fiscalisto.model.PurchaseApprovalSteps;
import com.fiscalisto.model.SetPurchaseApprovalStepsParams;

/**
 * Órdenes de compra: client.purchaseApprovalSteps().
 */
public final class PurchaseApprovalStepsService {
    private final ApiClient api;

    PurchaseApprovalStepsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver los pasos de aprobación de compras
     * <p>
     * Los «Pasos de aprobación» de las órdenes de compra de la empresa (Configurar compras): en qué orden y quién aprueba una orden antes de enviarla. Solo de una empresa (un emisor propio): un emisor de la API no tiene equipo (400 issuer_has_no_team).
     * <p>
     * GET /v1/purchase_approval_steps
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-purchase-approval-steps
     */
    public PurchaseApprovalSteps get(GetPurchaseApprovalStepsParams params, RequestOptions options) {
        return api.request("GET", "/v1/purchase_approval_steps", null, params, false, PurchaseApprovalSteps.class, options);
    }

    public PurchaseApprovalSteps get(GetPurchaseApprovalStepsParams params) {
        return get(params, null);
    }

    public PurchaseApprovalSteps get() {
        return get(null, null);
    }

    /**
     * Cambiar los pasos de aprobación de compras
     * <p>
     * Reemplaza todos los pasos, como «Guardar» en Configurar compras: las órdenes que ya esperan conservan los suyos. Son de toda la empresa: necesita una llave de todos sus RFC y que quien creó la llave pueda configurar compras (inventario:configurar).
     * <p>
     * POST /v1/purchase_approval_steps
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/set-purchase-approval-steps
     */
    public PurchaseApprovalSteps update(SetPurchaseApprovalStepsParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_approval_steps", params, null, true, PurchaseApprovalSteps.class, options);
    }

    public PurchaseApprovalSteps update(SetPurchaseApprovalStepsParams params) {
        return update(params, null);
    }
}
