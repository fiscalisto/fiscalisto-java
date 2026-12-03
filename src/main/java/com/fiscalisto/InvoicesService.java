// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CancelInvoiceParams;
import com.fiscalisto.model.CreateInvoiceShareLinkParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.DuplicateInvoiceParams;
import com.fiscalisto.model.GetInvoiceCancellationReceiptParams;
import com.fiscalisto.model.GetInvoiceParams;
import com.fiscalisto.model.GetInvoicePdfParams;
import com.fiscalisto.model.GetInvoiceXmlParams;
import com.fiscalisto.model.Invoice;
import com.fiscalisto.model.InvoiceCreate;
import com.fiscalisto.model.InvoiceOnlinePayment;
import com.fiscalisto.model.InvoicePreview;
import com.fiscalisto.model.InvoiceShareLink;
import com.fiscalisto.model.ListInvoicesParams;
import com.fiscalisto.model.MarkInvoicePaidParams;
import com.fiscalisto.model.SearchInvoicesParams;
import com.fiscalisto.model.SendInvoiceParams;
import com.fiscalisto.model.SetInvoiceOnlinePaymentParams;
import com.fiscalisto.model.UpdateInvoiceParams;

/**
 * Facturas: client.invoices().
 */
public final class InvoicesService {
    private final ApiClient api;

    InvoicesService(ApiClient api) {
        this.api = api;
    }

    /**
     * Timbrar una factura
     * <p>
     * Revisa la factura con las reglas del SAT, la sella y la timbra en una sola llamada. Responde con la factura timbrada (status valid) o, si el PAC tarda o el SAT no responde, 202 en processing: Fiscalisto la reintenta sola y invoice.stamped avisa. Con async: true responde 202 de inmediato y timbra después. Lo que puede omitir tiene el valor usual: PUE, MXN, uso G03 (S01 con régimen 616), objeto de impuesto 02, IVA 16%, cantidad 1, unidad E48.
     * <p>
     * POST /v1/invoices
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/create-invoice
     */
    public Invoice create(InvoiceCreate params, RequestOptions options) {
        return api.request("POST", "/v1/invoices", params, null, true, Invoice.class, options);
    }

    public Invoice create(InvoiceCreate params) {
        return create(params, null);
    }

    /**
     * Listar facturas
     * <p>
     * Las más recientes primero.
     * <p>
     * GET /v1/invoices
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/list-invoices
     */
    public Page<Invoice> list(ListInvoicesParams params, RequestOptions options) {
        return api.list("/v1/invoices", params, Invoice.class, options);
    }

    public Page<Invoice> list(ListInvoicesParams params) {
        return list(params, null);
    }

    public Page<Invoice> list() {
        return list(null, null);
    }

    /** Listar facturas: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<Invoice> listAutoPaging(ListInvoicesParams params, RequestOptions options) {
        return list(params, options).autoPagingIterable();
    }

    public Iterable<Invoice> listAutoPaging(ListInvoicesParams params) {
        return listAutoPaging(params, null);
    }

    public Iterable<Invoice> listAutoPaging() {
        return listAutoPaging(null, null);
    }

    /**
     * Revisar una factura sin timbrar
     * <p>
     * El mismo cuerpo y las mismas revisiones que POST /v1/invoices, sin timbrar ni usar timbres: devuelve la factura como se timbraría ahora (con los datos fiscales del emisor, el siguiente folio, el subtotal, los impuestos y el total que calcula Fiscalisto), los avisos (un cliente en las listas del SAT, un duplicado) y el XML sin sellar (unsigned_xml). Úsela para mostrar el total antes de cobrar o para validar en su sistema; si algo falla, invoice_invalid como al timbrar. No pide Idempotency-Key y sirve con una llave de solo lectura.
     * <p>
     * POST /v1/invoices/preview
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/preview-invoice
     */
    public InvoicePreview preview(InvoiceCreate params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/preview", params, null, true, InvoicePreview.class, options);
    }

    public InvoicePreview preview(InvoiceCreate params) {
        return preview(params, null);
    }

