// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.AcceptSupplierInvoiceDifferencesParams;
import com.fiscalisto.model.ApproveSupplierInvoiceParams;
import com.fiscalisto.model.Contrarecibo;
import com.fiscalisto.model.DecideSupplierInvoiceEarlyPaymentParams;
import com.fiscalisto.model.ListSupplierInvoicesParams;
import com.fiscalisto.model.MarkSupplierInvoicePaidParams;
import com.fiscalisto.model.MessageSupplierInvoiceParams;
import com.fiscalisto.model.RejectSupplierInvoiceParams;
import com.fiscalisto.model.ReopenSupplierInvoiceDifferencesParams;
import com.fiscalisto.model.ScheduleSupplierInvoiceParams;
import com.fiscalisto.model.SupplierInvoice;
import com.fiscalisto.model.SupplierInvoiceDifferences;

/**
 * Portal de proveedores: client.supplierInvoices().
 */
public final class SupplierInvoicesService {
    private final ApiClient api;

    SupplierInvoicesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar facturas de proveedores
     * <p>
     * Las facturas que mandaron sus proveedores por el portal, las más recientes primero. Para llevar a su ERP lo aprobado: status=approved, o escuche supplier_invoice.approved.
     * <p>
     * GET /v1/supplier_invoices
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/list-supplier-invoices
     */
    public Page<SupplierInvoice> list(ListSupplierInvoicesParams params, RequestOptions options) {
        return api.list("/v1/supplier_invoices", params, SupplierInvoice.class, options);
    }

    public Page<SupplierInvoice> list(ListSupplierInvoicesParams params) {
        return list(params, null);
    }

    public Page<SupplierInvoice> list() {
        return list(null, null);
    }

    /** Listar facturas de proveedores: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<SupplierInvoice> listAutoPaging(ListSupplierInvoicesParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<SupplierInvoice> listAutoPaging(ListSupplierInvoicesParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<SupplierInvoice> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Ver una factura de proveedor
     * <p>
     * Con su estado, su orden de compra, su contrarecibo y sus fechas de pago. Su XML y su PDF: GET /v1/sat_invoices/{sat_invoice}/xml y /pdf.
     * <p>
     * GET /v1/supplier_invoices/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/get-supplier-invoice
     */
    public SupplierInvoice get(String id, RequestOptions options) {
        return api.request("GET", "/v1/supplier_invoices/" + ApiClient.encode(id), null, null, false, SupplierInvoice.class, options);
    }

    public SupplierInvoice get(String id) {
        return get(id, null);
    }

    /**
     * Programar el pago de una factura de proveedor
     * <p>
     * El día en que la pagará, como «Programar pago» en la app: el proveedor lo ve en su portal y llega supplier_invoice.scheduled. Solo una aprobada o ya programada; si el SAT la reporta cancelada, 400 supplier_invoice_invalid.
     * <p>
     * POST /v1/supplier_invoices/{id}/schedule
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/schedule-supplier-invoice
     */
    public SupplierInvoice schedule(String id, ScheduleSupplierInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/schedule", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice schedule(String id, ScheduleSupplierInvoiceParams params) {
        return schedule(id, params, null);
    }

    /**
     * Marcar pagada una factura de proveedor
     * <p>
     * El pago que hizo su ERP o su banco, como «Marcar pagada» en la app: el proveedor lo ve, y si es PPD le pedimos su complemento de pago. Llega supplier_invoice.paid.
     * <p>
     * POST /v1/supplier_invoices/{id}/mark_paid
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/mark-supplier-invoice-paid
     */
    public SupplierInvoice markPaid(String id, MarkSupplierInvoicePaidParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/mark_paid", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice markPaid(String id, MarkSupplierInvoicePaidParams params) {
        return markPaid(id, params, null);
    }

    /**
     * Aprobar una factura de proveedor
     * <p>
     * Como «Aprobar» en la app: le da su contrarecibo y la fecha en que vence su pago (o due_on), y llega supplier_invoice.approved. Con pasos de aprobación aprueba el paso que espera y pasa al siguiente; la llave solo aprueba un paso que no nombra a nadie (uno con personas contesta 403 approval_not_allowed y lo aprueban ellas en la app), nunca todos de una vez. Una que no se puede aprobar (rechazada, cancelada en el SAT) contesta 400 supplier_invoice_invalid.
     * <p>
     * POST /v1/supplier_invoices/{id}/approve
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/approve-supplier-invoice
     */
    public SupplierInvoice approve(String id, ApproveSupplierInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/approve", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice approve(String id, ApproveSupplierInvoiceParams params) {
        return approve(id, params, null);
    }

    public SupplierInvoice approve(String id) {
        return approve(id, null, null);
    }

    /**
     * Rechazar una factura de proveedor
     * <p>
     * Como «Rechazar» en la app: el proveedor ve el motivo en su portal y le llega por correo; llega supplier_invoice.rejected.
     * <p>
     * POST /v1/supplier_invoices/{id}/reject
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/reject-supplier-invoice
     */
    public SupplierInvoice reject(String id, RejectSupplierInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/reject", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice reject(String id, RejectSupplierInvoiceParams params) {
        return reject(id, params, null);
    }

