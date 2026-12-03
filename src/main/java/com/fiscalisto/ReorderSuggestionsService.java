// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ListReorderSuggestionsParams;
import com.fiscalisto.model.ReorderSuggestionList;

/**
 * Inventario: client.reorderSuggestions().
 */
public final class ReorderSuggestionsService {
    private final ApiClient api;

    ReorderSuggestionsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar lo que hay que surtir
     * <p>
     * Como «Por surtir»: los productos bajo su mínimo en cada almacén, sin contar lo que ya viene en órdenes de compra abiertas, con cuánto pedir y a qué proveedor. Hasta 500, en una página.
     * <p>
     * GET /v1/reorder_suggestions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/list-reorder-suggestions
     */
    public ReorderSuggestionList list(ListReorderSuggestionsParams params, RequestOptions options) {
        return api.request("GET", "/v1/reorder_suggestions", null, params, false, ReorderSuggestionList.class, options);
    }

    public ReorderSuggestionList list(ListReorderSuggestionsParams params) {
        return list(params, null);
    }

    public ReorderSuggestionList list() {
        return list(null, null);
    }
}
