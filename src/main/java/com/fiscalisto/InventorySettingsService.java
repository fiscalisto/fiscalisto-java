// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.GetInventorySettingsParams;
import com.fiscalisto.model.InventorySettings;
import com.fiscalisto.model.UpdateInventorySettingsParams;

/**
 * Inventario: client.inventorySettings().
 */
public final class InventorySettingsService {
    private final ApiClient api;

    InventorySettingsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver la configuración del inventario
     * <p>
     * Como Inventario › Configurar inventario: las funciones encendidas, qué pasa al facturar más de lo que hay, desde cuánto un ajuste espera aprobación, a quién se avisa del stock bajo y el método de valuación del emisor.
     * <p>
     * GET /v1/inventory_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/get-inventory-settings
     */
    public InventorySettings get(GetInventorySettingsParams params, RequestOptions options) {
        return api.request("GET", "/v1/inventory_settings", null, params, false, InventorySettings.class, options);
    }

    public InventorySettings get(GetInventorySettingsParams params) {
        return get(params, null);
    }

    public InventorySettings get() {
        return get(null, null);
    }

    /**
     * Cambiar la configuración del inventario
     * <p>
     * Cambia solo lo que manda. Las funciones y reglas son de toda la empresa: una llave limitada a algunos emisores no las cambia (issuer_not_allowed). Encender una de Inventario avanzado sin ese plan: feature_not_in_plan. valuation_method es del emisor; con movimientos, la ley lo mantiene cinco ejercicios (400 inventory_refused). Los cambios quedan en Ajustes › Cambios.
     * <p>
     * POST /v1/inventory_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/inventario/update-inventory-settings
     */
    public InventorySettings update(UpdateInventorySettingsParams params, RequestOptions options) {
        return api.request("POST", "/v1/inventory_settings", params, null, true, InventorySettings.class, options);
    }

    public InventorySettings update(UpdateInventorySettingsParams params) {
        return update(params, null);
    }

    public InventorySettings update() {
        return update(null, null);
    }
}
