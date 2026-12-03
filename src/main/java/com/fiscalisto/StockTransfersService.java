// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateStockTransferParams;
import com.fiscalisto.model.ListStockTransfersParams;
import com.fiscalisto.model.ReceiveStockTransferParams;
import com.fiscalisto.model.StockTransfer;

/**
 * Inventario: client.stockTransfers().
 */
public final class StockTransfersService {
    private final ApiClient api;

    StockTransfersService(ApiClient api) {
        this.api = api;
    }

    /**
     * Crear un traspaso
     * <p>
     * Un traspaso de un almacén a otro del mismo emisor, en borrador (status draft) o mandado de una vez con send: true (status in_transit: sale del origen al costo del emisor). En un emisor de la API, enciende «Varios almacenes por sucursal» si estaba apagado; en una empresa se enciende en Inventario › Configurar inventario (si no, 400 inventory_refused). Entre RFC distintos no es un traspaso: 400 inventory_refused.
     * <p>
     * POST /v1/stock_transfers
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/create-stock-transfer
     */
    public StockTransfer create(CreateStockTransferParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_transfers", params, null, true, StockTransfer.class, options);
    }

    public StockTransfer create(CreateStockTransferParams params) {
        return create(params, null);
    }

    /**
     * Listar traspasos
     * <p>
     * Los traspasos del emisor, los más recientes primero.
     * <p>
     * GET /v1/stock_transfers
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/list-stock-transfers
     */
    public Page<StockTransfer> list(ListStockTransfersParams params, RequestOptions options) {
        return api.list("/v1/stock_transfers", params, StockTransfer.class, options);
    }

    public Page<StockTransfer> list(ListStockTransfersParams params) {
        return list(params, null);
    }

    public Page<StockTransfer> list() {
        return list(null, null);
    }

    /** Listar traspasos: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<StockTransfer> listAutoPaging(ListStockTransfersParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<StockTransfer> listAutoPaging(ListStockTransfersParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<StockTransfer> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver un traspaso
     * <p>
     * Un traspaso con sus líneas: lo que salió y lo que llegó.
     * <p>
     * GET /v1/stock_transfers/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/get-stock-transfer
     */
    public StockTransfer get(String id, RequestOptions options) {
        return api.request("GET", "/v1/stock_transfers/" + ApiClient.encode(id), null, null, false, StockTransfer.class, options);
    }

    public StockTransfer get(String id) {
        return get(id, null);
    }

    /**
     * Mandar un traspaso
     * <p>
     * Lo de un borrador sale del almacén de origen (status in_transit), cada lote como se eligió. Uno ya mandado: 400 inventory_refused.
     * <p>
     * POST /v1/stock_transfers/{id}/send
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/send-stock-transfer
     */
    public StockTransfer send(String id, RequestOptions options) {
        return api.request("POST", "/v1/stock_transfers/" + ApiClient.encode(id) + "/send", null, null, true, StockTransfer.class, options);
    }

    public StockTransfer send(String id) {
        return send(id, null);
    }

    /**
     * Recibir un traspaso
     * <p>
     * Lo que viene en camino entra al almacén destino al costo con que salió (status received). Mande lines para lo que de verdad llegó de alguna; lo que falte se perdió en el camino.
     * <p>
     * POST /v1/stock_transfers/{id}/receive
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/receive-stock-transfer
     */
    public StockTransfer receive(String id, ReceiveStockTransferParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_transfers/" + ApiClient.encode(id) + "/receive", params, null, true, StockTransfer.class, options);
    }

    public StockTransfer receive(String id, ReceiveStockTransferParams params) {
        return receive(id, params, null);
    }

    public StockTransfer receive(String id) {
        return receive(id, null, null);
    }

    /**
     * Cancelar un traspaso
     * <p>
     * Un borrador, o uno en camino (lo que salió regresa al origen), queda cancelado (status canceled). Uno recibido: 400 inventory_refused.
     * <p>
     * POST /v1/stock_transfers/{id}/cancel
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/cancel-stock-transfer
     */
    public StockTransfer cancel(String id, RequestOptions options) {
        return api.request("POST", "/v1/stock_transfers/" + ApiClient.encode(id) + "/cancel", null, null, true, StockTransfer.class, options);
    }

    public StockTransfer cancel(String id) {
        return cancel(id, null);
    }
}
