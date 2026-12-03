// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreatePurchaseProjectParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.ListPurchaseProjectsParams;
import com.fiscalisto.model.PurchaseProject;
import com.fiscalisto.model.PurchaseProjectList;
import com.fiscalisto.model.UpdatePurchaseProjectParams;

/**
 * Órdenes de compra: client.purchaseProjects().
 */
public final class PurchaseProjectsService {
    private final ApiClient api;

    PurchaseProjectsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar los proyectos de compras
     * <p>
     * Los proyectos de la empresa, los en curso primero, con lo pedido, en borrador y recibido de las órdenes de este emisor.
     * <p>
     * GET /v1/purchase_projects
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-projects
     */
    public PurchaseProjectList list(ListPurchaseProjectsParams params, RequestOptions options) {
        return api.request("GET", "/v1/purchase_projects", null, params, false, PurchaseProjectList.class, options);
    }

    public PurchaseProjectList list(ListPurchaseProjectsParams params) {
        return list(params, null);
    }

    public PurchaseProjectList list() {
        return list(null, null);
    }

    /**
     * Crear un proyecto de compras
     * <p>
     * Un proyecto nuevo (su nombre no se repite en la empresa), para repartirle órdenes con POST /v1/purchase_orders/{id}/projects.
     * <p>
     * POST /v1/purchase_projects
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-purchase-project
     */
    public PurchaseProject create(CreatePurchaseProjectParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_projects", params, null, true, PurchaseProject.class, options);
    }

    public PurchaseProject create(CreatePurchaseProjectParams params) {
        return create(params, null);
    }

    /**
     * Ver un proyecto de compras
     * <p>
     * Un proyecto con lo pedido, en borrador y recibido de las órdenes de este emisor.
     * <p>
     * GET /v1/purchase_projects/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-purchase-project
     */
    public PurchaseProject get(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_projects/" + ApiClient.encode(id), null, null, false, PurchaseProject.class, options);
    }

    public PurchaseProject get(String id) {
        return get(id, null);
    }

    /**
     * Cambiar un proyecto de compras
     * <p>
     * Lo que mande cambia; lo demás se queda. status done o canceled lo cierra (sus órdenes siguen en él).
     * <p>
     * POST /v1/purchase_projects/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/update-purchase-project
     */
    public PurchaseProject update(String id, UpdatePurchaseProjectParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_projects/" + ApiClient.encode(id), params, null, true, PurchaseProject.class, options);
    }

    public PurchaseProject update(String id, UpdatePurchaseProjectParams params) {
        return update(id, params, null);
    }

    public PurchaseProject update(String id) {
        return update(id, null, null);
    }

    /**
     * Borrar un proyecto de compras
     * <p>
     * Como «Borrar proyecto»: sus órdenes se quedan como están, sin él.
     * <p>
     * DELETE /v1/purchase_projects/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/delete-purchase-project
     */
    public Deleted delete(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/purchase_projects/" + ApiClient.encode(id), null, null, false, Deleted.class, options);
    }

    public Deleted delete(String id) {
        return delete(id, null);
    }
}
