// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateSupplierPortalRequirementParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.ListSupplierPortalRequirementsParams;
import com.fiscalisto.model.SupplierPortalRequirement;
import com.fiscalisto.model.SupplierPortalRequirementList;
import com.fiscalisto.model.UpdateSupplierPortalRequirementParams;

/**
 * Portal de proveedores: client.supplierPortalRequirements().
 */
public final class SupplierPortalRequirementsService {
    private final ApiClient api;

    SupplierPortalRequirementsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar los requisitos del portal
     * <p>
     * Lo que el portal pide a los proveedores: documentos y datos, en su alta y con cada factura.
     * <p>
     * GET /v1/supplier_portal_requirements
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/list-supplier-portal-requirements
     */
    public SupplierPortalRequirementList list(ListSupplierPortalRequirementsParams params, RequestOptions options) {
        return api.request("GET", "/v1/supplier_portal_requirements", null, params, false, SupplierPortalRequirementList.class, options);
    }

    public SupplierPortalRequirementList list(ListSupplierPortalRequirementsParams params) {
        return list(params, null);
    }

    public SupplierPortalRequirementList list() {
        return list(null, null);
    }

    /**
     * Pedir algo nuevo en el portal
     * <p>
     * Un documento (preset) o un dato (field_type) que se pide en el alta o con cada factura, a quién y cada cuánto vence.
     * <p>
     * POST /v1/supplier_portal_requirements
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/create-supplier-portal-requirement
     */
    public SupplierPortalRequirement create(CreateSupplierPortalRequirementParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_portal_requirements", params, null, true, SupplierPortalRequirement.class, options);
    }

    public SupplierPortalRequirement create(CreateSupplierPortalRequirementParams params) {
        return create(params, null);
    }

    /**
     * Cambiar un requisito del portal
     * <p>
     * Lo que mande cambia; lo demás se queda.
     * <p>
     * POST /v1/supplier_portal_requirements/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/update-supplier-portal-requirement
     */
    public SupplierPortalRequirement update(String id, UpdateSupplierPortalRequirementParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_portal_requirements/" + ApiClient.encode(id), params, null, true, SupplierPortalRequirement.class, options);
    }

    public SupplierPortalRequirement update(String id, UpdateSupplierPortalRequirementParams params) {
        return update(id, params, null);
    }

    public SupplierPortalRequirement update(String id) {
        return update(id, null, null);
    }

    /**
     * Dejar de pedir un requisito
     * <p>
     * Deja de pedirse a todos los proveedores; lo que ya subieron se queda.
     * <p>
     * DELETE /v1/supplier_portal_requirements/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/delete-supplier-portal-requirement
     */
    public Deleted delete(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/supplier_portal_requirements/" + ApiClient.encode(id), null, null, false, Deleted.class, options);
    }

    public Deleted delete(String id) {
        return delete(id, null);
    }
}
