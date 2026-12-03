// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateIdseSubmissionParams;
import com.fiscalisto.model.IdseSubmission;
import com.fiscalisto.model.IdseSubmissionBatch;
import com.fiscalisto.model.IdseSubmissionRelease;
import com.fiscalisto.model.ListIdseSubmissionsParams;

/**
 * Nómina: client.idseSubmissions().
 */
public final class IdseSubmissionsService {
    private final ApiClient api;

    IdseSubmissionsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Enviar movimientos directamente al IDSE
     * <p>
     * Genera y firma con la e.firma conectada los archivos DISPMAG (uno por tipo: 08 altas/reingresos, 07 modificaciones de salario, 02 bajas) y los sube directamente al IDSE del IMSS. Consume 1 timbre por cada movimiento efectivamente enviado en producción; si el IDSE rechaza el archivo antes de asignar lote o falla el inicio de sesión, los timbres de los movimientos no enviados se devuelven al instante. Mande Idempotency-Key para reintentos seguros. En modo de pruebas es gratis, procesa el lote al instante, guarda constancias PDF/CSV y emite idse_lote.processed (use un NSS terminado en 99 o el texto RECHAZAR en el nombre para simular un rechazo del IMSS).
     * <p>
     * POST /v1/idse_submissions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/create-idse-submission
     */
    public IdseSubmissionBatch create(CreateIdseSubmissionParams params, RequestOptions options) {
        return api.request("POST", "/v1/idse_submissions", params, null, true, IdseSubmissionBatch.class, options);
    }

    public IdseSubmissionBatch create(CreateIdseSubmissionParams params) {
        return create(params, null);
    }

    public IdseSubmissionBatch create() {
        return create(null, null);
    }

    /**
     * Listar envíos al IDSE
     * <p>
     * Los archivos DISPMAG enviados al IDSE desde la API o la app, del más reciente al más antiguo.
     * <p>
     * GET /v1/idse_submissions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/list-idse-submissions
     */
    public Page<IdseSubmission> list(ListIdseSubmissionsParams params, RequestOptions options) {
        return api.list("/v1/idse_submissions", params, IdseSubmission.class, options);
    }

    public Page<IdseSubmission> list(ListIdseSubmissionsParams params) {
        return list(params, null);
    }

    public Page<IdseSubmission> list() {
        return list(null, null);
    }

    /** Listar envíos al IDSE: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<IdseSubmission> listAutoPaging(ListIdseSubmissionsParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<IdseSubmission> listAutoPaging(ListIdseSubmissionsParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<IdseSubmission> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver un envío al IDSE
     * <p>
     * Detalle de un envío al IDSE, sus movimientos incluidos, huella SHA-256, número de lote y enlace a su objeto lote (lote_id).
     * <p>
     * GET /v1/idse_submissions/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-submission
     */
    public IdseSubmission get(String id, RequestOptions options) {
        return api.request("GET", "/v1/idse_submissions/" + ApiClient.encode(id), null, null, false, IdseSubmission.class, options);
    }

    public IdseSubmission get(String id) {
        return get(id, null);
    }

    /**
     * Liberar un envío al IDSE sin confirmar
     * <p>
     * Marca como no llegado al IMSS un envío en estado unconfirmed (o atascado más de 3 días sin procesarse) y devuelve sus movimientos a pendientes para poder corregirlos o enviarlos otra vez.
     * <p>
     * POST /v1/idse_submissions/{id}/release
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/release-idse-submission
     */
    public IdseSubmissionRelease release(String id, RequestOptions options) {
        return api.request("POST", "/v1/idse_submissions/" + ApiClient.encode(id) + "/release", null, null, true, IdseSubmissionRelease.class, options);
    }

    public IdseSubmissionRelease release(String id) {
        return release(id, null);
    }
}
