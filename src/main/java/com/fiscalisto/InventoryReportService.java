// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.GetInventoryReportParams;
import com.fiscalisto.model.InventoryReport;

/**
 * Inventario: client.inventoryReport().
 */
public final class InventoryReportService {
    private final ApiClient api;

    InventoryReportService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver un reporte de inventario
     * <p>
     * Como Inventario › Reportes: valuation (existencias y su valor al cierre de date, LISR art. 76), rotation (lo vendido, días de existencia y vueltas en days), slow_moving (lo que no salió en days), expiring (lotes que caducan en days) o abc (los productos por su costo de ventas en days: A el 80 %, B el 15 %, C el resto).
     * <p>
     * GET /v1/inventory_report
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/get-inventory-report
     */
    public InventoryReport get(GetInventoryReportParams params, RequestOptions options) {
        return api.request("GET", "/v1/inventory_report", null, params, false, InventoryReport.class, options);
    }

    public InventoryReport get(GetInventoryReportParams params) {
        return get(params, null);
    }
}
