// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateOrdersFromRequisitionsParams;
import com.fiscalisto.model.CreateRequisitionParams;
import com.fiscalisto.model.ListRequisitionsParams;
import com.fiscalisto.model.RejectRequisitionParams;
import com.fiscalisto.model.Requisition;
import com.fiscalisto.model.RequisitionOrdersResult;
import com.fiscalisto.model.UpdateRequisitionParams;

/**
 * Órdenes de compra: client.requisitions().
 */
public final class RequisitionsService {
    private final ApiClient api;

    RequisitionsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Hacer órdenes de compra de requisiciones
     * <p>
     * Las líneas que esperan de esas requisiciones (todas, o solo lines con lo que Compras cambie) se agrupan por proveedor y almacén: cada grupo es una orden en borrador, cada producto al último precio de su proveedor. Un producto sin proveedor conocido ni supplier se queda fuera (skipped_lines) y su requisición sigue esperando.
     * <p>
     * POST /v1/requisitions/to_orders
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-orders-from-requisitions
     */
    public RequisitionOrdersResult toOrders(CreateOrdersFromRequisitionsParams params, RequestOptions options) {
        return api.request("POST", "/v1/requisitions/to_orders", params, null, true, RequisitionOrdersResult.class, options);
    }

    public RequisitionOrdersResult toOrders(CreateOrdersFromRequisitionsParams params) {
        return toOrders(params, null);
    }

    /**
     * Crear una requisición
     * <p>
     * Lo que un almacén le pide a Compras: productos del catálogo y cuánto (status pending). A Compras le llega el aviso. Se vuelve órdenes de compra con POST /v1/requisitions/to_orders.
     * <p>
     * POST /v1/requisitions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-requisition
     */
    public Requisition create(CreateRequisitionParams params, RequestOptions options) {
        return api.request("POST", "/v1/requisitions", params, null, true, Requisition.class, options);
    }

    public Requisition create(CreateRequisitionParams params) {
        return create(params, null);
    }

    /**
     * Listar requisiciones
     * <p>
     * Las requisiciones del emisor, las más recientes primero.
     * <p>
     * GET /v1/requisitions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-requisitions
     */
    public Page<Requisition> list(ListRequisitionsParams params, RequestOptions options) {
        return api.list("/v1/requisitions", params, Requisition.class, options);
    }

    public Page<Requisition> list(ListRequisitionsParams params) {
        return list(params, null);
    }

    public Page<Requisition> list() {
        return list(null, null);
    }

    /** Listar requisiciones: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<Requisition> listAutoPaging(ListRequisitionsParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<Requisition> listAutoPaging(ListRequisitionsParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<Requisition> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver una requisición
     * <p>
     * Una requisición con sus líneas y la orden de compra a la que fue cada una.
     * <p>
     * GET /v1/requisitions/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-requisition
     */
    public Requisition get(String id, RequestOptions options) {
        return api.request("GET", "/v1/requisitions/" + ApiClient.encode(id), null, null, false, Requisition.class, options);
    }

    public Requisition get(String id) {
        return get(id, null);
    }

    /**
     * Cambiar una requisición
     * <p>
     * Mientras espera (pending): lo que no mande se queda como está, y lines reemplaza todas sus líneas. Una ya atendida: 400 inventory_refused.
     * <p>
     * POST /v1/requisitions/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/update-requisition
     */
    public Requisition update(String id, UpdateRequisitionParams params, RequestOptions options) {
        return api.request("POST", "/v1/requisitions/" + ApiClient.encode(id), params, null, true, Requisition.class, options);
    }

    public Requisition update(String id, UpdateRequisitionParams params) {
        return update(id, params, null);
    }

    public Requisition update(String id) {
        return update(id, null, null);
    }

    /**
     * Rechazar una requisición
     * <p>
     * Compras no la atiende (status rejected), con su reason. Si parte ya fue a una orden, lo demás se descarta y queda ordered.
     * <p>
     * POST /v1/requisitions/{id}/reject
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/reject-requisition
     */
    public Requisition reject(String id, RejectRequisitionParams params, RequestOptions options) {
        return api.request("POST", "/v1/requisitions/" + ApiClient.encode(id) + "/reject", params, null, true, Requisition.class, options);
    }

    public Requisition reject(String id, RejectRequisitionParams params) {
        return reject(id, params, null);
    }

    /**
     * Cancelar una requisición
     * <p>
     * Quien la pidió (la misma llave) ya no la necesita (status canceled). Compras la rechaza en vez de cancelarla.
     * <p>
     * POST /v1/requisitions/{id}/cancel
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/cancel-requisition
     */
    public Requisition cancel(String id, RequestOptions options) {
        return api.request("POST", "/v1/requisitions/" + ApiClient.encode(id) + "/cancel", null, null, true, Requisition.class, options);
    }

    public Requisition cancel(String id) {
        return cancel(id, null);
    }
}
