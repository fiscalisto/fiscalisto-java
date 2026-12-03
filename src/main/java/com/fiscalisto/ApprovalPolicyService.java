// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ApprovalPolicy;
import com.fiscalisto.model.GetApprovalPolicyParams;
import com.fiscalisto.model.UpdateApprovalPolicyParams;

/**
 * Equipo: client.approvalPolicy().
 */
public final class ApprovalPolicyService {
    private final ApiClient api;

    ApprovalPolicyService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver las aprobaciones de facturas
     * <p>
     * Como Aprobaciones › Facturas: si las facturas (de más de threshold) y las cancelaciones de quien no puede aprobar esperan a quien sí antes de timbrarse.
     * <p>
     * GET /v1/approval_policy
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/get-approval-policy
     */
    public ApprovalPolicy get(GetApprovalPolicyParams params, RequestOptions options) {
        return api.request("GET", "/v1/approval_policy", null, params, false, ApprovalPolicy.class, options);
    }

    public ApprovalPolicy get(GetApprovalPolicyParams params) {
        return get(params, null);
    }

    public ApprovalPolicy get() {
        return get(null, null);
    }

    /**
     * Cambiar las aprobaciones de facturas
     * <p>
     * Cambia solo lo que manda. Pide que quien creó la llave pueda cambiar los datos de la empresa y aprobar facturas; encenderlas, que el plan tenga Aprobaciones (feature_not_in_plan). Queda en Ajustes › Cambios.
     * <p>
     * POST /v1/approval_policy
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/update-approval-policy
     */
    public ApprovalPolicy update(UpdateApprovalPolicyParams params, RequestOptions options) {
        return api.request("POST", "/v1/approval_policy", params, null, true, ApprovalPolicy.class, options);
    }

    public ApprovalPolicy update(UpdateApprovalPolicyParams params) {
        return update(params, null);
    }

    public ApprovalPolicy update() {
        return update(null, null);
    }
}
