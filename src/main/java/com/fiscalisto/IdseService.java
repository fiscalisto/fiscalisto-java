// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ConnectIdseParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.IdseConnection;
import com.fiscalisto.model.IdseSync;

/**
 * Nómina: client.idse().
 */
public final class IdseService {
    private final ApiClient api;

    IdseService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver la conexión con el IDSE de un emisor
     * <p>
     * Estado de la conexión directa con el IDSE del IMSS: qué e.firma usa (propia o del representante legal), los registros patronales que devolvió el IDSE, si está habilitado el envío y la revisión automática, y el último error si falló. Si aún no se conecta devuelve connected: false.
     * <p>
     * GET /v1/issuers/{id}/idse
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-connection
     */
    public IdseConnection getConnection(String id, RequestOptions options) {
        return api.request("GET", "/v1/issuers/" + ApiClient.encode(id) + "/idse", null, null, false, IdseConnection.class, options);
    }

    public IdseConnection getConnection(String id) {
        return getConnection(id, null);
    }

    /**
     * Conectar o actualizar el IDSE de un emisor
     * <p>
     * Configura la conexión directa con el IDSE del IMSS para este emisor. Con signer: own usa la e.firma guardada del emisor (POST /v1/issuers/{id}/efirma con keep_for_downloads: true); con signer: representative guarda cifrada la e.firma de una persona física (representante legal). Con test: true prueba la conexión de inmediato y devuelve sus registros patronales. Gratis en pruebas y en producción.
     * <p>
     * POST /v1/issuers/{id}/idse
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/connect-idse
     */
    public IdseConnection connect(String id, ConnectIdseParams params, RequestOptions options) {
        return api.request("POST", "/v1/issuers/" + ApiClient.encode(id) + "/idse", params, null, true, IdseConnection.class, options);
    }

    public IdseConnection connect(String id, ConnectIdseParams params) {
        return connect(id, params, null);
    }

    public IdseConnection connect(String id) {
        return connect(id, null, null);
    }

    /**
     * Desconectar el IDSE de un emisor
     * <p>
     * Elimina la conexión con el IDSE y borra cualquier e.firma de representante legal guardada. Los lotes, constancias y emisiones ya descargados se conservan. Si hay envíos sin confirmar o movimientos esperando resultado de su lote, responde 409 hasta que se resuelvan o se liberen.
     * <p>
     * DELETE /v1/issuers/{id}/idse
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/disconnect-idse
     */
    public Deleted disconnect(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/issuers/" + ApiClient.encode(id) + "/idse", null, null, false, Deleted.class, options);
    }

    public Deleted disconnect(String id) {
        return disconnect(id, null);
    }

    /**
     * Probar la conexión con el IDSE
     * <p>
     * Inicia sesión en el IDSE con la e.firma configurada, lee los registros patronales del patrón y actualiza status y employer_registrations. Gratis. En producción se puede probar como máximo una vez por minuto; en pruebas responde al instante.
     * <p>
     * POST /v1/issuers/{id}/idse/test
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/test-idse-connection
     */
    public IdseConnection testConnection(String id, RequestOptions options) {
        return api.request("POST", "/v1/issuers/" + ApiClient.encode(id) + "/idse/test", null, null, true, IdseConnection.class, options);
    }

    public IdseConnection testConnection(String id) {
        return testConnection(id, null);
    }

    /**
     * Revisar lotes y emisión del IDSE ahora
     * <p>
     * Entra al IDSE ahora mismo para consultar lotes procesados (incluidos los enviados directo en el portal del IMSS), aplicar resultados a los movimientos, descargar constancias PDF/CSV y traer la emisión mensual (EMA) y bimestral (EBA) con confronta en vivo. En producción consume 1 timbre por revisión (se devuelve al instante si el IMSS falla o no responde) y tiene una espera mínima de 10 minutos entre revisiones manuales; los envíos hechos con POST /v1/idse_submissions se concilian solos en segundo plano sin otro timbre. En pruebas es gratis, genera al instante una emisión de ejemplo y emite idse_emision.ready.
     * <p>
     * POST /v1/issuers/{id}/idse/sync
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/sync-idse
     */
    public IdseSync sync(String id, RequestOptions options) {
        return api.request("POST", "/v1/issuers/" + ApiClient.encode(id) + "/idse/sync", null, null, true, IdseSync.class, options);
    }

    public IdseSync sync(String id) {
        return sync(id, null);
    }
}