    /**
     * Buscar facturas
     * <p>
     * Con un lenguaje de búsqueda, como el de Stripe: campo:'valor' (igual, sin importar mayúsculas), campo~'valor' (contiene, 3 caracteres o más), &gt;, &gt;=, &lt; y &lt;= en números y fechas, -campo:'valor' (no) y campo:null; hasta 10 cláusulas unidas con AND o con OR. Se busca por customer (RFC), customer_name, uuid, series, folio, total, status (valid, pending, canceled, rejected o processing), created y metadata (metadata['order_id']:'123', con la llave entre corchetes). Los más recientes primero, por páginas como las listas. Una búsqueda que no se entiende responde search_query_invalid diciendo dónde.
     * <p>
     * GET /v1/invoices/search
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/search-invoices
     */
    public Page<Invoice> search(SearchInvoicesParams params, RequestOptions options) {
        return api.list("/v1/invoices/search", params, Invoice.class, options);
    }

    public Page<Invoice> search(SearchInvoicesParams params) {
        return search(params, null);
    }

    /** Buscar facturas: todos, página por página ({@code for (var x : …AutoPaging(…))}). */
    public Iterable<Invoice> searchAutoPaging(SearchInvoicesParams params, RequestOptions options) {
        return search(params, options).autoPagingIterable();
    }

    public Iterable<Invoice> searchAutoPaging(SearchInvoicesParams params) {
        return searchAutoPaging(params, null);
    }

    /**
     * Ver una factura
     * <p>
     * Por su id (inv_…) o por su folio fiscal (UUID). Un borrador responde con status draft; ya timbrado, su id responde con la factura timbrada (que tiene su propio id).
     * <p>
     * GET /v1/invoices/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/get-invoice
     */
    public Invoice get(String id, GetInvoiceParams params, RequestOptions options) {
        return api.request("GET", "/v1/invoices/" + ApiClient.encode(id), null, params, false, Invoice.class, options);
    }

    public Invoice get(String id, GetInvoiceParams params) {
        return get(id, params, null);
    }

    public Invoice get(String id) {
        return get(id, null, null);
    }