    /**
     * Regresar una factura de proveedor a revisión
     * <p>
     * Una aprobada, programada o rechazada vuelve a por revisar; una a medio aprobar regresa su último paso aprobado. Una pagada no se regresa.
     * <p>
     * POST /v1/supplier_invoices/{id}/reopen
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/reopen-supplier-invoice
     */
    public SupplierInvoice reopen(String id, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/reopen", null, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice reopen(String id) {
        return reopen(id, null);
    }

    /**
     * Escribirle al proveedor sobre una factura
     * <p>
     * Un mensaje que le llega por correo y queda en el historial de la factura, como el que se escribe en la app.
     * <p>
     * POST /v1/supplier_invoices/{id}/messages
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/message-supplier-invoice
     */
    public SupplierInvoice message(String id, MessageSupplierInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/messages", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice message(String id, MessageSupplierInvoiceParams params) {
        return message(id, params, null);
    }

    /**
     * Responder un pronto pago
     * <p>
     * El proveedor pidió cobrar antes con un descuento: accept true la programa ese día por lo que queda tras el descuento (payable); false la declina y sigue su fecha. Sin solicitud de pronto pago, 400 supplier_invoice_invalid.
     * <p>
     * POST /v1/supplier_invoices/{id}/early_payment
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/decide-supplier-invoice-early-payment
     */
    public SupplierInvoice decideEarlyPayment(String id, DecideSupplierInvoiceEarlyPaymentParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/early_payment", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice decideEarlyPayment(String id, DecideSupplierInvoiceEarlyPaymentParams params) {
        return decideEarlyPayment(id, params, null);
    }

    /**
     * Aceptar las diferencias con la orden de compra
     * <p>
     * Como «Aceptar diferencia» en cada línea que no coincide con su orden de compra (precio o cantidad), o solo en lines: se paga como viene facturada y la factura puede aprobarse. Sin diferencias abiertas, 400 supplier_invoice_invalid.
     * <p>
     * POST /v1/supplier_invoices/{id}/accept_differences
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/accept-supplier-invoice-differences
     */
    public SupplierInvoice acceptDifferences(String id, AcceptSupplierInvoiceDifferencesParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/accept_differences", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice acceptDifferences(String id, AcceptSupplierInvoiceDifferencesParams params) {
        return acceptDifferences(id, params, null);
    }

    public SupplierInvoice acceptDifferences(String id) {
        return acceptDifferences(id, null, null);
    }

    /**
     * Volver a retener las diferencias aceptadas
     * <p>
     * Como «Deshacer» de «Aceptar diferencia»: esas líneas (o todas las aceptadas) se retienen de su pago otra vez. Sin diferencias aceptadas, 400 supplier_invoice_invalid.
     * <p>
     * POST /v1/supplier_invoices/{id}/reopen_differences
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/reopen-supplier-invoice-differences
     */
    public SupplierInvoice reopenDifferences(String id, ReopenSupplierInvoiceDifferencesParams params, RequestOptions options) {
        return api.request("POST", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/reopen_differences", params, null, true, SupplierInvoice.class, options);
    }

    public SupplierInvoice reopenDifferences(String id, ReopenSupplierInvoiceDifferencesParams params) {
        return reopenDifferences(id, params, null);
    }

    public SupplierInvoice reopenDifferences(String id) {
        return reopenDifferences(id, null, null);
    }

    /**
     * Ver las diferencias con la orden de compra
     * <p>
     * Cada línea de la factura contra su orden de compra y lo recibido: qué no coincide, cuánto se retiene y si ya se aceptó o la cubrió una nota de crédito.
     * <p>
     * GET /v1/supplier_invoices/{id}/differences
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/get-supplier-invoice-differences
     */
    public SupplierInvoiceDifferences getDifferences(String id, RequestOptions options) {
        return api.request("GET", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/differences", null, null, false, SupplierInvoiceDifferences.class, options);
    }

    public SupplierInvoiceDifferences getDifferences(String id) {
        return getDifferences(id, null);
    }

    /**
     * Ver el contrarecibo de una factura de proveedor
     * <p>
     * Los datos del contrarecibo que la app imprime: su folio, el día en que se dio y cuándo vence el pago. Una sin contrarecibo todavía (sin aprobar) contesta 400 supplier_invoice_invalid.
     * <p>
     * GET /v1/supplier_invoices/{id}/contrarecibo
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/portal-de-proveedores/get-supplier-invoice-contrarecibo
     */
    public Contrarecibo contrarecibo(String id, RequestOptions options) {
        return api.request("GET", "/v1/supplier_invoices/" + ApiClient.encode(id) + "/contrarecibo", null, null, false, Contrarecibo.class, options);
    }

    public Contrarecibo contrarecibo(String id) {
        return contrarecibo(id, null);
    }
}
