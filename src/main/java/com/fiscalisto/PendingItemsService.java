// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.DismissPendingItemParams;
import com.fiscalisto.model.ListPendingItemsParams;
import com.fiscalisto.model.PendingItem;
import com.fiscalisto.model.PendingItemList;

/**
 * Facturas: client.pendingItems().
 */
public final class PendingItemsService {
    private final ApiClient api;

    PendingItemsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar pendientes
     * <p>
     * Como Pendientes en la app: lo que ya pasó y necesita una factura o una decisión, con por qué y cuánto: borradores listos (se timbran con POST /v1/invoices/{id}/stamp), recurrentes que fallaron, cotizaciones aceptadas, facturas globales de tickets, ajustes por INPC, pagos y correcciones que pidieron sus clientes, y clientes que toca facturar. Del RFC del emisor.
     * <p>
     * GET /v1/pending_items
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/list-pending-items
     */
    public PendingItemList list(ListPendingItemsParams params, RequestOptions options) {
        return api.request("GET", "/v1/pending_items", null, params, false, PendingItemList.class, options);
    }

    public PendingItemList list(ListPendingItemsParams params) {
        return list(params, null);
    }

    public PendingItemList list() {
        return list(null, null);
    }

    /**
     * Esconder un pendiente
     * <p>
     * Como «Este mes no» o «Todavía no»: lo esconde hasta el mes que entra o por 7 días, sin cambiar nada más. En una empresa, lo hace la persona que creó la llave si puede hacer borradores (facturar:borradores).
     * <p>
     * POST /v1/pending_items/{id}/dismiss
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/dismiss-pending-item
     */
    public PendingItem dismiss(String id, DismissPendingItemParams params, RequestOptions options) {
        return api.request("POST", "/v1/pending_items/" + ApiClient.encode(id) + "/dismiss", params, null, true, PendingItem.class, options);
    }

    public PendingItem dismiss(String id, DismissPendingItemParams params) {
        return dismiss(id, params, null);
    }
}
