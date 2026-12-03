// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ListStampQueueParams;
import com.fiscalisto.model.QueuedInvoiceList;

/**
 * Facturas: client.stampQueue().
 */
public final class StampQueueService {
    private final ApiClient api;

    StampQueueService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar facturas en cola
     * <p>
     * Las facturas «En cola», las más recientes primero (hasta 100): se mandaron a timbrar mientras el PAC no respondía y Fiscalisto las reintenta solas; cada una sale también en GET /v1/invoices con status processing. Al timbrarse llega invoice.stamped.
     * <p>
     * GET /v1/stamp_queue
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/list-stamp-queue
     */
    public QueuedInvoiceList list(ListStampQueueParams params, RequestOptions options) {
        return api.request("GET", "/v1/stamp_queue", null, params, false, QueuedInvoiceList.class, options);
    }

    public QueuedInvoiceList list(ListStampQueueParams params) {
        return list(params, null);
    }

    public QueuedInvoiceList list() {
        return list(null, null);
    }
}
