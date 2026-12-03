// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ApplyStockCountParams;
import com.fiscalisto.model.CountStockCountLineParams;
import com.fiscalisto.model.CreateStockCountParams;
import com.fiscalisto.model.ListStockCountLinesParams;
import com.fiscalisto.model.ListStockCountsParams;
import com.fiscalisto.model.StockCount;
import com.fiscalisto.model.StockCountLine;

/**
 * Inventario: client.stockCounts().
 */
public final class StockCountsService {
    private final ApiClient api;

    StockCountsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Empezar un conteo físico
     * <p>
     * Un conteo de un almacén (status open) con una línea por producto y lote de lo que el sistema espera ahí: todos los que llevan existencias, o los de products. En un emisor de la API, enciende «Conteos físicos» si estaba apagado; en una empresa se enciende en Inventario › Configurar inventario (si no, 400 inventory_refused). Otro conteo abierto de los mismos productos en ese almacén: 400 inventory_refused.
     * <p>
     * POST /v1/stock_counts
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/create-stock-count
     */
    public StockCount create(CreateStockCountParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_counts", params, null, true, StockCount.class, options);
    }

    public StockCount create(CreateStockCountParams params) {
        return create(params, null);
    }

    /**
     * Listar conteos
     * <p>
     * Los conteos del emisor, los más recientes primero.
     * <p>
     * GET /v1/stock_counts
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/list-stock-counts
     */
    public Page<StockCount> list(ListStockCountsParams params, RequestOptions options) {
        return api.list("/v1/stock_counts", params, StockCount.class, options);
    }

    public Page<StockCount> list(ListStockCountsParams params) {
        return list(params, null);
    }

    public Page<StockCount> list() {
        return list(null, null);
    }

    /** Listar conteos: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<StockCount> listAutoPaging(ListStockCountsParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<StockCount> listAutoPaging(ListStockCountsParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<StockCount> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver un conteo
     * <p>
     * Un conteo: cuántas líneas tiene, cuántas se contaron y su ajuste al aplicarlo.
     * <p>
     * GET /v1/stock_counts/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/get-stock-count
     */
    public StockCount get(String id, RequestOptions options) {
        return api.request("GET", "/v1/stock_counts/" + ApiClient.encode(id), null, null, false, StockCount.class, options);
    }

    public StockCount get(String id) {
        return get(id, null);
    }

    /**
     * Listar las líneas de un conteo
     * <p>
     * Lo esperado y lo contado de cada producto y lote, en el orden en que se agregaron.
     * <p>
     * GET /v1/stock_counts/{id}/lines
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/list-stock-count-lines
     */
    public Page<StockCountLine> listLines(String id, ListStockCountLinesParams params, RequestOptions options) {
        return api.list("/v1/stock_counts/" + ApiClient.encode(id) + "/lines", params, StockCountLine.class, options);
    }

    public Page<StockCountLine> listLines(String id, ListStockCountLinesParams params) {
        return listLines(id, params, null);
    }

    public Page<StockCountLine> listLines(String id) {
        return listLines(id, null, null);
    }

    /** Listar las líneas de un conteo: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<StockCountLine> listLinesAutoPaging(String id, ListStockCountLinesParams params, RequestOptions options) {
        return listLines(id, params, options).autoPagingIterable();
    }

    public Iterable<StockCountLine> listLinesAutoPaging(String id, ListStockCountLinesParams params) {
        return listLinesAutoPaging(id, params, null);
    }

    public Iterable<StockCountLine> listLinesAutoPaging() {
        return listLinesAutoPaging(null, null);
    }

    /**
     * Registrar lo contado
     * <p>
     * Lo que se contó de un producto (y lote): reemplaza lo anterior, o se suma con add: true. Un producto o lote que no se esperaba se agrega con lo esperado en 0. Un conteo cerrado: 400 inventory_refused.
     * <p>
     * POST /v1/stock_counts/{id}/lines
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/count-stock-count-line
     */
    public StockCountLine countLine(String id, CountStockCountLineParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_counts/" + ApiClient.encode(id) + "/lines", params, null, true, StockCountLine.class, options);
    }

    public StockCountLine countLine(String id, CountStockCountLineParams params) {
        return countLine(id, params, null);
    }

    /**
     * Aplicar un conteo
     * <p>
     * Las diferencias entre lo contado y lo que hay ahora son un ajuste «Conteo físico» (reason count), que se aplica al momento (status applied, con su adjustment). Sin diferencias, se cierra sin ajuste.
     * <p>
     * POST /v1/stock_counts/{id}/apply
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/apply-stock-count
     */
    public StockCount apply(String id, ApplyStockCountParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_counts/" + ApiClient.encode(id) + "/apply", params, null, true, StockCount.class, options);
    }

    public StockCount apply(String id, ApplyStockCountParams params) {
        return apply(id, params, null);
    }

    public StockCount apply(String id) {
        return apply(id, null, null);
    }

    /**
     * Cancelar un conteo
     * <p>
     * Un conteo abierto queda cancelado (status canceled): nada se ajusta.
     * <p>
     * POST /v1/stock_counts/{id}/cancel
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/cancel-stock-count
     */
    public StockCount cancel(String id, RequestOptions options) {
        return api.request("POST", "/v1/stock_counts/" + ApiClient.encode(id) + "/cancel", null, null, true, StockCount.class, options);
    }

    public StockCount cancel(String id) {
        return cancel(id, null);
    }
}
