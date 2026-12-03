// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.GetOnlinePaymentSettingsParams;
import com.fiscalisto.model.OnlinePaymentSettings;
import com.fiscalisto.model.UpdateOnlinePaymentSettingsParams;

/**
 * Cuentas por cobrar: client.onlinePaymentSettings().
 */
public final class OnlinePaymentSettingsService {
    private final ApiClient api;

    OnlinePaymentSettingsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver los cobros en línea
     * <p>
     * Como Ajustes › Cobros en línea en la app, del RFC del emisor: si tiene Stripe y Mercado Pago conectados y encendidos, y sus reglas (en qué canales, montos, monedas, métodos de pago, series y desde qué atraso aparece «Pagar en línea»). Conectar o encender un procesador se hace en la app.
     * <p>
     * GET /v1/online_payment_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/get-online-payment-settings
     */
    public OnlinePaymentSettings get(GetOnlinePaymentSettingsParams params, RequestOptions options) {
        return api.request("GET", "/v1/online_payment_settings", null, params, false, OnlinePaymentSettings.class, options);
    }

    public OnlinePaymentSettings get(GetOnlinePaymentSettingsParams params) {
        return get(params, null);
    }

    public OnlinePaymentSettings get() {
        return get(null, null);
    }

    /**
     * Cambiar las reglas de cobros en línea
     * <p>
     * Cambia las reglas de «Pagar en línea» del RFC del emisor y si el PDF trae el enlace de pago. Solo lo que mande cambia. No conecta, enciende ni desconecta procesadores: eso pide la segunda verificación de la persona, en la app. En una empresa, lo hace la persona que creó la llave si administra las cuentas (empresa:cuentas) y trabaja con ese RFC.
     * <p>
     * POST /v1/online_payment_settings
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/update-online-payment-settings
     */
    public OnlinePaymentSettings update(UpdateOnlinePaymentSettingsParams params, RequestOptions options) {
        return api.request("POST", "/v1/online_payment_settings", params, null, true, OnlinePaymentSettings.class, options);
    }

    public OnlinePaymentSettings update(UpdateOnlinePaymentSettingsParams params) {
        return update(params, null);
    }

    public OnlinePaymentSettings update() {
        return update(null, null);
    }
}
