// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;

/**
 * VatRefundRequest: El seguimiento de una solicitud de devolución de IVA presentada (o por presentar) en el SAT, con sus plazos. Registrarla no presenta nada en el SAT.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class VatRefundRequest {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * El mes del saldo a favor (AAAA-MM).
     */
    @JsonProperty("month")
    private String month;

    /**
     * preparing (por presentar), filed (presentada), information_requested (con requerimiento), authorized, partially_authorized (en parte), deposited, denied (negada) o withdrawn (desistida).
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
     * true si es un remanente.
     */
    @JsonProperty("remainder")
    private Boolean remainder;

    /**
     * El número de control del SAT, o null.
     */
    @JsonProperty("control_number")
    private String controlNumber;

    /**
     * Cuándo se presentó, o null.
     */
    @JsonProperty("filed_on")
    private String filedOn;

    /**
     * Sus requerimientos de información.
     */
    @JsonProperty("information_requests")
    private List<VatRefundRequestInformationRequest> informationRequests;

    /**
     * Cuándo se notificó la resolución, o null.
     */
    @JsonProperty("resolved_on")
    private String resolvedOn;

    /**
     * Lo autorizado, o null.
     */
    @JsonProperty("amount_authorized")
    private BigDecimal amountAuthorized;

    /**
     * Cuándo se depositó, o null.
     */
    @JsonProperty("deposited_on")
    private String depositedOn;

    /**
     * Lo depositado, o null.
     */
    @JsonProperty("amount_deposited")
    private BigDecimal amountDeposited;

    /**
     * La CLABE del depósito, o null.
     */
    @JsonProperty("clabe")
    private String clabe;

    /**
     * Notas, o null.
     */
    @JsonProperty("notes")
    private String notes;

    /**
     * Los plazos que calcula Fiscalisto.
     */
    @JsonProperty("deadlines")
    private VatRefundRequestDeadlines deadlines;

    /**
     * Cuándo se registró.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo cambió por última vez.
     */
    @JsonProperty("updated_at")
    private String updatedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public VatRefundRequest setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public VatRefundRequest setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public VatRefundRequest setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public VatRefundRequest setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public VatRefundRequest setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public VatRefundRequest setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El mes del saldo a favor (AAAA-MM).
     */
    public String getMonth() {
        return month;
    }

    public VatRefundRequest setMonth(String month) {
        this.month = month;
        return this;
    }

    /**
     * preparing (por presentar), filed (presentada), information_requested (con requerimiento), authorized, partially_authorized (en parte), deposited, denied (negada) o withdrawn (desistida).
     * <p>
     * Valores: preparing, filed, information_requested, authorized, partially_authorized, deposited, denied, withdrawn.
     */
    public String getStatus() {
        return status;
    }

    public VatRefundRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El monto que pide de vuelta.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public VatRefundRequest setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public VatRefundRequest setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * true si es un remanente.
     */
    public Boolean getRemainder() {
        return remainder;
    }

    public VatRefundRequest setRemainder(Boolean remainder) {
        this.remainder = remainder;
        return this;
    }

    /**
     * El número de control del SAT, o null.
     */
    public String getControlNumber() {
        return controlNumber;
    }

    public VatRefundRequest setControlNumber(String controlNumber) {
        this.controlNumber = controlNumber;
        return this;
    }

    /**
     * Cuándo se presentó, o null.
     */
    public String getFiledOn() {
        return filedOn;
    }

    public VatRefundRequest setFiledOn(String filedOn) {
        this.filedOn = filedOn;
        return this;
    }

    /**
     * Sus requerimientos de información.
     */
    public List<VatRefundRequestInformationRequest> getInformationRequests() {
        return informationRequests;
    }

    public VatRefundRequest setInformationRequests(List<VatRefundRequestInformationRequest> informationRequests) {
        this.informationRequests = informationRequests;
        return this;
    }

    /**
     * Cuándo se notificó la resolución, o null.
     */
    public String getResolvedOn() {
        return resolvedOn;
    }

    public VatRefundRequest setResolvedOn(String resolvedOn) {
        this.resolvedOn = resolvedOn;
        return this;
    }

    /**
     * Lo autorizado, o null.
     */
    public BigDecimal getAmountAuthorized() {
        return amountAuthorized;
    }

    public VatRefundRequest setAmountAuthorized(BigDecimal amountAuthorized) {
        this.amountAuthorized = amountAuthorized;
        return this;
    }

    @JsonIgnore
    public VatRefundRequest setAmountAuthorized(double amountAuthorized) {
        return setAmountAuthorized(BigDecimal.valueOf(amountAuthorized));
    }

    /**
     * Cuándo se depositó, o null.
     */
    public String getDepositedOn() {
        return depositedOn;
    }

    public VatRefundRequest setDepositedOn(String depositedOn) {
        this.depositedOn = depositedOn;
        return this;
    }

    /**
     * Lo depositado, o null.
     */
    public BigDecimal getAmountDeposited() {
        return amountDeposited;
    }

    public VatRefundRequest setAmountDeposited(BigDecimal amountDeposited) {
        this.amountDeposited = amountDeposited;
        return this;
    }

    @JsonIgnore
    public VatRefundRequest setAmountDeposited(double amountDeposited) {
        return setAmountDeposited(BigDecimal.valueOf(amountDeposited));
    }

    /**
     * La CLABE del depósito, o null.
     */
    public String getClabe() {
        return clabe;
    }

    public VatRefundRequest setClabe(String clabe) {
        this.clabe = clabe;
        return this;
    }

    /**
     * Notas, o null.
     */
    public String getNotes() {
        return notes;
    }

    public VatRefundRequest setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    /**
     * Los plazos que calcula Fiscalisto.
     */
    public VatRefundRequestDeadlines getDeadlines() {
        return deadlines;
    }

    public VatRefundRequest setDeadlines(VatRefundRequestDeadlines deadlines) {
        this.deadlines = deadlines;
        return this;
    }

    /**
     * Cuándo se registró.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public VatRefundRequest setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo cambió por última vez.
     */
    public String getUpdatedAt() {
        return updatedAt;
    }

    public VatRefundRequest setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
}
