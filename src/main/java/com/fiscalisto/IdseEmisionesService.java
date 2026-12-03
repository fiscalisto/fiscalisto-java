// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.AlignIdseEmisionRegistrationsParams;
import com.fiscalisto.model.IdseEmision;
import com.fiscalisto.model.IdseEmisionAlignment;
import com.fiscalisto.model.ListIdseEmisionesParams;

/**
 * Nómina: client.idseEmisiones().
 */
public final class IdseEmisionesService {
    private final ApiClient api;

    IdseEmisionesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar emisiones mensuales (EMA/EBA)
     * <p>
     * Las emisiones descargadas del IDSE, agrupadas por periodo (AAAA-MM) y sumadas entre todos los registros patronales del emisor, con confronta en vivo contra los empleados actuales (incluyendo créditos Infonavit en bimestres con EBA).
     * <p>
     * GET /v1/idse_emisiones
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/list-idse-emisiones
     */
    public Page<IdseEmision> list(ListIdseEmisionesParams params, RequestOptions options) {
        return api.list("/v1/idse_emisiones", params, IdseEmision.class, options);
    }

    public Page<IdseEmision> list(ListIdseEmisionesParams params) {
        return list(params, null);
    }

    public Page<IdseEmision> list() {
        return list(null, null);
    }

    /** Listar emisiones mensuales (EMA/EBA): todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<IdseEmision> listAutoPaging(ListIdseEmisionesParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<IdseEmision> listAutoPaging(ListIdseEmisionesParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<IdseEmision> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver una emisión del IMSS con confronta
     * <p>
     * Totales EMA y EBA, confronta trabajador por trabajador contra la nómina actual (altas o bajas faltantes, diferencias de SBC, días o créditos Infonavit) y lista de archivos descargables.
     * <p>
     * GET /v1/idse_emisiones/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-emision
     */
    public IdseEmision get(String id, RequestOptions options) {
        return api.request("GET", "/v1/idse_emisiones/" + ApiClient.encode(id), null, null, false, IdseEmision.class, options);
    }

    public IdseEmision get(String id) {
        return get(id, null);
    }

    /**
     * Alinear registros patronales desde la emisión
     * <p>
     * Asigna a cada empleado el registro patronal en el que la emisión guardada (EMA) lo lista, solo cuando aparece en uno solo; agrega a los registros patronales del emisor los que falten. Se salta a quien ya tiene ese registro, aparece en varios o tiene un movimiento IMSS posterior al periodo (un cambio o reingreso más reciente). No genera movimientos para el IDSE. Responde 400 si algún archivo de la emisión no se pudo leer (vuelva a descargarla con POST /v1/issuers/{id}/idse/sync) o si algún id de employees no es un empleado del emisor.
     * <p>
     * POST /v1/idse_emisiones/{id}/align_registrations
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/align-idse-emision-registrations
     */
    public IdseEmisionAlignment alignRegistrations(String id, AlignIdseEmisionRegistrationsParams params, RequestOptions options) {
        return api.request("POST", "/v1/idse_emisiones/" + ApiClient.encode(id) + "/align_registrations", params, null, true, IdseEmisionAlignment.class, options);
    }

    public IdseEmisionAlignment alignRegistrations(String id, AlignIdseEmisionRegistrationsParams params) {
        return alignRegistrations(id, params, null);
    }

    public IdseEmisionAlignment alignRegistrations(String id) {
        return alignRegistrations(id, null, null);
    }

    /**
     * Descargar un archivo de una emisión (EMA/EBA)
     * <p>
     * Descarga uno de los archivos originales de la emisión (PDF de EMA, PDF de EBA o Excel) por el nombre listado en registrations[].files[].name.
     * <p>
     * GET /v1/idse_emisiones/{id}/files/{name}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-emision-file
     */
    public String file(String id, String name, RequestOptions options) {
        return new String(api.bytes("GET", "/v1/idse_emisiones/" + ApiClient.encode(id) + "/files/" + ApiClient.encode(name), null, null, false, options), java.nio.charset.StandardCharsets.UTF_8);
    }

    public String file(String id, String name) {
        return file(id, name, null);
    }
}
