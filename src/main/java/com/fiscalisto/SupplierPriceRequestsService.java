// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.DecideSupplierPriceRequestParams;
import com.fiscalisto.model.ListSupplierPriceRequestsParams;
import com.fiscalisto.model.SupplierPriceRequest;
import com.fiscalisto.model.SupplierPriceRequestList;

/**
 * Órdenes de compra: client.supplierPriceRequests().
 */
public final class SupplierPriceRequestsService {
    private final ApiClient api;

    SupplierPriceRequestsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar cambios de precio de proveedores
     * <p>
     * Los precios nuevos que sus proveedores proponen en el Portal de proveedores, con el de antes y el de ahora de cada producto, los más recientes primero.
     * <p>
     * GET /v1/supplier_price_requests
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-supplier-price-requests
     */
    public SupplierPriceRequestList list(ListSupplierPriceRequestsParams params, RequestOptions options) {
        return api.request("GET", "/v1/supplier_price_requests", null, params, false, SupplierPriceRequestList.class, options);
    }

    public SupplierPriceRequestList list(ListSupplierPriceRequestsParams params) {
        return list(params, null);
    }

    public SupplierPriceRequestList list() {
        return list(null, null);
    }

    /**
     * Ver un cambio de precio
     * <p>
     * Una propuesta de precios de un proveedor, producto por producto.
     * <p>
     * GET /v1/supplier_price_requests/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-supplier-price-request
     */
    public SupplierPriceRequest get(String id, RequestOptions options) {
        return api.request("GET", "/v1/supplier_price_requests/" + ApiClient.encode(id), null, null, false, SupplierPriceRequest.class, options);
    }

    public SupplierPriceRequest get(String id) {
        return get(id, null);
    }

    /**
     * Decidir un cambio de precio
     * <p>
     * Aprueba los productos de approve (sus precios entran al catálogo desde starts_on) y rechaza lo demás que espera en la propuesta; al proveedor le llega la respuesta con note. Una ya decidida: 400 inventory_refused.
     * <p>
     * POST /v1/supplier_price_requests/{id}/decide
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/decide-supplier-price-request
     */
    public SupplierPriceRequest decide(String id, DecideSupplierPriceRequestParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_price_requests/" + ApiClient.encode(id) + "/decide", params, null, true, SupplierPriceRequest.class, options);
    }

    public SupplierPriceRequest decide(String id, DecideSupplierPriceRequestParams params) {
        return decide(id, params, null);
    }
}
