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
 * PosClosedShift: El resumen del Corte Z guardado al cerrar el turno de caja.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosClosedShift {
    /**
     * Identificador del turno o corte de caja.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_session`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño del turno.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Identificador de la caja asociada.
     */
    @JsonProperty("register_id")
    private String registerId;

    /**
     * Nombre de la caja del turno.
     */
    @JsonProperty("register_name")
    private String registerName;

    /**
     * Estado del objeto.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Modo de cierre del turno.
     */
    @JsonProperty("close_mode")
    private String closeMode;

    /**
     * Fondo inicial en efectivo al abrir el turno.
     */
    @JsonProperty("opening_cash")
    private BigDecimal openingCash;

    /**
     * Efectivo esperado al cierre.
     */
    @JsonProperty("expected_cash")
    private BigDecimal expectedCash;

    /**
     * Efectivo contado en el arqueo final.
     */
    @JsonProperty("counted_cash")
    private BigDecimal countedCash;

    /**
     * Diferencia de caja (sobrante o faltante).
     */
    @JsonProperty("cash_difference")
    private BigDecimal cashDifference;

    /**
     * Cantidad de tickets vendidos en el turno.
     */
    @JsonProperty("ticket_count")
    private Long ticketCount;

    /**
     * Ventas brutas acumuladas en el turno.
     */
    @JsonProperty("gross_sales")
    private BigDecimal grossSales;

    /**
     * Fecha y hora de apertura del turno.
     */
    @JsonProperty("opened_at")
    private String openedAt;

    /**
     * Fecha y hora de cierre del turno.
     */
    @JsonProperty("closed_at")
    private String closedAt;

    /**
     * Identificador de la sucursal, null para Matriz.
     */
    @JsonProperty("branch_id")
    private Long branchId;

    /**
     * Nombre de la sucursal al cerrar.
     */
    @JsonProperty("branch_name")
    private String branchName;

    /**
     * Cajero con PIN que abrió el turno.
     */
    @JsonProperty("opened_by_cashier_id")
    private String openedByCashierId;

    /**
     * Cajero con PIN que cerró el turno.
     */
    @JsonProperty("closed_by_cashier_id")
    private String closedByCashierId;

    /**
     * Usuario que cerró el turno.
     */
    @JsonProperty("closed_by_user_id")
    private String closedByUserId;

    /**
     * Totales del Corte Z por forma de pago, en MXN.
     */
    @JsonProperty("payment_totals")
    private List<PosClosedShiftPaymentTotal> paymentTotals;

    /**
     * Identificador del turno o corte de caja.
     */
    public String getId() {
        return id;
    }

    public PosClosedShift setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_session`).
     */
    public String getObject() {
        return object;
    }

    public PosClosedShift setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosClosedShift setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño del turno.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosClosedShift setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosClosedShift setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosClosedShift setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Identificador de la caja asociada.
     */
    public String getRegisterId() {
        return registerId;
    }

    public PosClosedShift setRegisterId(String registerId) {
        this.registerId = registerId;
        return this;
    }

    /**
     * Nombre de la caja del turno.
     */
    public String getRegisterName() {
        return registerName;
    }

    public PosClosedShift setRegisterName(String registerName) {
        this.registerName = registerName;
        return this;
    }

    /**
     * Estado del objeto.
     */
    public String getStatus() {
        return status;
    }

    public PosClosedShift setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Modo de cierre del turno.
     */
    public String getCloseMode() {
        return closeMode;
    }

    public PosClosedShift setCloseMode(String closeMode) {
        this.closeMode = closeMode;
        return this;
    }

    /**
     * Fondo inicial en efectivo al abrir el turno.
     */
    public BigDecimal getOpeningCash() {
        return openingCash;
    }

    public PosClosedShift setOpeningCash(BigDecimal openingCash) {
        this.openingCash = openingCash;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setOpeningCash(double openingCash) {
        return setOpeningCash(BigDecimal.valueOf(openingCash));
    }

    /**
     * Efectivo esperado al cierre.
     */
    public BigDecimal getExpectedCash() {
        return expectedCash;
    }

    public PosClosedShift setExpectedCash(BigDecimal expectedCash) {
        this.expectedCash = expectedCash;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setExpectedCash(double expectedCash) {
        return setExpectedCash(BigDecimal.valueOf(expectedCash));
    }

    /**
     * Efectivo contado en el arqueo final.
     */
    public BigDecimal getCountedCash() {
        return countedCash;
    }

    public PosClosedShift setCountedCash(BigDecimal countedCash) {
        this.countedCash = countedCash;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setCountedCash(double countedCash) {
        return setCountedCash(BigDecimal.valueOf(countedCash));
    }

    /**
     * Diferencia de caja (sobrante o faltante).
     */
    public BigDecimal getCashDifference() {
        return cashDifference;
    }

    public PosClosedShift setCashDifference(BigDecimal cashDifference) {
        this.cashDifference = cashDifference;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setCashDifference(double cashDifference) {
        return setCashDifference(BigDecimal.valueOf(cashDifference));
    }

    /**
     * Cantidad de tickets vendidos en el turno.
     */
    public Long getTicketCount() {
        return ticketCount;
    }

    public PosClosedShift setTicketCount(Long ticketCount) {
        this.ticketCount = ticketCount;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setTicketCount(long ticketCount) {
        return setTicketCount(Long.valueOf(ticketCount));
    }

    /**
     * Ventas brutas acumuladas en el turno.
     */
    public BigDecimal getGrossSales() {
        return grossSales;
    }

    public PosClosedShift setGrossSales(BigDecimal grossSales) {
        this.grossSales = grossSales;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setGrossSales(double grossSales) {
        return setGrossSales(BigDecimal.valueOf(grossSales));
    }

    /**
     * Fecha y hora de apertura del turno.
     */
    public String getOpenedAt() {
        return openedAt;
    }

    public PosClosedShift setOpenedAt(String openedAt) {
        this.openedAt = openedAt;
        return this;
    }

    /**
     * Fecha y hora de cierre del turno.
     */
    public String getClosedAt() {
        return closedAt;
    }

    public PosClosedShift setClosedAt(String closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    /**
     * Identificador de la sucursal, null para Matriz.
     */
    public Long getBranchId() {
        return branchId;
    }

    public PosClosedShift setBranchId(Long branchId) {
        this.branchId = branchId;
        return this;
    }

    @JsonIgnore
    public PosClosedShift setBranchId(long branchId) {
        return setBranchId(Long.valueOf(branchId));
    }

    /**
     * Nombre de la sucursal al cerrar.
     */
    public String getBranchName() {
        return branchName;
    }

    public PosClosedShift setBranchName(String branchName) {
        this.branchName = branchName;
        return this;
    }

    /**
     * Cajero con PIN que abrió el turno.
     */
    public String getOpenedByCashierId() {
        return openedByCashierId;
    }

    public PosClosedShift setOpenedByCashierId(String openedByCashierId) {
        this.openedByCashierId = openedByCashierId;
        return this;
    }

    /**
     * Cajero con PIN que cerró el turno.
     */
    public String getClosedByCashierId() {
        return closedByCashierId;
    }

    public PosClosedShift setClosedByCashierId(String closedByCashierId) {
        this.closedByCashierId = closedByCashierId;
        return this;
    }

    /**
     * Usuario que cerró el turno.
     */
    public String getClosedByUserId() {
        return closedByUserId;
    }

    public PosClosedShift setClosedByUserId(String closedByUserId) {
        this.closedByUserId = closedByUserId;
        return this;
    }

    /**
     * Totales del Corte Z por forma de pago, en MXN.
     */
    public List<PosClosedShiftPaymentTotal> getPaymentTotals() {
        return paymentTotals;
    }

    public PosClosedShift setPaymentTotals(List<PosClosedShiftPaymentTotal> paymentTotals) {
        this.paymentTotals = paymentTotals;
        return this;
    }
}
