// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ClosePosSessionParams;
import com.fiscalisto.model.CreatePosCashMovementParams;
import com.fiscalisto.model.CreatePosGiftCardParams;
import com.fiscalisto.model.CreatePosKdsOrderParams;
import com.fiscalisto.model.CreatePosLoyaltyAccountParams;
import com.fiscalisto.model.CreatePosReturnParams;
import com.fiscalisto.model.CreatePosSaleParams;
import com.fiscalisto.model.GetPosReportParams;
import com.fiscalisto.model.ListPosGiftCardsParams;
import com.fiscalisto.model.ListPosKdsOrdersParams;
import com.fiscalisto.model.ListPosLoyaltyAccountsParams;
import com.fiscalisto.model.ListPosRegistersParams;
import com.fiscalisto.model.ListPosSessionsParams;
import com.fiscalisto.model.OpenPosSessionParams;
import com.fiscalisto.model.PosCashMovement;
import com.fiscalisto.model.PosGiftCard;
import com.fiscalisto.model.PosGiftCardList;
import com.fiscalisto.model.PosKdsOrder;
import com.fiscalisto.model.PosKdsOrderList;
import com.fiscalisto.model.PosLoyaltyAccount;
import com.fiscalisto.model.PosLoyaltyAccountList;
import com.fiscalisto.model.PosRegisterList;
import com.fiscalisto.model.PosReport;
import com.fiscalisto.model.PosReturn;
import com.fiscalisto.model.PosSale;
import com.fiscalisto.model.PosSession;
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
     * Los turnos abiertos y cerrados de las cajas del emisor, con ventas brutas, fondo inicial y diferencias de Corte Z. En una empresa, como los ve en la caja la persona que creó la llave: pide su permiso «Ver tickets de autofactura», y en una caja con corte a ciegas, a quien no es supervisor no le muestra lo esperado ni la diferencia (`null`).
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
     * Abrir un turno de caja
     * <p>
     * Abre el turno de una caja con su fondo inicial, como «Abrir turno» en la caja. La llave cobra como la persona que la creó: necesita su permiso de Punto de venta y su RFC, y si esa persona es un cajero (Configurar caja › Cajeros y PIN), solo en sus cajas; una caja con PIN de cajero obligatorio solo la abre uno de sus cajeros. Su corte muestra quién lo abrió, marcado «vía API».
     * <p>
     * POST /v1/pos/sessions
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/open-pos-session
     */
    public PosSession openSession(OpenPosSessionParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/sessions", params, null, true, PosSession.class, options);
    }

    public PosSession openSession(OpenPosSessionParams params) {
        return openSession(params, null);
    }

    /**
     * Registrar un ingreso o retiro de efectivo
     * <p>
     * Un fondo o ingreso (`in`) o un retiro o sangría (`out`) del cajón en un turno abierto. Cuenta en el efectivo esperado del corte.
     * <p>
     * POST /v1/pos/sessions/{id}/cash_movements
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/create-pos-cash-movement
     */
    public PosCashMovement createCashMovement(String id, CreatePosCashMovementParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/sessions/" + ApiClient.encode(id) + "/cash_movements", params, null, true, PosCashMovement.class, options);
    }

    public PosCashMovement createCashMovement(String id, CreatePosCashMovementParams params) {
        return createCashMovement(id, params, null);
    }

    /**
     * Cobrar una venta
     * <p>
     * Cobra una venta en un turno abierto, como en la caja: los precios, promociones, impuestos y descuentos los calcula Fiscalisto con las reglas de la caja, descuenta existencias del almacén del turno y crea su ticket, que el cliente factura en el portal de autofactura o entra en la factura global. Un descuento o precio que la caja pide autorizar con PIN de supervisor solo lo da una llave de un administrador.
     * <p>
     * POST /v1/pos/sessions/{id}/sales
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/create-pos-sale
     */
    public PosSale createSale(String id, CreatePosSaleParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/sessions/" + ApiClient.encode(id) + "/sales", params, null, true, PosSale.class, options);
    }

    public PosSale createSale(String id, CreatePosSaleParams params) {
        return createSale(id, params, null);
    }

    /**
     * Registrar una devolución
     * <p>
     * Devuelve renglones de una venta en un turno abierto y reembolsa, como «Devolución» en la caja: nunca más de lo que se pagó de esa forma. Si la venta ya se facturó, timbra la nota de crédito, y para eso la persona de la llave necesita el permiso de timbrar.
     * <p>
     * POST /v1/pos/sessions/{id}/returns
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/create-pos-return
     */
    public PosReturn createReturn(String id, CreatePosReturnParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/sessions/" + ApiClient.encode(id) + "/returns", params, null, true, PosReturn.class, options);
    }

    public PosReturn createReturn(String id, CreatePosReturnParams params) {
        return createReturn(id, params, null);
    }

    /**
     * Cerrar un turno (corte de caja)
     * <p>
     * Cierra el turno con el efectivo contado y guarda su Corte Z. El corte y el Historial de cortes muestran quién lo cerró, marcado «vía API». Con corte ciego, quien no es supervisor no ve el efectivo esperado ni la diferencia. Avisa con el webhook pos.shift_closed.
     * <p>
     * POST /v1/pos/sessions/{id}/close
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/punto-de-venta/close-pos-session
     */
    public PosSession closeSession(String id, ClosePosSessionParams params, RequestOptions options) {
        return api.request("POST", "/v1/pos/sessions/" + ApiClient.encode(id) + "/close", params, null, true, PosSession.class, options);
    }

    public PosSession closeSession(String id, ClosePosSessionParams params) {
        return closeSession(id, params, null);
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
