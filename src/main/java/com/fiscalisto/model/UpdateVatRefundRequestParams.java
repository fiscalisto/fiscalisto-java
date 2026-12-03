// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * UpdateVatRefundRequestParams: los campos de «Actualizar una solicitud de devolución de IVA».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateVatRefundRequestParams {
    /**
     * El mes del saldo a favor (AAAA-MM).
     */
    @JsonProperty("month")
    private String month;

    /**
     * preparing (por presentar en el SAT), filed (presentada), information_requested (con requerimiento), authorized (autorizada), partially_authorized (autorizada en parte), deposited (depositada), denied (negada) o withdrawn (desistida).
     * <p>
     * Valores: preparing, filed, information_requested, authorized, partially_authorized, deposited, denied, withdrawn.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El monto que pide de vuelta.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * true si pide un remanente de un saldo ya pedido en parte.
     */
    @JsonProperty("remainder")
    private Boolean remainder;

    /**
     * El número de control que dio el SAT al presentarla.
     */
    @JsonProperty("control_number")
    private String controlNumber;

    /**
     * Cuándo la presentó; requerido salvo en preparing y withdrawn.
     */
    @JsonProperty("filed_on")
    private String filedOn;

    /**
     * Sus requerimientos de información, hasta dos.
     */
    @JsonProperty("information_requests")
    private List<UpdateVatRefundRequestParamsInformationRequest> informationRequests;

    /**
     * Cuándo le notificaron la resolución; requerido en authorized, partially_authorized y denied.
     */
    @JsonProperty("resolved_on")
    private String resolvedOn;

    /**
     * Lo autorizado; en partially_authorized, menos que amount.
     */
    @JsonProperty("amount_authorized")
    private BigDecimal amountAuthorized;

    /**
     * Cuándo se lo depositaron.
     */
    @JsonProperty("deposited_on")
    private String depositedOn;

    /**
     * Lo depositado; requerido con deposited_on en deposited.
     */
    @JsonProperty("amount_deposited")
    private BigDecimal amountDeposited;

    /**
     * La CLABE donde pidió el depósito (18 dígitos).
     */
    @JsonProperty("clabe")
    private String clabe;

    /**
     * Notas.
     */
    @JsonProperty("notes")
    private String notes;

    /**
     * El mes del saldo a favor (AAAA-MM).
     */
    public String getMonth() {
        return month;
    }

    public UpdateVatRefundRequestParams setMonth(String month) {
        this.month = month;
        return this;
    }

    /**
     * preparing (por presentar en el SAT), filed (presentada), information_requested (con requerimiento), authorized (autorizada), partially_authorized (autorizada en parte), deposited (depositada), denied (negada) o withdrawn (desistida).
     * <p>
     * Valores: preparing, filed, information_requested, authorized, partially_authorized, deposited, denied, withdrawn.
     */
    public String getStatus() {
        return status;
    }

    public UpdateVatRefundRequestParams setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El monto que pide de vuelta.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public UpdateVatRefundRequestParams setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public UpdateVatRefundRequestParams setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * true si pide un remanente de un saldo ya pedido en parte.
     */
    public Boolean getRemainder() {
        return remainder;
    }

    public UpdateVatRefundRequestParams setRemainder(Boolean remainder) {
        this.remainder = remainder;
        return this;
    }

    /**
     * El número de control que dio el SAT al presentarla.
     */
    public String getControlNumber() {
        return controlNumber;
    }

    public UpdateVatRefundRequestParams setControlNumber(String controlNumber) {
        this.controlNumber = controlNumber;
        return this;
    }

    /**
     * Cuándo la presentó; requerido salvo en preparing y withdrawn.
     */
    public String getFiledOn() {
        return filedOn;
    }

    public UpdateVatRefundRequestParams setFiledOn(String filedOn) {
        this.filedOn = filedOn;
        return this;
    }

    /**
     * Sus requerimientos de información, hasta dos.
     */
    public List<UpdateVatRefundRequestParamsInformationRequest> getInformationRequests() {
        return informationRequests;
    }

    public UpdateVatRefundRequestParams setInformationRequests(List<UpdateVatRefundRequestParamsInformationRequest> informationRequests) {
        this.informationRequests = informationRequests;
        return this;
    }

    /**
     * Cuándo le notificaron la resolución; requerido en authorized, partially_authorized y denied.
     */
    public String getResolvedOn() {
        return resolvedOn;
    }

    public UpdateVatRefundRequestParams setResolvedOn(String resolvedOn) {
        this.resolvedOn = resolvedOn;
        return this;
    }

    /**
     * Lo autorizado; en partially_authorized, menos que amount.
     */
    public BigDecimal getAmountAuthorized() {
        return amountAuthorized;
    }

    public UpdateVatRefundRequestParams setAmountAuthorized(BigDecimal amountAuthorized) {
        this.amountAuthorized = amountAuthorized;
        return this;
    }

    @JsonIgnore
    public UpdateVatRefundRequestParams setAmountAuthorized(double amountAuthorized) {
        return setAmountAuthorized(BigDecimal.valueOf(amountAuthorized));
    }

    /**
     * Cuándo se lo depositaron.
     */
    public String getDepositedOn() {
        return depositedOn;
    }

    public UpdateVatRefundRequestParams setDepositedOn(String depositedOn) {
        this.depositedOn = depositedOn;
        return this;
    }

    /**
     * Lo depositado; requerido con deposited_on en deposited.
     */
    public BigDecimal getAmountDeposited() {
        return amountDeposited;
    }

    public UpdateVatRefundRequestParams setAmountDeposited(BigDecimal amountDeposited) {
        this.amountDeposited = amountDeposited;
        return this;
    }

    @JsonIgnore
    public UpdateVatRefundRequestParams setAmountDeposited(double amountDeposited) {
        return setAmountDeposited(BigDecimal.valueOf(amountDeposited));
    }

    /**
     * La CLABE donde pidió el depósito (18 dígitos).
     */
    public String getClabe() {
        return clabe;
    }

    public UpdateVatRefundRequestParams setClabe(String clabe) {
        this.clabe = clabe;
        return this;
    }

    /**
     * Notas.
     */
    public String getNotes() {
        return notes;
    }

    public UpdateVatRefundRequestParams setNotes(String notes) {
        this.notes = notes;
        return this;
    }
}
