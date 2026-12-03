// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateDirectPurchaseParams;
import com.fiscalisto.model.PurchaseOrder;

/**
 * Órdenes de compra: client.directPurchases().
 */
public final class DirectPurchasesService {
    private final ApiClient api;

    DirectPurchasesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Registrar una compra
     * <p>
     * Algo ya comprado y pagado (el mercado, una tienda, una nota a mano): una orden que nunca se envía (direct true), que llega completa ahora al precio pagado. Con no_invoice false espera su factura y se liga sola cuando llega; con true no es deducible y queda cerrada.
     * <p>
     * POST /v1/direct_purchases
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-direct-purchase
     */
    public PurchaseOrder create(CreateDirectPurchaseParams params, RequestOptions options) {
        return api.request("POST", "/v1/direct_purchases", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder create(CreateDirectPurchaseParams params) {
        return create(params, null);
    }
}
