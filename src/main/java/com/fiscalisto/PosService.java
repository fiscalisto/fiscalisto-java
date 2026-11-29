// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreatePosGiftCardParams;
import com.fiscalisto.model.CreatePosKdsOrderParams;
import com.fiscalisto.model.CreatePosLoyaltyAccountParams;
import com.fiscalisto.model.GetPosReportParams;
import com.fiscalisto.model.ListPosGiftCardsParams;
import com.fiscalisto.model.ListPosKdsOrdersParams;
import com.fiscalisto.model.ListPosLoyaltyAccountsParams;
import com.fiscalisto.model.ListPosRegistersParams;
import com.fiscalisto.model.ListPosSessionsParams;
import com.fiscalisto.model.PosGiftCard;
import com.fiscalisto.model.PosGiftCardList;
import com.fiscalisto.model.PosKdsOrder;
import com.fiscalisto.model.PosKdsOrderList;
import com.fiscalisto.model.PosLoyaltyAccount;
import com.fiscalisto.model.PosLoyaltyAccountList;
import com.fiscalisto.model.PosRegisterList;
import com.fiscalisto.model.PosReport;
import com.fiscalisto.model.PosSessionList;
import com.fiscalisto.model.ReloadPosGiftCardParams;
import com.fiscalisto.model.UpdatePosKdsOrderParams;

/**
 * Punto de venta: client.pos().
 */
public final class PosService {
    private final ApiClient api;

    PosService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar cajas de Punto de venta
     * <p>
     * Las cajas registradoras configuradas del emisor, con su giro, modo de corte y banderas de KDS y lealtad.
     * <p>
     * GET /v1/pos/registers
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/list-pos-registers
     */
    public PosRegisterList listRegisters(ListPosRegistersParams params, RequestOptions options) {
        return api.request("GET", "/v1/pos/registers", null, params, false, PosRegisterList.class, options);
    }

    public PosRegisterList listRegisters(ListPosRegistersParams params) {
        return listRegisters(params, null);
    }

    public PosRegisterList listRegisters() {
        return listRegisters(null, null);
    }

    /**
     * Listar turnos y cortes de caja
     * <p>
     * Los turnos abiertos y cerrados de las cajas del emisor, con ventas brutas, fondo inicial y diferencias de Corte Z.
     * <p>
     * GET /v1/pos/sessions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/list-pos-sessions
     */
    public PosSessionList listSessions(ListPosSessionsParams params, RequestOptions options) {
        return api.request("GET", "/v1/pos/sessions", null, params, false, PosSessionList.class, options);
    }

    public PosSessionList listSessions(ListPosSessionsParams params) {
        return listSessions(params, null);
    }

    public PosSessionList listSessions() {
        return listSessions(null, null);
    }

    /**
     * Consultar reporte operativo de Punto de venta
     * <p>
     * Resumen de ventas brutas, ventas netas, devoluciones, descuentos, propinas, ticket promedio y alertas antifraude del periodo.
     * <p>
     * GET /v1/pos/reports
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/get-pos-report
     */
    public PosReport getReport(GetPosReportParams params, RequestOptions options) {
        return api.request("GET", "/v1/pos/reports", null, params, false, PosReport.class, options);
    }

    public PosReport getReport(GetPosReportParams params) {
        return getReport(params, null);
    }

    public PosReport getReport() {
        return getReport(null, null);
    }

    /**
     * Listar comandas activas en cocina y barra (KDS)
     * <p>
     * Las comandas pendientes, en preparación o listas en la pantalla de cocina y barra (KDS), filtrables por estación.
     * <p>
     * GET /v1/pos/kds
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/list-pos-kds-orders
     */
    public PosKdsOrderList listKdsOrders(ListPosKdsOrdersParams params, RequestOptions options) {
        return api.request("GET", "/v1/pos/kds", null, params, false, PosKdsOrderList.class, options);
    }

    public PosKdsOrderList listKdsOrders(ListPosKdsOrdersParams params) {
        return listKdsOrders(params, null);
    }

    public PosKdsOrderList listKdsOrders() {
        return listKdsOrders(null, null);
    }

    /**
     * Enviar comanda a la pantalla de cocina o barra (KDS)
     * <p>
     * Crea una nueva comanda en el tablero KDS y clasifica automáticamente cada platillo entre cocina y barra.
     * <p>
     * POST /v1/pos/kds
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/create-pos-kds-order
     */
    public PosKdsOrder createKdsOrder(CreatePosKdsOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/kds", params, null, true, PosKdsOrder.class, options);
    }

