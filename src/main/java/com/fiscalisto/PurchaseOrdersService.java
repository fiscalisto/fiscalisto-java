// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.ApprovePurchaseOrderParams;
import com.fiscalisto.model.BulkPurchaseOrdersParams;
import com.fiscalisto.model.CancelPurchaseOrderParams;
import com.fiscalisto.model.ClosePurchaseOrderParams;
import com.fiscalisto.model.CommentPurchaseOrderParams;
import com.fiscalisto.model.CreatePurchaseOrderParams;
import com.fiscalisto.model.LinkPurchaseOrderInvoiceParams;
import com.fiscalisto.model.ListPurchaseOrderHistoryParams;
import com.fiscalisto.model.ListPurchaseOrdersParams;
import com.fiscalisto.model.PurchaseOrder;
import com.fiscalisto.model.PurchaseOrderBulkResult;
import com.fiscalisto.model.PurchaseOrderDifferenceList;
import com.fiscalisto.model.PurchaseOrderHistoryEntry;
import com.fiscalisto.model.PurchaseOrderInvoiceList;
import com.fiscalisto.model.PurchaseOrderLinkableInvoiceList;
import com.fiscalisto.model.PurchaseOrderPaymentPlan;
import com.fiscalisto.model.PurchaseOrderProjects;
import com.fiscalisto.model.ReceivePurchaseOrderParams;
import com.fiscalisto.model.RejectPurchaseOrderParams;
import com.fiscalisto.model.SendPurchaseOrderParams;
import com.fiscalisto.model.SetPurchaseOrderPaymentPlanParams;
import com.fiscalisto.model.SetPurchaseOrderProjectsParams;
import com.fiscalisto.model.UpdatePurchaseOrderParams;

/**
 * Órdenes de compra: client.purchaseOrders().
 */
public final class PurchaseOrdersService {
    private final ApiClient api;

    PurchaseOrdersService(ApiClient api) {
        this.api = api;
    }

    /**
     * Enviar, cancelar o etiquetar varias
     * <p>
     * Como elegir varias en la lista de la app: cada una va por su lado, y las que no se pueden (esperan aprobación, no tienen correo, ya llegó algo) vuelven en skipped con su motivo. Al cancelar con aviso, a cada proveedor le llega un solo correo con todas sus órdenes.
     * <p>
     * POST /v1/purchase_orders/bulk
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/bulk-purchase-orders
     */
    public PurchaseOrderBulkResult bulk(BulkPurchaseOrdersParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/bulk", params, null, true, PurchaseOrderBulkResult.class, options);
    }

    public PurchaseOrderBulkResult bulk(BulkPurchaseOrdersParams params) {
        return bulk(params, null);
    }

