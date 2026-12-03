// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.GetSupplierPortalSettingsParams;
import com.fiscalisto.model.SupplierPortalSettings;
import com.fiscalisto.model.UpdateSupplierPortalSettingsParams;

/**
 * Portal de proveedores: client.supplierPortalSettings().
 */
public final class SupplierPortalSettingsService {
    private final ApiClient api;

    SupplierPortalSettingsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver la configuración del portal
     * <p>
     * Si el portal del RFC del emisor está encendido, su mensaje, su correo de contacto y sus reglas (Requisitos y reglas).
     * <p>
     * GET /v1/supplier_portal_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/get-supplier-portal-settings
     */
    public SupplierPortalSettings get(GetSupplierPortalSettingsParams params, RequestOptions options) {
        return api.request("GET", "/v1/supplier_portal_settings", null, params, false, SupplierPortalSettings.class, options);
    }

    public SupplierPortalSettings get(GetSupplierPortalSettingsParams params) {
        return get(params, null);
    }

    public SupplierPortalSettings get() {
        return get(null, null);
    }

    /**
     * Cambiar la configuración del portal
     * <p>
     * Enciende o pausa el portal, cambia su mensaje y sus reglas (solo las que mande; se revisan como en la app) o agrega un conjunto listo de requisitos. Pide que quien creó la llave pueda configurar el portal (proveedores:configurar).
     * <p>
     * POST /v1/supplier_portal_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/update-supplier-portal-settings
     */
    public SupplierPortalSettings update(UpdateSupplierPortalSettingsParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_portal_settings", params, null, true, SupplierPortalSettings.class, options);
    }

    public SupplierPortalSettings update(UpdateSupplierPortalSettingsParams params) {
        return update(params, null);
    }

    public SupplierPortalSettings update() {
        return update(null, null);
    }
}
