// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ApprovePortalSupplierRequirementParams;
import com.fiscalisto.model.DecidePortalSupplierParams;
import com.fiscalisto.model.InvitePortalSupplierParams;
import com.fiscalisto.model.ListPortalSuppliersParams;
import com.fiscalisto.model.PortalSupplier;
import com.fiscalisto.model.PortalSupplierRequirementList;
import com.fiscalisto.model.RejectPortalSupplierBankAccountParams;
import com.fiscalisto.model.RejectPortalSupplierRequirementParams;

/**
 * Portal de proveedores: client.portalSuppliers().
 */
public final class PortalSuppliersService {
    private final ApiClient api;

    PortalSuppliersService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver lo que subió un proveedor
     * <p>
     * Los requisitos del alta que le aplican al proveedor y lo que subió de cada uno, con su revisión.
     * <p>
     * GET /v1/portal_suppliers/{id}/requirements
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/list-portal-supplier-requirements
     */
    public PortalSupplierRequirementList listRequirements(String id, RequestOptions options) {
        return api.request("GET", "/v1/portal_suppliers/" + ApiClient.encode(id) + "/requirements", null, null, false, PortalSupplierRequirementList.class, options);
    }

    public PortalSupplierRequirementList listRequirements(String id) {
        return listRequirements(id, null);
    }

    /**
     * Aprobar lo que subió un proveedor
     * <p>
     * Aprueba lo que subió para ese requisito (srq_…). Pide que quien creó la llave pueda revisar proveedores (proveedores:revisar). Contesta sus requisitos.
     * <p>
     * POST /v1/portal_suppliers/{id}/requirements/{requirement}/approve
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/approve-portal-supplier-requirement
     */
    public PortalSupplierRequirementList approveRequirement(String id, String requirement, ApprovePortalSupplierRequirementParams params, RequestOptions options) {
        return api.request("POST", "/v1/portal_suppliers/" + ApiClient.encode(id) + "/requirements/" + ApiClient.encode(requirement) + "/approve", params, null, true, PortalSupplierRequirementList.class, options);
    }

    public PortalSupplierRequirementList approveRequirement(String id, String requirement, ApprovePortalSupplierRequirementParams params) {
        return approveRequirement(id, requirement, params, null);
    }

    public PortalSupplierRequirementList approveRequirement(String id, String requirement) {
        return approveRequirement(id, requirement, null, null);
    }

    /**
     * Rechazar lo que subió un proveedor
     * <p>
     * Lo rechaza con su motivo (note): al proveedor le llega por correo para subirlo de nuevo. En pruebas el correo solo va a la gente de su Cuenta API. Contesta sus requisitos.
     * <p>
     * POST /v1/portal_suppliers/{id}/requirements/{requirement}/reject
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/reject-portal-supplier-requirement
     */
    public PortalSupplierRequirementList rejectRequirement(String id, String requirement, RejectPortalSupplierRequirementParams params, RequestOptions options) {
        return api.request("POST", "/v1/portal_suppliers/" + ApiClient.encode(id) + "/requirements/" + ApiClient.encode(requirement) + "/reject", params, null, true, PortalSupplierRequirementList.class, options);
    }

    public PortalSupplierRequirementList rejectRequirement(String id, String requirement, RejectPortalSupplierRequirementParams params) {
        return rejectRequirement(id, requirement, params, null);
    }

    public PortalSupplierRequirementList rejectRequirement(String id, String requirement) {
        return rejectRequirement(id, requirement, null, null);
    }

    /**
     * Listar proveedores del portal
     * <p>
     * Los proveedores invitados o registrados en el Portal de proveedores del emisor, los más recientes primero: su alta, sus documentos, la cuenta a la que se le paga y su calificación.
     * <p>
     * GET /v1/portal_suppliers
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/list-portal-suppliers
     */
    public Page<PortalSupplier> list(ListPortalSuppliersParams params, RequestOptions options) {
        return api.list("/v1/portal_suppliers", params, PortalSupplier.class, options);
    }

    public Page<PortalSupplier> list(ListPortalSuppliersParams params) {
        return list(params, null);
    }

    public Page<PortalSupplier> list() {
        return list(null, null);
    }

    /** Listar proveedores del portal: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<PortalSupplier> listAutoPaging(ListPortalSuppliersParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<PortalSupplier> listAutoPaging(ListPortalSuppliersParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<PortalSupplier> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Invitar un proveedor al portal
     * <p>
     * Como «Invitar proveedores» en la app: lo da de alta en el portal del emisor y, con send (por omisión), le manda la invitación a sus correos para que suba sus documentos y su cuenta. Uno que ya estaba contesta ese mismo proveedor (y le vuelve a mandar la invitación con send).
     * <p>
     * POST /v1/portal_suppliers
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/invite-portal-supplier
     */
    public PortalSupplier invite(InvitePortalSupplierParams params, RequestOptions options) {
        return api.request("POST", "/v1/portal_suppliers", params, null, true, PortalSupplier.class, options);
    }

    public PortalSupplier invite(InvitePortalSupplierParams params) {
        return invite(params, null);
    }

    /**
     * Ver un proveedor del portal
     * <p>
     * Su alta, sus documentos, su cuenta bancaria y su calificación por partes.
     * <p>
     * GET /v1/portal_suppliers/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/get-portal-supplier
     */
    public PortalSupplier get(String id, RequestOptions options) {
        return api.request("GET", "/v1/portal_suppliers/" + ApiClient.encode(id), null, null, false, PortalSupplier.class, options);
    }

    public PortalSupplier get(String id) {
        return get(id, null);
    }

    /**
     * Aprobar, rechazar o suspender un proveedor
     * <p>
     * Su alta, como en la app: approve la aprueba si ya tiene todos sus documentos (un alta incompleta solo la aprueba en la app quien configura el portal); reject y suspend piden el motivo, que el proveedor ve; reactivate lo vuelve a activar. Llega portal_supplier.approved al aprobarlo.
     * <p>
     * POST /v1/portal_suppliers/{id}/decision
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/decide-portal-supplier
     */
    public PortalSupplier decide(String id, DecidePortalSupplierParams params, RequestOptions options) {
        return api.request("POST", "/v1/portal_suppliers/" + ApiClient.encode(id) + "/decision", params, null, true, PortalSupplier.class, options);
    }

    public PortalSupplier decide(String id, DecidePortalSupplierParams params) {
        return decide(id, params, null);
    }

    /**
     * Rechazar la cuenta bancaria nueva de un proveedor
     * <p>
     * No se le paga a la cuenta nueva que dio el proveedor; si tenía una aprobada, se le sigue pagando ahí. Se le avisa por correo. Aprobar una cuenta se hace en la app: deja salir dinero a ella, así que una persona confirma quién es.
     * <p>
     * POST /v1/portal_suppliers/{id}/reject_bank_account
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/reject-portal-supplier-bank-account
     */
    public PortalSupplier rejectBankAccount(String id, RejectPortalSupplierBankAccountParams params, RequestOptions options) {
        return api.request("POST", "/v1/portal_suppliers/" + ApiClient.encode(id) + "/reject_bank_account", params, null, true, PortalSupplier.class, options);
    }

    public PortalSupplier rejectBankAccount(String id, RejectPortalSupplierBankAccountParams params) {
        return rejectBankAccount(id, params, null);
    }
}
