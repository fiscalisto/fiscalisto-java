// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreateDirectPurchaseParams: los campos de «Registrar una compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateDirectPurchaseParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El almacén donde se recibe (whs_…). Por omisión, el de la Matriz.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("seller")
    private CreateDirectPurchaseParamsSeller seller;

    /**
     * Cuándo se pagó (AAAA-MM-DD), hoy o antes.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("paid_on")
    private String paidOn;

    /**
     * Forma de pago del SAT: 01 efectivo, 03 transferencia, 04 tarjeta de crédito…
     * <p>
     * Obligatorio.
     */
    @JsonProperty("payment_form")
    private String paymentForm;

    /**
     * true: no llegará factura (una nota a mano): no es deducible y se cierra al llegar todo. false: espera su factura.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("no_invoice")
    private Boolean noInvoice;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que se compró, con su lote o series si los lleva.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("lines")
    private List<CreateDirectPurchaseParamsLine> lines;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateDirectPurchaseParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El almacén donde se recibe (whs_…). Por omisión, el de la Matriz.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public CreateDirectPurchaseParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Datos del enajenante o copropietarios enajenantes (DatosEnajenante).
     * <p>
     * Obligatorio.
     */
    public CreateDirectPurchaseParamsSeller getSeller() {
        return seller;
    }

    public CreateDirectPurchaseParams setSeller(CreateDirectPurchaseParamsSeller seller) {
        this.seller = seller;
        return this;
    }

    /**
     * Cuándo se pagó (AAAA-MM-DD), hoy o antes.
     * <p>
     * Obligatorio.
     */
    public String getPaidOn() {
        return paidOn;
    }

    public CreateDirectPurchaseParams setPaidOn(String paidOn) {
        this.paidOn = paidOn;
        return this;
    }

    /**
     * Forma de pago del SAT: 01 efectivo, 03 transferencia, 04 tarjeta de crédito…
     * <p>
     * Obligatorio.
     */
    public String getPaymentForm() {
        return paymentForm;
    }

    public CreateDirectPurchaseParams setPaymentForm(String paymentForm) {
        this.paymentForm = paymentForm;
        return this;
    }

    /**
     * true: no llegará factura (una nota a mano): no es deducible y se cierra al llegar todo. false: espera su factura.
     * <p>
     * Obligatorio.
     */
    public Boolean getNoInvoice() {
        return noInvoice;
    }

    public CreateDirectPurchaseParams setNoInvoice(Boolean noInvoice) {
        this.noInvoice = noInvoice;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CreateDirectPurchaseParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo que se compró, con su lote o series si los lleva.
     * <p>
     * Obligatorio.
     */
    public List<CreateDirectPurchaseParamsLine> getLines() {
        return lines;
    }

    public CreateDirectPurchaseParams setLines(List<CreateDirectPurchaseParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
