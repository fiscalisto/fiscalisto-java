// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CollectionSettings;
import com.fiscalisto.model.GetCollectionSettingsParams;
import com.fiscalisto.model.UpdateCollectionSettingsParams;

/**
 * Cuentas por cobrar: client.collectionSettings().
 */
public final class CollectionSettingsService {
    private final ApiClient api;

    CollectionSettingsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver la cobranza automática
     * <p>
     * Como Ajustes › Cobranza automática en la app: si manda recordatorios de pago a sus clientes, sus días de crédito, los avisos (días antes o después del vencimiento) y las opciones del correo. Vale para toda la empresa: cualquiera de sus emisores lee la misma.
     * <p>
     * GET /v1/collection_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/get-collection-settings
     */
    public CollectionSettings get(GetCollectionSettingsParams params, RequestOptions options) {
        return api.request("GET", "/v1/collection_settings", null, params, false, CollectionSettings.class, options);
    }

    public CollectionSettings get(GetCollectionSettingsParams params) {
        return get(params, null);
    }

    public CollectionSettings get() {
        return get(null, null);
    }

    /**
     * Cambiar la cobranza automática
     * <p>
     * Enciende o apaga los recordatorios y cambia sus días de crédito, avisos y opciones. Lo que no mande se queda como está. Es de toda la empresa: en una empresa, lo cambia la persona que creó la llave si puede enviar facturas (facturar:enviar) y trabaja con todos sus RFC, con una llave de todos sus emisores. Antes de encenderla, vea a quién le escribiría con GET /v1/collection_reminders.
     * <p>
     * POST /v1/collection_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/update-collection-settings
     */
    public CollectionSettings update(UpdateCollectionSettingsParams params, RequestOptions options) {
        return api.request("POST", "/v1/collection_settings", params, null, true, CollectionSettings.class, options);
    }

    public CollectionSettings update(UpdateCollectionSettingsParams params) {
        return update(params, null);
    }

    public CollectionSettings update() {
        return update(null, null);
    }
}