    /**
     * Actualizar una factura o un borrador
     * <p>
     * Un borrador (status draft) se cambia completo: mande la factura entera, con el mismo cuerpo y las mismas revisiones que POST /v1/invoices (un error responde invoice_invalid; los avisos vienen en warnings); metadata que no mande se queda como estaba. Si esperaba la aprobación de un administrador en Fiscalisto, la solicitud se retira. De una factura timbrada solo cambia lo que no toca el CFDI: su centro de costo (cost_center, o null para quitárselo; los complementos de pago y los traslados no llevan) y la nota para el cliente del PDF (notes, o null para quitarla; el XML no cambia y el siguiente PDF y correo ya la llevan).
     * <p>
     * POST /v1/invoices/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/update-invoice
     */
    public Invoice update(String id, UpdateInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id), params, null, true, Invoice.class, options);
    }

    public Invoice update(String id, UpdateInvoiceParams params) {
        return update(id, params, null);
    }

    public Invoice update(String id) {
        return update(id, null, null);
    }

    /**
     * Borrar un borrador
     * <p>
     * Borra un borrador (status draft), hecho con la API o en Fiscalisto. Una factura timbrada no se borra: responde invoice_not_draft; cancélela con POST /v1/invoices/{id}/cancel.
     * <p>
     * DELETE /v1/invoices/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/delete-invoice
     */
    public Deleted delete(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/invoices/" + ApiClient.encode(id), null, null, false, Deleted.class, options);
    }

    public Deleted delete(String id) {
        return delete(id, null);
    }

    /**
     * Timbrar un borrador
     * <p>
     * Timbra un borrador tal como está guardado (no lleva cuerpo; cámbielo antes con POST /v1/invoices/{id}), con las mismas revisiones y respuestas que POST /v1/invoices: 201 timbrada, o 202 en processing si el PAC tarda. Pide Idempotency-Key; además, un borrador se timbra una sola vez aunque lo timbren a la vez desde la API y desde Fiscalisto. Ya timbrado, responde con esa factura. Uno que espera la aprobación de un administrador responde draft_awaiting_approval.
     * <p>
     * POST /v1/invoices/{id}/stamp
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/stamp-invoice
     */
    public Invoice stamp(String id, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/stamp", null, null, true, Invoice.class, options);
    }

    public Invoice stamp(String id) {
        return stamp(id, null);
    }

    /**
     * Descargar el PDF
     * <p>
     * La representación impresa del CFDI, como la recibe su cliente. En vez del id puede usar el UUID (con issuer si la cuenta tiene varios emisores).
     * <p>
     * GET /v1/invoices/{id}/pdf
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/get-invoice-pdf
     */
    public byte[] pdf(String id, GetInvoicePdfParams params, RequestOptions options) {
        return api.bytes("GET", "/v1/invoices/" + ApiClient.encode(id) + "/pdf", null, params, false, options);
    }

    public byte[] pdf(String id, GetInvoicePdfParams params) {
        return pdf(id, params, null);
    }

    public byte[] pdf(String id) {
        return pdf(id, null, null);
    }

    /**
     * Descargar el XML
     * <p>
     * El CFDI timbrado, tal como lo tiene el SAT.
     * <p>
     * GET /v1/invoices/{id}/xml
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/get-invoice-xml
     */
    public String xml(String id, GetInvoiceXmlParams params, RequestOptions options) {
        return new String(api.bytes("GET", "/v1/invoices/" + ApiClient.encode(id) + "/xml", null, params, false, options), java.nio.charset.StandardCharsets.UTF_8);
    }

    public String xml(String id, GetInvoiceXmlParams params) {
        return xml(id, params, null);
    }

    public String xml(String id) {
        return xml(id, null, null);
    }

    /**
     * Descargar el acuse de cancelación
     * <p>
     * El acuse de cancelación del SAT (XML firmado por el SAT) de una factura cancelada: la prueba de que el SAT la canceló y cuándo. Antes de que el SAT la cancele (status valid o pending), 409 invoice_not_canceled.
     * <p>
     * GET /v1/invoices/{id}/cancellation_receipt
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/get-invoice-cancellation-receipt
     */
    public String cancellationReceipt(String id, GetInvoiceCancellationReceiptParams params, RequestOptions options) {
        return new String(api.bytes("GET", "/v1/invoices/" + ApiClient.encode(id) + "/cancellation_receipt", null, params, false, options), java.nio.charset.StandardCharsets.UTF_8);
    }

    public String cancellationReceipt(String id, GetInvoiceCancellationReceiptParams params) {
        return cancellationReceipt(id, params, null);
    }

    public String cancellationReceipt(String id) {
        return cancellationReceipt(id, null, null);
    }

    /**
     * Enviar por correo
     * <p>
     * Manda el PDF y el XML con el diseño de Fiscalisto. Sin `to`, al correo del cliente. Con la misma Idempotency-Key no se manda dos veces.
     * <p>
     * POST /v1/invoices/{id}/send
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/send-invoice
     */
    public Invoice send(String id, SendInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/send", params, null, true, Invoice.class, options);
    }

    public Invoice send(String id, SendInvoiceParams params) {
        return send(id, params, null);
    }

    public Invoice send(String id) {
        return send(id, null, null);
    }

    /**
     * Cancelar una factura
     * <p>
     * Pide la cancelación al SAT. Si el cliente debe aceptarla queda en pending (escuche invoice.canceled o invoice.cancellation_rejected). No usa timbres. El SAT registra cada comprobante unos minutos después de timbrarlo: si lo cancela antes, contesta 409 cancellation_too_early con Retry-After; repita la misma solicitud.
     * <p>
     * POST /v1/invoices/{id}/cancel
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/cancel-invoice
     */
    public Invoice cancel(String id, CancelInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/cancel", params, null, true, Invoice.class, options);
    }

    public Invoice cancel(String id, CancelInvoiceParams params) {
        return cancel(id, params, null);
    }

    public Invoice cancel(String id) {
        return cancel(id, null, null);
    }

    /**
     * Sustituir una factura
     * <p>
     * Timbra la factura corregida (el mismo cuerpo que POST /v1/invoices, relacionada 04) y cancela la anterior con motivo 01.
     * <p>
     * POST /v1/invoices/{id}/substitute
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/substitute-invoice
     */
    public Invoice substitute(String id, InvoiceCreate params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/substitute", params, null, true, Invoice.class, options);
    }

    public Invoice substitute(String id, InvoiceCreate params) {
        return substitute(id, params, null);
    }

    /**
     * Marcar pagada
     * <p>
     * Una factura PUE timbrada con paid_later (o marcada por cobrar) ya se pagó: queda paid, con paid_on el día que indique (hoy si no), y llega invoice.paid. Una PPD se paga con su complemento de pago (POST /v1/payments).
     * <p>
     * POST /v1/invoices/{id}/mark_paid
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/mark-invoice-paid
     */
    public Invoice markPaid(String id, MarkInvoicePaidParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/mark_paid", params, null, true, Invoice.class, options);
    }

    public Invoice markPaid(String id, MarkInvoicePaidParams params) {
        return markPaid(id, params, null);
    }

    public Invoice markPaid(String id) {
        return markPaid(id, null, null);
    }

    /**
     * Marcar por cobrar
     * <p>
     * Una factura PUE que el cliente aún no paga (le paga este mes): queda unpaid hasta POST /v1/invoices/{id}/mark_paid. Si el mes termina sin pago, la ley pide sustituirla por una PPD (regla 2.7.1.39 de la RMF).
     * <p>
     * POST /v1/invoices/{id}/mark_unpaid
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/mark-invoice-unpaid
     */
    public Invoice markUnpaid(String id, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/mark_unpaid", null, null, true, Invoice.class, options);
    }

    public Invoice markUnpaid(String id) {
        return markUnpaid(id, null);
    }

    /**
     * Cambiar el cobro en línea de una factura
     * <p>
     * Por encima de las reglas, para una factura de ingreso timbrada: auto (las reglas), allow, stripe, mercadopago u off (solo transferencia). En una empresa, lo hace la persona que creó la llave si puede timbrar o administra las cuentas; todo menos off pide empresa:cuentas.
     * <p>
     * POST /v1/invoices/{id}/online_payment
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/set-invoice-online-payment
     */
    public InvoiceOnlinePayment setOnlinePayment(String id, SetInvoiceOnlinePaymentParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/online_payment", params, null, true, InvoiceOnlinePayment.class, options);
    }

    public InvoiceOnlinePayment setOnlinePayment(String id, SetInvoiceOnlinePaymentParams params) {
        return setOnlinePayment(id, params, null);
    }

    /**
     * Crear un enlace para descargar una factura
     * <p>
     * Como «Compartir» en la app: un enlace que abre cualquiera que lo tenga, sin llave, para descargar el PDF y el XML de una factura timbrada y vigente, hasta que vence (1 día por omisión, hasta 30). Una que no está vigente contesta 409 invoice_not_valid.
     * <p>
     * POST /v1/invoices/{id}/share_link
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/create-invoice-share-link
     */
    public InvoiceShareLink createShareLink(String id, CreateInvoiceShareLinkParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/share_link", params, null, true, InvoiceShareLink.class, options);
    }

    public InvoiceShareLink createShareLink(String id, CreateInvoiceShareLinkParams params) {
        return createShareLink(id, params, null);
    }

    public InvoiceShareLink createShareLink(String id) {
        return createShareLink(id, null, null);
    }

    /**
     * Duplicar una factura en un borrador
     * <p>
     * Como «Duplicar» en la app: un borrador nuevo (status draft) con el mismo cliente, conceptos y condiciones de pago que una factura de ingreso timbrada; nunca se timbra solo. Cámbielo con POST /v1/invoices/{id} y timbrelo con POST /v1/invoices/{id}/stamp. Con substitute: true es «Corregir (sustituir)»: al timbrarlo se cancela la original.
     * <p>
     * POST /v1/invoices/{id}/duplicate
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/duplicate-invoice
     */
    public Invoice duplicate(String id, DuplicateInvoiceParams params, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/duplicate", params, null, true, Invoice.class, options);
    }

    public Invoice duplicate(String id, DuplicateInvoiceParams params) {
        return duplicate(id, params, null);
    }

    public Invoice duplicate(String id) {
        return duplicate(id, null, null);
    }

    /**
     * Reintentar ahora una factura en cola
     * <p>
     * Como «Reintentar ahora»: la manda al PAC ya, en vez de esperar su siguiente intento. Contesta la factura: 200 si se timbró (o el PAC la rechazó), 202 si sigue en cola. Una que no está en cola contesta 409 invoice_not_queued.
     * <p>
     * POST /v1/invoices/{id}/retry_stamp
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/retry-queued-invoice
     */
    public Invoice retryStamp(String id, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/retry_stamp", null, null, true, Invoice.class, options);
    }

    public Invoice retryStamp(String id) {
        return retryStamp(id, null);
    }

    /**
     * Descartar una factura en cola
     * <p>
     * Como «Descartar»: la saca de la cola y nunca se vuelve a mandar. Antes se revisa si el PAC ya la tiene: si la tiene, queda registrada como timbrada. Contesta 202 mientras el PAC confirma que no la timbró. Una que no está en cola contesta 409 invoice_not_queued.
     * <p>
     * POST /v1/invoices/{id}/discard
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/facturas/discard-queued-invoice
     */
    public Invoice discard(String id, RequestOptions options) {
        return api.request("POST", "/v1/invoices/" + ApiClient.encode(id) + "/discard", null, null, true, Invoice.class, options);
    }

    public Invoice discard(String id) {
        return discard(id, null);
    }
}
