// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ApproveStockAdjustmentParams;
import com.fiscalisto.model.CreateStockAdjustmentParams;
import com.fiscalisto.model.ListStockAdjustmentsParams;
import com.fiscalisto.model.RejectStockAdjustmentParams;
import com.fiscalisto.model.StockAdjustment;

/**
 * Inventario: client.stockAdjustments().
 */
public final class StockAdjustmentsService {
    private final ApiClient api;

    StockAdjustmentsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ajustar existencias
     * <p>
     * Mete o saca existencias de un almacén con su motivo: el inventario inicial, una merma, un robo, un sobrante. Las entradas valen su unit_cost (o el costo promedio), las salidas el costo del emisor (promedio o PEPS). Los productos deben llevar track_stock: true. Se aplica al momento (status applied).
     * <p>
     * POST /v1/stock_adjustments
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/create-stock-adjustment
     */
    public StockAdjustment create(CreateStockAdjustmentParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_adjustments", params, null, true, StockAdjustment.class, options);
    }

    public StockAdjustment create(CreateStockAdjustmentParams params) {
        return create(params, null);
    }

    /**
     * Listar ajustes
     * <p>
     * Los ajustes del emisor, los más recientes primero.
     * <p>
     * GET /v1/stock_adjustments
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/list-stock-adjustments
     */
    public Page<StockAdjustment> list(ListStockAdjustmentsParams params, RequestOptions options) {
        return api.list("/v1/stock_adjustments", params, StockAdjustment.class, options);
    }

    public Page<StockAdjustment> list(ListStockAdjustmentsParams params) {
        return list(params, null);
    }

    public Page<StockAdjustment> list() {
        return list(null, null);
    }

    /** Listar ajustes: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<StockAdjustment> listAutoPaging(ListStockAdjustmentsParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<StockAdjustment> listAutoPaging(ListStockAdjustmentsParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<StockAdjustment> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver un ajuste
     * <p>
     * Un ajuste de existencias, con sus líneas.
     * <p>
     * GET /v1/stock_adjustments/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/get-stock-adjustment
     */
    public StockAdjustment get(String id, RequestOptions options) {
        return api.request("GET", "/v1/stock_adjustments/" + ApiClient.encode(id), null, null, false, StockAdjustment.class, options);
    }

    public StockAdjustment get(String id) {
        return get(id, null);
    }

    /**
     * Aprobar un ajuste
     * <p>
     * Un ajuste que espera aprobación (status pending, hecho en la app con «Aprobar ajustes» encendido) pasa su paso; con el último se aplica (status applied). La llave actúa como quien la creó, con su acceso en la empresa: debe poder aprobar ese paso, y no el ajuste que esa persona hizo (team_permission_denied, inventory_refused).
     * <p>
     * POST /v1/stock_adjustments/{id}/approve
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/approve-stock-adjustment
     */
    public StockAdjustment approve(String id, ApproveStockAdjustmentParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_adjustments/" + ApiClient.encode(id) + "/approve", params, null, true, StockAdjustment.class, options);
    }

    public StockAdjustment approve(String id, ApproveStockAdjustmentParams params) {
        return approve(id, params, null);
    }

    public StockAdjustment approve(String id) {
        return approve(id, null, null);
    }

    /**
     * Rechazar un ajuste
     * <p>
     * Un ajuste que espera aprobación queda rechazado (status rejected): nada se mueve. La llave actúa como quien la creó, como al aprobar.
     * <p>
     * POST /v1/stock_adjustments/{id}/reject
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/reject-stock-adjustment
     */
    public StockAdjustment reject(String id, RejectStockAdjustmentParams params, RequestOptions options) {
        return api.request("POST", "/v1/stock_adjustments/" + ApiClient.encode(id) + "/reject", params, null, true, StockAdjustment.class, options);
    }

    public StockAdjustment reject(String id, RejectStockAdjustmentParams params) {
        return reject(id, params, null);
    }

    public StockAdjustment reject(String id) {
        return reject(id, null, null);
    }

    /**
     * Deshacer un ajuste
     * <p>
     * Lo que movió un ajuste aplicado regresa (status reversed), como «Deshacer» en la app. Uno que no está aplicado: 400 inventory_refused.
     * <p>
     * POST /v1/stock_adjustments/{id}/reverse
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/reverse-stock-adjustment
     */
    public StockAdjustment reverse(String id, RequestOptions options) {
        return api.request("POST", "/v1/stock_adjustments/" + ApiClient.encode(id) + "/reverse", null, null, true, StockAdjustment.class, options);
    }

    public StockAdjustment reverse(String id) {
        return reverse(id, null);
    }
}
