// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ApprovalRequest;
import com.fiscalisto.model.ApproveApprovalRequestParams;
import com.fiscalisto.model.ListApprovalRequestsParams;
import com.fiscalisto.model.RejectApprovalRequestParams;

/**
 * Facturas: client.approvalRequests().
 */
public final class ApprovalRequestsService {
    private final ApiClient api;

    ApprovalRequestsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar aprobaciones
     * <p>
     * Las facturas y cancelaciones que los miembros pidieron aprobar en la app (Pendientes › Por aprobar), las más recientes primero; por omisión las que esperan (status pending). can_approve dice si esta llave puede resolver el paso que espera.
     * <p>
     * GET /v1/approval_requests
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/list-approval-requests
     */
    public Page<ApprovalRequest> list(ListApprovalRequestsParams params, RequestOptions options) {
        return api.list("/v1/approval_requests", params, ApprovalRequest.class, options);
    }

    public Page<ApprovalRequest> list(ListApprovalRequestsParams params) {
        return list(params, null);
    }

    public Page<ApprovalRequest> list() {
        return list(null, null);
    }

    /** Listar aprobaciones: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<ApprovalRequest> listAutoPaging(ListApprovalRequestsParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<ApprovalRequest> listAutoPaging(ListApprovalRequestsParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<ApprovalRequest> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver una aprobación
     * <p>
     * Qué se pidió, quién, en qué paso va y si esta llave puede resolverla.
     * <p>
     * GET /v1/approval_requests/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/get-approval-request
     */
    public ApprovalRequest get(String id, RequestOptions options) {
        return api.request("GET", "/v1/approval_requests/" + ApiClient.encode(id), null, null, false, ApprovalRequest.class, options);
    }

    public ApprovalRequest get(String id) {
        return get(id, null);
    }

    /**
     * Aprobar
     * <p>
     * Como «Aprobar y timbrar» o «Aprobar y cancelar» en la app. Con pasos de aprobación, aprueba el paso que espera y pasa al siguiente; el último timbra la factura (como la persona que la pidió) o manda la cancelación al SAT. La llave solo aprueba un paso que no nombra a nadie: uno con personas contesta 403 approval_not_allowed y lo aprueban ellas en la app. Si timbrar pide confirmar un aviso (posible duplicado, cliente en la lista 69-B), contesta 409 approval_needs_confirmation con warnings: repítala con sus claves en acknowledged. Si el PAC no contesta, 202: quedó aprobada y se timbra sola.
     * <p>
     * POST /v1/approval_requests/{id}/approve
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/approve-approval-request
     */
    public ApprovalRequest approve(String id, ApproveApprovalRequestParams params, RequestOptions options) {
        return api.request("POST", "/v1/approval_requests/" + ApiClient.encode(id) + "/approve", params, null, true, ApprovalRequest.class, options);
    }

    public ApprovalRequest approve(String id, ApproveApprovalRequestParams params) {
        return approve(id, params, null);
    }

    public ApprovalRequest approve(String id) {
        return approve(id, null, null);
    }

    /**
     * Rechazar
     * <p>
     * Como «Rechazar con comentario»: quien la pidió recibe el comentario y la factura vuelve a borrador para corregirla. Una cancelación rechazada no se hace. Con pasos de aprobación, rechaza quien puede aprobar el paso que espera.
     * <p>
     * POST /v1/approval_requests/{id}/reject
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/reject-approval-request
     */
    public ApprovalRequest reject(String id, RejectApprovalRequestParams params, RequestOptions options) {
        return api.request("POST", "/v1/approval_requests/" + ApiClient.encode(id) + "/reject", params, null, true, ApprovalRequest.class, options);
    }

    public ApprovalRequest reject(String id, RejectApprovalRequestParams params) {
        return reject(id, params, null);
    }

    /**
     * Retirar
     * <p>
     * Como «Retirar solicitud»: deja de esperar aprobación y el borrador se puede editar otra vez (POST /v1/invoices/{id} también la retira).
     * <p>
     * POST /v1/approval_requests/{id}/withdraw
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/withdraw-approval-request
     */
    public ApprovalRequest withdraw(String id, RequestOptions options) {
        return api.request("POST", "/v1/approval_requests/" + ApiClient.encode(id) + "/withdraw", null, null, true, ApprovalRequest.class, options);
    }

    public ApprovalRequest withdraw(String id) {
        return withdraw(id, null);
    }
}
