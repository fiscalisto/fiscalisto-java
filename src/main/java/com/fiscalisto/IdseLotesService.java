// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.IdseLote;
import com.fiscalisto.model.ListIdseLotesParams;

/**
 * Nómina: client.idseLotes().
 */
public final class IdseLotesService {
    private final ApiClient api;

    IdseLotesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar lotes del IDSE
     * <p>
     * Todos los lotes registrados en el IDSE del emisor —tanto los enviados por Fiscalisto como los subidos directo en el portal del IMSS—, con sus totales y resultado por movimiento.
     * <p>
     * GET /v1/idse_lotes
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/list-idse-lotes
     */
    public Page<IdseLote> list(ListIdseLotesParams params, RequestOptions options) {
        return api.list("/v1/idse_lotes", params, IdseLote.class, options);
    }

    public Page<IdseLote> list(ListIdseLotesParams params) {
        return list(params, null);
    }

    public Page<IdseLote> list() {
        return list(null, null);
    }

    /** Listar lotes del IDSE: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<IdseLote> listAutoPaging(ListIdseLotesParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<IdseLote> listAutoPaging(ListIdseLotesParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<IdseLote> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver un lote del IDSE
     * <p>
     * Un lote del IDSE con el resultado renglón por renglón (aceptado o rechazado con código y motivo del IMSS) y disponibilidad de sus constancias PDF y CSV.
     * <p>
     * GET /v1/idse_lotes/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-lote
     */
    public IdseLote get(String id, RequestOptions options) {
        return api.request("GET", "/v1/idse_lotes/" + ApiClient.encode(id), null, null, false, IdseLote.class, options);
    }

    public IdseLote get(String id) {
        return get(id, null);
    }

    /**
     * Descargar constancia PDF de un lote
     * <p>
     * La constancia de presentación en PDF entregada por el IMSS cuando procesa el lote.
     * <p>
     * GET /v1/idse_lotes/{id}/pdf
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-lote-pdf
     */
    public byte[] pdf(String id, RequestOptions options) {
        return api.bytes("GET", "/v1/idse_lotes/" + ApiClient.encode(id) + "/pdf", null, null, false, options);
    }

    public byte[] pdf(String id) {
        return pdf(id, null);
    }

    /**
     * Descargar constancia CSV de un lote
     * <p>
     * La constancia de presentación en CSV entregada por el IMSS cuando procesa el lote.
     * <p>
     * GET /v1/idse_lotes/{id}/csv
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/nomina/get-idse-lote-csv
     */
    public String csv(String id, RequestOptions options) {
        return new String(api.bytes("GET", "/v1/idse_lotes/" + ApiClient.encode(id) + "/csv", null, null, false, options), java.nio.charset.StandardCharsets.UTF_8);
    }

    public String csv(String id) {
        return csv(id, null);
    }
}
