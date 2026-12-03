// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreatePurchaseScheduleParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.ListPurchaseSchedulesParams;
import com.fiscalisto.model.PurchaseOrder;
import com.fiscalisto.model.PurchaseSchedule;
import com.fiscalisto.model.PurchaseScheduleList;
import com.fiscalisto.model.UpdatePurchaseScheduleParams;

/**
 * Órdenes de compra: client.purchaseSchedules().
 */
public final class PurchaseSchedulesService {
    private final ApiClient api;

    PurchaseSchedulesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar las compras frecuentes
     * <p>
     * Las compras frecuentes de los almacenes del emisor, la que sigue primero (las pausadas al final).
     * <p>
     * GET /v1/purchase_schedules
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-schedules
     */
    public PurchaseScheduleList list(ListPurchaseSchedulesParams params, RequestOptions options) {
        return api.request("GET", "/v1/purchase_schedules", null, params, false, PurchaseScheduleList.class, options);
    }

    public PurchaseScheduleList list(ListPurchaseSchedulesParams params) {
        return list(params, null);
    }

    public PurchaseScheduleList list() {
        return list(null, null);
    }

    /**
     * Crear una compra frecuente
     * <p>
     * Lo mismo al mismo proveedor en sus días: action remind avisa que toca pedir; draft hace la orden en borrador. Corre cada mañana a las 8 (hora de la Ciudad de México).
     * <p>
     * POST /v1/purchase_schedules
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-purchase-schedule
     */
    public PurchaseSchedule create(CreatePurchaseScheduleParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_schedules", params, null, true, PurchaseSchedule.class, options);
    }

    public PurchaseSchedule create(CreatePurchaseScheduleParams params) {
        return create(params, null);
    }

    /**
     * Ver una compra frecuente
     * <p>
     * Una compra frecuente con su próxima fecha, la última orden que hizo y lo que costaría.
     * <p>
     * GET /v1/purchase_schedules/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-purchase-schedule
     */
    public PurchaseSchedule get(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_schedules/" + ApiClient.encode(id), null, null, false, PurchaseSchedule.class, options);
    }

    public PurchaseSchedule get(String id) {
        return get(id, null);
    }

    /**
     * Cambiar una compra frecuente
     * <p>
     * Lo que mande cambia; lo demás se queda. paused true la pausa; false la vuelve a programar.
     * <p>
     * POST /v1/purchase_schedules/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/update-purchase-schedule
     */
    public PurchaseSchedule update(String id, UpdatePurchaseScheduleParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_schedules/" + ApiClient.encode(id), params, null, true, PurchaseSchedule.class, options);
    }

    public PurchaseSchedule update(String id, UpdatePurchaseScheduleParams params) {
        return update(id, params, null);
    }

    public PurchaseSchedule update(String id) {
        return update(id, null, null);
    }

    /**
     * Borrar una compra frecuente
     * <p>
     * Deja de correr; las órdenes que ya hizo se quedan.
     * <p>
     * DELETE /v1/purchase_schedules/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/delete-purchase-schedule
     */
    public Deleted delete(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/purchase_schedules/" + ApiClient.encode(id), null, null, false, Deleted.class, options);
    }

    public Deleted delete(String id) {
        return delete(id, null);
    }

    /**
     * Comenzar el pedido de una compra frecuente
     * <p>
     * Como «Comenzar pedido»: hace ahora su orden en borrador, cada producto al último precio del proveedor, para cambiarla y enviarla.
     * <p>
     * POST /v1/purchase_schedules/{id}/start
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/start-purchase-schedule
     */
    public PurchaseOrder start(String id, RequestOptions options) {
        return api.request("POST", "/v1/purchase_schedules/" + ApiClient.encode(id) + "/start", null, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder start(String id) {
        return start(id, null);
    }
}
