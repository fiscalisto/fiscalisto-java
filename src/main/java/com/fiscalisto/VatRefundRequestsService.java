// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateVatRefundRequestParams;
import com.fiscalisto.model.Deleted;
import com.fiscalisto.model.ListVatRefundRequestsParams;
import com.fiscalisto.model.UpdateVatRefundRequestParams;
import com.fiscalisto.model.VatRefundRequest;
import com.fiscalisto.model.VatRefundRequestList;

/**
 * Contabilidad: client.vatRefundRequests().
 */
public final class VatRefundRequestsService {
    private final ApiClient api;

    VatRefundRequestsService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar las solicitudes de devolución de IVA
     * <p>
     * El seguimiento de las solicitudes de devolución de IVA del emisor, el mes más reciente primero, con los plazos que calculamos: cuándo debe resolver el SAT, cuándo vence un requerimiento, si el SAT va tarde y hasta cuándo hay recurso de una negativa. Como Devolución de IVA en la app.
     * <p>
     * GET /v1/accounting/vat_refund_requests
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/contabilidad/list-vat-refund-requests
     */
    public VatRefundRequestList list(ListVatRefundRequestsParams params, RequestOptions options) {
        return api.request("GET", "/v1/accounting/vat_refund_requests", null, params, false, VatRefundRequestList.class, options);
    }

    public VatRefundRequestList list(ListVatRefundRequestsParams params) {
        return list(params, null);
    }

    public VatRefundRequestList list() {
        return list(null, null);
    }

    /**
     * Registrar una solicitud de devolución de IVA
     * <p>
     * Registra una solicitud que presentó (o prepara) en el SAT, como «Registrar solicitud» en Devolución de IVA. No presenta nada en el SAT: eso se hace en el FED con la e.firma. Una del mismo mes que siga en trámite contesta parameter_invalid en month; las fechas no pueden ser futuras.
     * <p>
     * POST /v1/accounting/vat_refund_requests
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/contabilidad/create-vat-refund-request
     */
    public VatRefundRequest create(CreateVatRefundRequestParams params, RequestOptions options) {
        return api.request("POST", "/v1/accounting/vat_refund_requests", params, null, true, VatRefundRequest.class, options);
    }

    public VatRefundRequest create(CreateVatRefundRequestParams params) {
        return create(params, null);
    }

    /**
     * Ver una solicitud de devolución de IVA
     * <p>
     * La solicitud (vtr_…) con sus plazos de hoy.
     * <p>
     * GET /v1/accounting/vat_refund_requests/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/contabilidad/get-vat-refund-request
     */
    public VatRefundRequest get(String id, RequestOptions options) {
        return api.request("GET", "/v1/accounting/vat_refund_requests/" + ApiClient.encode(id), null, null, false, VatRefundRequest.class, options);
    }

    public VatRefundRequest get(String id) {
        return get(id, null);
    }

    /**
     * Actualizar una solicitud de devolución de IVA
     * <p>
     * Cambia lo que mande (un requerimiento, la resolución, el depósito); lo demás se queda igual. information_requests, si lo manda, reemplaza la lista.
     * <p>
     * POST /v1/accounting/vat_refund_requests/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/contabilidad/update-vat-refund-request
     */
    public VatRefundRequest update(String id, UpdateVatRefundRequestParams params, RequestOptions options) {
        return api.request("POST", "/v1/accounting/vat_refund_requests/" + ApiClient.encode(id), params, null, true, VatRefundRequest.class, options);
    }

    public VatRefundRequest update(String id, UpdateVatRefundRequestParams params) {
        return update(id, params, null);
    }

    public VatRefundRequest update(String id) {
        return update(id, null, null);
    }

    /**
     * Borrar una solicitud de devolución de IVA
     * <p>
     * Borra su seguimiento. En el SAT no cambia nada.
     * <p>
     * DELETE /v1/accounting/vat_refund_requests/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/contabilidad/delete-vat-refund-request
     */
    public Deleted delete(String id, RequestOptions options) {
        return api.request("DELETE", "/v1/accounting/vat_refund_requests/" + ApiClient.encode(id), null, null, false, Deleted.class, options);
    }

    public Deleted delete(String id) {
        return delete(id, null);
    }
}