    /**
     * Crear una orden de compra
     * <p>
     * Una orden en borrador (status draft) para un proveedor (por su RFC), con lo que se le pide: cada producto de su catálogo con cantidad y precio antes de impuestos. Sin iva_rate ni IEPS, cada línea toma los de su producto; sin retenciones, las del proveedor. Si pasa del monto de las reglas de Configurar compras, o un precio sube más de lo permitido, necesita aprobación antes de enviarse (approval). En un emisor de la API, enciende Órdenes de compra si estaban apagadas; en una empresa se encienden en Compras › Configurar compras (si no, 400 inventory_refused). No la envía: POST /v1/purchase_orders/{id}/send.
     * <p>
     * POST /v1/purchase_orders
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-purchase-order
     */
    public PurchaseOrder create(CreatePurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder create(CreatePurchaseOrderParams params) {
        return create(params, null);
    }

    /**
     * Listar órdenes de compra
     * <p>
     * Las órdenes del emisor, las más recientes primero.
     * <p>
     * GET /v1/purchase_orders
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-orders
     */
    public Page<PurchaseOrder> list(ListPurchaseOrdersParams params, RequestOptions options) {
        return api.list("/v1/purchase_orders", params, PurchaseOrder.class, options);
    }

    public Page<PurchaseOrder> list(ListPurchaseOrdersParams params) {
        return list(params, null);
    }

    public Page<PurchaseOrder> list() {
        return list(null, null);
    }

    /** Listar órdenes de compra: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<PurchaseOrder> listAutoPaging(ListPurchaseOrdersParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<PurchaseOrder> listAutoPaging(ListPurchaseOrdersParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<PurchaseOrder> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver una orden de compra
     * <p>
     * Una orden con sus líneas: lo pedido, lo que confirmó el proveedor, lo que llegó y lo que facturó.
     * <p>
     * GET /v1/purchase_orders/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-purchase-order
     */
    public PurchaseOrder get(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id), null, null, false, PurchaseOrder.class, options);
    }

    public PurchaseOrder get(String id) {
        return get(id, null);
    }

    /**
     * Cambiar una orden de compra
     * <p>
     * Guarda una nueva versión, aunque ya se haya enviado o recibido en parte: lo que no mande se queda como está, y lines (si las manda) reemplaza todas sus líneas (cada producto conserva su línea y lo que llegó de ella). Si ya llegó o se facturó algo, el proveedor, el almacén y la moneda no cambian y ninguna línea baja de lo recibido. Si el total sube de lo aprobado o un precio sube, vuelve a pedir aprobación. Una ya enviada pide change_reason si la empresa lo exige, y el proveedor ve la versión anterior hasta reenviarla.
     * <p>
     * POST /v1/purchase_orders/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/update-purchase-order
     */
    public PurchaseOrder update(String id, UpdatePurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id), params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder update(String id, UpdatePurchaseOrderParams params) {
        return update(id, params, null);
    }

    public PurchaseOrder update(String id) {
        return update(id, null, null);
    }

    /**
     * Pedir la aprobación
     * <p>
     * La orden pasa a esperar aprobación (approval pending), con los pasos de Configurar compras › «Pasos de aprobación»: a quienes aprueban les llega el aviso. Una cerrada o cancelada: 400 inventory_refused.
     * <p>
     * POST /v1/purchase_orders/{id}/request_approval
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/request-purchase-order-approval
     */
    public PurchaseOrder requestApproval(String id, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/request_approval", null, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder requestApproval(String id) {
        return requestApproval(id, null);
    }

    /**
     * Aprobar una orden de compra
     * <p>
     * Aprueba el paso que espera; con el último, approval queda approved y ya se puede enviar. Como en la app, nadie aprueba una orden que hizo o cambió (tampoco la llave que la hizo), y un paso que nombra personas lo aprueban ellas. Una que no espera aprobación: 400 inventory_refused.
     * <p>
     * POST /v1/purchase_orders/{id}/approve
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/approve-purchase-order
     */
    public PurchaseOrder approve(String id, ApprovePurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/approve", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder approve(String id, ApprovePurchaseOrderParams params) {
        return approve(id, params, null);
    }

    public PurchaseOrder approve(String id) {
        return approve(id, null, null);
    }

    /**
     * Rechazar una orden de compra
     * <p>
     * La regresa a quien la hizo (approval rejected) con note, que es obligatoria. Para volver a pedirla, cámbiela y pida la aprobación otra vez.
     * <p>
     * POST /v1/purchase_orders/{id}/reject
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/reject-purchase-order
     */
    public PurchaseOrder reject(String id, RejectPurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/reject", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder reject(String id, RejectPurchaseOrderParams params) {
        return reject(id, params, null);
    }

    public PurchaseOrder reject(String id) {
        return reject(id, null, null);
    }

    /**
     * Enviar una orden de compra
     * <p>
     * Manda al proveedor un correo con su PDF y un enlace donde la confirma o propone cambios (status sent). Por omisión, a su correo en la orden y a sus contactos que reciben órdenes. Una que espera aprobación: 400 inventory_refused. En pruebas solo se envía a las personas de su empresa.
     * <p>
     * POST /v1/purchase_orders/{id}/send
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/send-purchase-order
     */
    public PurchaseOrder send(String id, SendPurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/send", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder send(String id, SendPurchaseOrderParams params) {
        return send(id, params, null);
    }

    public PurchaseOrder send(String id) {
        return send(id, null, null);
    }

    /**
     * Cerrar una orden de compra
     * <p>
     * Lo que falta ya no llegará: se cierra con lo recibido (status closed), o se cancela si no llegó nada. Una sin nada pendiente: 400 inventory_refused.
     * <p>
     * POST /v1/purchase_orders/{id}/close
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/close-purchase-order
     */
    public PurchaseOrder close(String id, ClosePurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/close", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder close(String id, ClosePurchaseOrderParams params) {
        return close(id, params, null);
    }

    public PurchaseOrder close(String id) {
        return close(id, null, null);
    }

    /**
     * Cancelar una orden de compra
     * <p>
     * Una a la que no ha llegado nada (status canceled). Si ya se envió, pide reason cuando la empresa lo exige, y al proveedor se le avisa por correo según Configurar compras (con «Preguntar cada vez», solo con notify_supplier). Si ya llegó algo: use close.
     * <p>
     * POST /v1/purchase_orders/{id}/cancel
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/cancel-purchase-order
     */
    public PurchaseOrder cancel(String id, CancelPurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/cancel", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder cancel(String id, CancelPurchaseOrderParams params) {
        return cancel(id, params, null);
    }

    public PurchaseOrder cancel(String id) {
        return cancel(id, null, null);
    }

    /**
     * Reabrir una orden de compra
     * <p>
     * Una cerrada o cancelada vuelve a esperar lo que le falta (sent o partially_received), o a borrador si nunca se envió.
     * <p>
     * POST /v1/purchase_orders/{id}/reopen
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/reopen-purchase-order
     */
    public PurchaseOrder reopen(String id, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/reopen", null, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder reopen(String id) {
        return reopen(id, null);
    }

    /**
     * Aceptar los cambios del proveedor
     * <p>
     * Lo que el proveedor propuso en su página (supplier_response changes: cantidades, fechas, precios) se vuelve la orden.
     * <p>
     * POST /v1/purchase_orders/{id}/accept_changes
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/accept-purchase-order-changes
     */
    public PurchaseOrder acceptChanges(String id, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/accept_changes", null, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder acceptChanges(String id) {
        return acceptChanges(id, null);
    }

    /**
     * Comentar una orden de compra
     * <p>
     * Un comentario para su equipo en el historial de la orden (el proveedor no lo ve).
     * <p>
     * POST /v1/purchase_orders/{id}/comments
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/comment-purchase-order
     */
    public PurchaseOrderHistoryEntry comment(String id, CommentPurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/comments", params, null, true, PurchaseOrderHistoryEntry.class, options);
    }

    public PurchaseOrderHistoryEntry comment(String id, CommentPurchaseOrderParams params) {
        return comment(id, params, null);
    }

    /**
     * Ver el historial de una orden de compra
     * <p>
     * Todo lo que pasó con la orden y sus comentarios, lo más reciente primero.
     * <p>
     * GET /v1/purchase_orders/{id}/history
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-order-history
     */
    public Page<PurchaseOrderHistoryEntry> history(String id, ListPurchaseOrderHistoryParams params, RequestOptions options) {
        return api.list("/v1/purchase_orders/" + ApiClient.encode(id) + "/history", params, PurchaseOrderHistoryEntry.class, options);
    }

    public Page<PurchaseOrderHistoryEntry> history(String id, ListPurchaseOrderHistoryParams params) {
        return history(id, params, null);
    }

    public Page<PurchaseOrderHistoryEntry> history(String id) {
        return history(id, null, null);
    }

    /** Ver el historial de una orden de compra: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<PurchaseOrderHistoryEntry> historyAutoPaging(String id, ListPurchaseOrderHistoryParams params, RequestOptions options) {
        return history(id, params, options).autoPagingIterable();
    }

    public Iterable<PurchaseOrderHistoryEntry> historyAutoPaging(String id, ListPurchaseOrderHistoryParams params) {
        return historyAutoPaging(id, params, null);
    }

    public Iterable<PurchaseOrderHistoryEntry> historyAutoPaging() {
        return historyAutoPaging(null, null);
    }

    /**
     * Recibir una orden de compra
     * <p>
     * Lo que llegó de cada línea, sin su factura: entra al almacén de la orden a su precio (y su lote o series, si el producto los lleva), y la orden queda partially_received o received. Cuando llegue la factura del proveedor con las descargas del SAT o el buzón, se liga sola y se compara con la orden. Una que espera aprobación: 400 inventory_refused.
     * <p>
     * POST /v1/purchase_orders/{id}/receive
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/receive-purchase-order
     */
    public PurchaseOrder receive(String id, ReceivePurchaseOrderParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/receive", params, null, true, PurchaseOrder.class, options);
    }

    public PurchaseOrder receive(String id, ReceivePurchaseOrderParams params) {
        return receive(id, params, null);
    }

    /**
     * Ver el plan de pagos de una orden
     * <p>
     * En cuántas partes factura el proveedor la orden y cuándo se paga cada una, con lo facturado de cada parte y los CFDI de la orden (y lo que les falta según el SAT). Sin plan, steps es []. Necesita el permiso de costos (inventario:costos).
     * <p>
     * GET /v1/purchase_orders/{id}/payment_plan
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-purchase-order-payment-plan
     */
    public PurchaseOrderPaymentPlan getPaymentPlan(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id) + "/payment_plan", null, null, false, PurchaseOrderPaymentPlan.class, options);
    }

    public PurchaseOrderPaymentPlan getPaymentPlan(String id) {
        return getPaymentPlan(id, null);
    }

    /**
     * Poner el plan de pagos de una orden
     * <p>
     * Reemplaza el plan de pagos de la orden: steps (deben sumar el total, o terminar con share rest) o template (un plan listo o de la empresa). Un anticipo se paga antes de la entrega. Queda en el historial; for_supplier lo deja como el plan de sus próximas órdenes con ese proveedor.
     * <p>
     * POST /v1/purchase_orders/{id}/payment_plan
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/set-purchase-order-payment-plan
     */
    public PurchaseOrderPaymentPlan setPaymentPlan(String id, SetPurchaseOrderPaymentPlanParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/payment_plan", params, null, true, PurchaseOrderPaymentPlan.class, options);
    }

    public PurchaseOrderPaymentPlan setPaymentPlan(String id, SetPurchaseOrderPaymentPlanParams params) {
        return setPaymentPlan(id, params, null);
    }

    public PurchaseOrderPaymentPlan setPaymentPlan(String id) {
        return setPaymentPlan(id, null, null);
    }

    /**
     * Quitar el plan de pagos de una orden
     * <p>
     * La orden se factura y se paga conforme llega (las fechas de pago del Portal de proveedores).
     * <p>
     * DELETE /v1/purchase_orders/{id}/payment_plan
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/delete-purchase-order-payment-plan
     */
    public PurchaseOrderPaymentPlan deletePaymentPlan(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/purchase_orders/" + ApiClient.encode(id) + "/payment_plan", null, null, false, PurchaseOrderPaymentPlan.class, options);
    }

    public PurchaseOrderPaymentPlan deletePaymentPlan(String id) {
        return deletePaymentPlan(id, null);
    }

    /**
     * Listar los CFDI de una orden
     * <p>
     * Las facturas recibidas de la orden: las de sus recepciones, las del Portal de proveedores, las que encontró Fiscalisto (anticipos, aplicaciones, servicios con el folio de la orden) y las vinculadas a mano, con sus notas de crédito y aplicaciones.
     * <p>
     * GET /v1/purchase_orders/{id}/invoices
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-order-invoices
     */
    public PurchaseOrderInvoiceList listInvoices(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id) + "/invoices", null, null, false, PurchaseOrderInvoiceList.class, options);
    }

    public PurchaseOrderInvoiceList listInvoices(String id) {
        return listInvoices(id, null);
    }

    /**
     * Vincular una factura a una orden
     * <p>
     * Como «Vincular factura»: una factura recibida del proveedor de la orden a su RFC que no llegó por su recepción ni por el portal (un CFDI de anticipo, una aplicación, la de un servicio). Una que ya es de otra orden, 400 inventory_refused. Contesta los CFDI de la orden.
     * <p>
     * POST /v1/purchase_orders/{id}/invoices
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/link-purchase-order-invoice
     */
    public PurchaseOrderInvoiceList linkInvoice(String id, LinkPurchaseOrderInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/invoices", params, null, true, PurchaseOrderInvoiceList.class, options);
    }

    public PurchaseOrderInvoiceList linkInvoice(String id, LinkPurchaseOrderInvoiceParams params) {
        return linkInvoice(id, params, null);
    }

    /**
     * Desvincular una factura de una orden
     * <p>
     * Solo las vinculadas (a mano o por Fiscalisto): las de una recepción o del portal se quitan desde ahí (400 inventory_refused). Contesta los CFDI de la orden.
     * <p>
     * DELETE /v1/purchase_orders/{id}/invoices/{uuid}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/unlink-purchase-order-invoice
     */
    public PurchaseOrderInvoiceList unlinkInvoice(String id, String uuid, RequestOptions options) {
        return api.request("DELETE", "/v1/purchase_orders/" + ApiClient.encode(id) + "/invoices/" + ApiClient.encode(uuid), null, null, false, PurchaseOrderInvoiceList.class, options);
    }

    public PurchaseOrderInvoiceList unlinkInvoice(String id, String uuid) {
        return unlinkInvoice(id, uuid, null);
    }

    /**
     * Listar las facturas que se pueden vincular
     * <p>
     * Las facturas recibidas del proveedor de la orden (I o E, desde 90 días antes de la orden) que aún no son suyas; other_purchase_order dice si ya son de otra.
     * <p>
     * GET /v1/purchase_orders/{id}/linkable_invoices
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-order-linkable-invoices
     */
    public PurchaseOrderLinkableInvoiceList listLinkableInvoices(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id) + "/linkable_invoices", null, null, false, PurchaseOrderLinkableInvoiceList.class, options);
    }

    public PurchaseOrderLinkableInvoiceList listLinkableInvoices(String id) {
        return listLinkableInvoices(id, null);
    }

    /**
     * Listar las diferencias con el proveedor
     * <p>
     * Las diferencias abiertas de las facturas del proveedor con la orden (precio, cantidad, no recibido…): se retienen de su pago. Se resuelven en la factura: POST /v1/supplier_invoices/{id}/accept_differences, o con su nota de crédito.
     * <p>
     * GET /v1/purchase_orders/{id}/differences
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-order-differences
     */
    public PurchaseOrderDifferenceList listDifferences(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id) + "/differences", null, null, false, PurchaseOrderDifferenceList.class, options);
    }

    public PurchaseOrderDifferenceList listDifferences(String id) {
        return listDifferences(id, null);
    }

    /**
     * Ver a qué proyectos va una orden
     * <p>
     * El proyecto de la orden, las partes de sus líneas que van a otros, y cuánto de ella es de cada uno.
     * <p>
     * GET /v1/purchase_orders/{id}/projects
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/get-purchase-order-projects
     */
    public PurchaseOrderProjects getProjects(String id, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id) + "/projects", null, null, false, PurchaseOrderProjects.class, options);
    }

    public PurchaseOrderProjects getProjects(String id) {
        return getProjects(id, null);
    }

    /**
     * Repartir una orden entre proyectos
     * <p>
     * Reemplaza el reparto: project para toda la orden (o lo que lines no reparta; null ninguno) y lines para partes de líneas, cada una con su cantidad o lo que quede.
     * <p>
     * POST /v1/purchase_orders/{id}/projects
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/set-purchase-order-projects
     */
    public PurchaseOrderProjects setProjects(String id, SetPurchaseOrderProjectsParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/projects", params, null, true, PurchaseOrderProjects.class, options);
    }

    public PurchaseOrderProjects setProjects(String id, SetPurchaseOrderProjectsParams params) {
        return setProjects(id, params, null);
    }

    public PurchaseOrderProjects setProjects(String id) {
        return setProjects(id, null, null);
    }
}