    public PosKdsOrder createKdsOrder(CreatePosKdsOrderParams params) {
        return createKdsOrder(params, null);
    }

    /**
     * Actualizar estado o prioridad de una comanda KDS
     * <p>
     * Cambia el estado de la comanda (`pending`, `preparing`, `ready`, `bumped`, `cancelled`), su prioridad o marca un artículo individual.
     * <p>
     * POST /v1/pos/kds/{id}/status
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/update-pos-kds-order
     */
    public PosKdsOrder updateKdsOrder(String id, UpdatePosKdsOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/kds/" + ApiClient.encode(id) + "/status", params, null, true, PosKdsOrder.class, options);
    }

    public PosKdsOrder updateKdsOrder(String id, UpdatePosKdsOrderParams params) {
        return updateKdsOrder(id, params, null);
    }

    public PosKdsOrder updateKdsOrder(String id) {
        return updateKdsOrder(id, null, null);
    }

    /**
     * Listar tarjetas de regalo y monederos
     * <p>
     * Devuelve las tarjetas de regalo recargables (`GC-…`) o monederos de tienda (`SC-…`) del emisor con su saldo e historial.
     * <p>
     * GET /v1/pos/gift_cards
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/list-pos-gift-cards
     */
    public PosGiftCardList listGiftCards(ListPosGiftCardsParams params, RequestOptions options) {
        return api.request("GET", "/v1/pos/gift_cards", null, params, false, PosGiftCardList.class, options);
    }

    public PosGiftCardList listGiftCards(ListPosGiftCardsParams params) {
        return listGiftCards(params, null);
    }

    public PosGiftCardList listGiftCards() {
        return listGiftCards(null, null);
    }

    /**
     * Emitir una tarjeta de regalo recargable
     * <p>
     * Genera una tarjeta de regalo recargable (`GC-XXXXXX`) con saldo inicial e historial inmutable de movimientos.
     * <p>
     * POST /v1/pos/gift_cards
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/create-pos-gift-card
     */
    public PosGiftCard createGiftCard(CreatePosGiftCardParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/gift_cards", params, null, true, PosGiftCard.class, options);
    }

    public PosGiftCard createGiftCard(CreatePosGiftCardParams params) {
        return createGiftCard(params, null);
    }

    /**
     * Recargar saldo a una tarjeta de regalo
     * <p>
     * Suma saldo de forma atómica a una tarjeta de regalo existente (`GC-XXXXXX`) y registra la recarga en su historial.
     * <p>
     * POST /v1/pos/gift_cards/{code}/reload
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/reload-pos-gift-card
     */
    public PosGiftCard reloadGiftCard(String code, ReloadPosGiftCardParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/gift_cards/" + ApiClient.encode(code) + "/reload", params, null, true, PosGiftCard.class, options);
    }

    public PosGiftCard reloadGiftCard(String code, ReloadPosGiftCardParams params) {
        return reloadGiftCard(code, params, null);
    }

    /**
     * Listar cuentas de puntos de lealtad
     * <p>
     * Consulta los clientes frecuentes inscritos al programa de puntos de Punto de venta (`LY-XXXXXX`).
     * <p>
     * GET /v1/pos/loyalty
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/list-pos-loyalty-accounts
     */
    public PosLoyaltyAccountList listLoyaltyAccounts(ListPosLoyaltyAccountsParams params, RequestOptions options) {
        return api.request("GET", "/v1/pos/loyalty", null, params, false, PosLoyaltyAccountList.class, options);
    }

    public PosLoyaltyAccountList listLoyaltyAccounts(ListPosLoyaltyAccountsParams params) {
        return listLoyaltyAccounts(params, null);
    }

    public PosLoyaltyAccountList listLoyaltyAccounts() {
        return listLoyaltyAccounts(null, null);
    }

    /**
     * Inscribir un cliente al programa de lealtad
     * <p>
     * Registra una cuenta de puntos de lealtad (`LY-XXXXXX`) de forma idempotente por correo, teléfono o RFC.
     * <p>
     * POST /v1/pos/loyalty
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/create-pos-loyalty-account
     */
    public PosLoyaltyAccount createLoyaltyAccount(CreatePosLoyaltyAccountParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/loyalty", params, null, true, PosLoyaltyAccount.class, options);
    }

    public PosLoyaltyAccount createLoyaltyAccount(CreatePosLoyaltyAccountParams params) {
        return createLoyaltyAccount(params, null);
    }
}
