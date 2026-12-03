// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.AcceptInpcAdjustmentParams;
import com.fiscalisto.model.InpcAdjustment;
import com.fiscalisto.model.InpcAdjustmentList;
import com.fiscalisto.model.ListInpcAdjustmentsParams;

/**
 * Facturas recurrentes: client.inpcAdjustments().
 */
public final class InpcAdjustmentsService {
    private final ApiClient api;

    InpcAdjustmentsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar ajustes por INPC por decidir
     * <p>
     * Los ajustes anuales por INPC que esperan su decisión (también en Pendientes): de cuánto a cuánto sube cada recurrente y cómo se calculó; waiting_for_index si falta el INPC (acéptelo con factor).
     * <p>
     * GET /v1/inpc_adjustments
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas-recurrentes/list-inpc-adjustments
     */
    public InpcAdjustmentList list(ListInpcAdjustmentsParams params, RequestOptions options) {
        return api.request("GET", "/v1/inpc_adjustments", null, params, false, InpcAdjustmentList.class, options);
    }

    public InpcAdjustmentList list(ListInpcAdjustmentsParams params) {
        return list(params, null);
    }

    public InpcAdjustmentList list() {
        return list(null, null);
    }

    /**
     * Aceptar un ajuste por INPC
     * <p>
     * «Aceptar» (el del INPC) o «Cambiar…» (con factor o new_amount). La recurrente se repite con el precio nuevo y, si así está, se le escribe al cliente. En una empresa, lo hace la persona que creó la llave si puede cambiar precios (productos:editar) y, si la recurrente se timbra sola, puede timbrarla sin aprobación.
     * <p>
     * POST /v1/inpc_adjustments/{id}/accept
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas-recurrentes/accept-inpc-adjustment
     */
    public InpcAdjustment accept(String id, AcceptInpcAdjustmentParams params, RequestOptions options) {
        return api.request("POST", "/v1/inpc_adjustments/" + ApiClient.encode(id) + "/accept", params, null, true, InpcAdjustment.class, options);
    }

    public InpcAdjustment accept(String id, AcceptInpcAdjustmentParams params) {
        return accept(id, params, null);
    }

    public InpcAdjustment accept(String id) {
        return accept(id, null, null);
    }

    /**
     * Mantener el precio
     * <p>
     * «Mantener el precio» este año: no cambia nada y el próximo ajuste parte de este mes.
     * <p>
     * POST /v1/inpc_adjustments/{id}/keep
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas-recurrentes/keep-inpc-adjustment
     */
    public InpcAdjustment keep(String id, RequestOptions options) {
        return api.request("POST", "/v1/inpc_adjustments/" + ApiClient.encode(id) + "/keep", null, null, true, InpcAdjustment.class, options);
    }

    public InpcAdjustment keep(String id) {
        return keep(id, null);
    }
}
