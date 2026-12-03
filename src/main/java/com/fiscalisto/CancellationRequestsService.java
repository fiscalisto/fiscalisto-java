// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.AnswerCancellationRequestParams;
import com.fiscalisto.model.CancellationRequest;
import com.fiscalisto.model.ListCancellationRequestsParams;

/**
 * Descargas del SAT: client.cancellationRequests().
 */
public final class CancellationRequestsService {
    private final ApiClient api;

    CancellationRequestsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar solicitudes de cancelación recibidas
     * <p>
     * Las facturas recibidas cuyo proveedor pidió cancelarlas y esperan su respuesta, las más recientes primero (las que la app muestra para «Responder»). Sin respuesta en 3 días hábiles, el SAT la da por aceptada: responda con POST /v1/cancellation_requests/{id}/answer.
     * <p>
     * GET /v1/cancellation_requests
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/descargas-del-sat/list-cancellation-requests
     */
    public Page<CancellationRequest> list(ListCancellationRequestsParams params, RequestOptions options) {
        return api.list("/v1/cancellation_requests", params, CancellationRequest.class, options);
    }

    public Page<CancellationRequest> list(ListCancellationRequestsParams params) {
        return list(params, null);
    }

    public Page<CancellationRequest> list() {
        return list(null, null);
    }

    /** Listar solicitudes de cancelación recibidas: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<CancellationRequest> listAutoPaging(ListCancellationRequestsParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<CancellationRequest> listAutoPaging(ListCancellationRequestsParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<CancellationRequest> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver una solicitud de cancelación recibida
     * <p>
     * Con el id de la factura recibida (sat_…): su estado (pendiente, aceptada, rechazada o vencida) y hasta cuándo responder. Una factura que nunca tuvo solicitud responde 404.
     * <p>
     * GET /v1/cancellation_requests/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/descargas-del-sat/get-cancellation-request
     */
    public CancellationRequest get(String id, RequestOptions options) {
        return api.request("GET", "/v1/cancellation_requests/" + ApiClient.encode(id), null, null, false, CancellationRequest.class, options);
    }

    public CancellationRequest get(String id) {
        return get(id, null);
    }

    /**
     * Aceptar o rechazar una solicitud de cancelación
     * <p>
     * Como «Aceptar» o «Rechazar» en la app. Se firma con el CSD del RFC receptor guardado en Fiscalisto: sin él, 422 cancellation_answer_failed (súbalo en la app, en Credenciales). Un CFDI que timbró otro PAC se responde en el portal del SAT con la e.firma guardada: contesta 202 con answering mientras tanto y termina en uno o dos minutos. Aceptar cancela el CFDI y no se deshace. Una que ya no está pendiente responde 409 cancellation_request_not_pending.
     * <p>
     * POST /v1/cancellation_requests/{id}/answer
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/descargas-del-sat/answer-cancellation-request
     */
    public CancellationRequest answer(String id, AnswerCancellationRequestParams params, RequestOptions options) {
        return api.request("POST", "/v1/cancellation_requests/" + ApiClient.encode(id) + "/answer", params, null, true, CancellationRequest.class, options);
    }

    public CancellationRequest answer(String id, AnswerCancellationRequestParams params) {
        return answer(id, params, null);
    }
}
