// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreatePurchaseOrderPaymentParams;
import com.fiscalisto.model.ListPurchaseOrderPaymentsParams;
import com.fiscalisto.model.PurchaseOrderPayment;
import com.fiscalisto.model.PurchaseOrderPaymentList;
import com.fiscalisto.model.VoidPurchaseOrderPaymentParams;

/**
 * Órdenes de compra: client.purchaseOrderPayments().
 */
public final class PurchaseOrderPaymentsService {
    private final ApiClient api;

    PurchaseOrderPaymentsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Registrar un pago de una orden
     * <p>
     * Un pago al proveedor contra la orden: los parciales se suman en amount_paid y payment_status. Solo en los estados de orden que Configurar compras › Pagos acepta, sin pasar de lo que falta (salvo que la empresa lo permita). No mueve dinero: para pagar por SPEI use Pagos a proveedores.
     * <p>
     * POST /v1/purchase_orders/{id}/payments
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/create-purchase-order-payment
     */
    public PurchaseOrderPayment create(String id, CreatePurchaseOrderPaymentParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/payments", params, null, true, PurchaseOrderPayment.class, options);
    }

    public PurchaseOrderPayment create(String id, CreatePurchaseOrderPaymentParams params) {
        return create(id, params, null);
    }

    /**
     * Listar los pagos de una orden
     * <p>
     * Todos los pagos registrados en la orden, también los anulados, el más reciente primero.
     * <p>
     * GET /v1/purchase_orders/{id}/payments
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/list-purchase-order-payments
     */
    public PurchaseOrderPaymentList list(String id, ListPurchaseOrderPaymentsParams params, RequestOptions options) {
        return api.request("GET", "/v1/purchase_orders/" + ApiClient.encode(id) + "/payments", null, params, false, PurchaseOrderPaymentList.class, options);
    }

    public PurchaseOrderPaymentList list(String id, ListPurchaseOrderPaymentsParams params) {
        return list(id, params, null);
    }

    public PurchaseOrderPaymentList list(String id) {
        return list(id, null, null);
    }

    /**
     * Anular un pago de una orden
     * <p>
     * Un pago registrado por error deja de contar (status voided) y se queda en el historial con su motivo.
     * <p>
     * POST /v1/purchase_orders/{id}/payments/{payment}/void
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/ordenes-de-compra/void-purchase-order-payment
     */
    public PurchaseOrderPayment cancel(String id, String payment, VoidPurchaseOrderPaymentParams params, RequestOptions options) {
        return api.request("POST", "/v1/purchase_orders/" + ApiClient.encode(id) + "/payments/" + ApiClient.encode(payment) + "/void", params, null, true, PurchaseOrderPayment.class, options);
    }

    public PurchaseOrderPayment cancel(String id, String payment, VoidPurchaseOrderPaymentParams params) {
        return cancel(id, payment, params, null);
    }
}
