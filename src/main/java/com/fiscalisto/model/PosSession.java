// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * PosSession: Un turno de caja con su apertura, ventas y resultado de Corte Z.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosSession {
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
     * Estado del turno (`open` o `closed`).
     * <p>
     * Valores: open, closed.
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
     * Fecha y hora de cierre (null si sigue abierto).
     */
    @JsonProperty("closed_at")
    private String closedAt;

    /**
     * Identificador del turno o corte de caja.
     */
    public String getId() {
        return id;
    }

    public PosSession setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_session`).
     */
    public String getObject() {
        return object;
    }

    public PosSession setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosSession setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño del turno.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosSession setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosSession setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosSession setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Identificador de la caja asociada.
     */
    public String getRegisterId() {
        return registerId;
    }

    public PosSession setRegisterId(String registerId) {
        this.registerId = registerId;
        return this;
    }

    /**
     * Nombre de la caja del turno.
     */
    public String getRegisterName() {
        return registerName;
    }

    public PosSession setRegisterName(String registerName) {
        this.registerName = registerName;
        return this;
    }

    /**
     * Estado del turno (`open` o `closed`).
     * <p>
     * Valores: open, closed.
     */
    public String getStatus() {
        return status;
    }

    public PosSession setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Modo de cierre del turno.
     */
    public String getCloseMode() {
        return closeMode;
    }

    public PosSession setCloseMode(String closeMode) {
        this.closeMode = closeMode;
        return this;
    }

    /**
     * Fondo inicial en efectivo al abrir el turno.
     */
    public BigDecimal getOpeningCash() {
        return openingCash;
    }

    public PosSession setOpeningCash(BigDecimal openingCash) {
        this.openingCash = openingCash;
        return this;
    }

    @JsonIgnore
    public PosSession setOpeningCash(double openingCash) {
        return setOpeningCash(BigDecimal.valueOf(openingCash));
    }

    /**
     * Efectivo esperado al cierre.
     */
    public BigDecimal getExpectedCash() {
        return expectedCash;
    }

    public PosSession setExpectedCash(BigDecimal expectedCash) {
        this.expectedCash = expectedCash;
        return this;
    }

    @JsonIgnore
    public PosSession setExpectedCash(double expectedCash) {
        return setExpectedCash(BigDecimal.valueOf(expectedCash));
    }

    /**
     * Efectivo contado en el arqueo final.
     */
    public BigDecimal getCountedCash() {
        return countedCash;
    }

    public PosSession setCountedCash(BigDecimal countedCash) {
        this.countedCash = countedCash;
        return this;
    }

    @JsonIgnore
    public PosSession setCountedCash(double countedCash) {
        return setCountedCash(BigDecimal.valueOf(countedCash));
    }

    /**
     * Diferencia de caja (sobrante o faltante).
     */
    public BigDecimal getCashDifference() {
        return cashDifference;
    }

    public PosSession setCashDifference(BigDecimal cashDifference) {
        this.cashDifference = cashDifference;
        return this;
    }

    @JsonIgnore
    public PosSession setCashDifference(double cashDifference) {
        return setCashDifference(BigDecimal.valueOf(cashDifference));
    }

    /**
     * Cantidad de tickets vendidos en el turno.
     */
    public Long getTicketCount() {
        return ticketCount;
    }

    public PosSession setTicketCount(Long ticketCount) {
        this.ticketCount = ticketCount;
        return this;
    }

    @JsonIgnore
    public PosSession setTicketCount(long ticketCount) {
        return setTicketCount(Long.valueOf(ticketCount));
    }

    /**
     * Ventas brutas acumuladas en el turno.
     */
    public BigDecimal getGrossSales() {
        return grossSales;
    }

    public PosSession setGrossSales(BigDecimal grossSales) {
        this.grossSales = grossSales;
        return this;
    }

    @JsonIgnore
    public PosSession setGrossSales(double grossSales) {
        return setGrossSales(BigDecimal.valueOf(grossSales));
    }

    /**
     * Fecha y hora de apertura del turno.
     */
    public String getOpenedAt() {
        return openedAt;
    }

    public PosSession setOpenedAt(String openedAt) {
        this.openedAt = openedAt;
        return this;
    }

    /**
     * Fecha y hora de cierre (null si sigue abierto).
     */
    public String getClosedAt() {
        return closedAt;
    }

    public PosSession setClosedAt(String closedAt) {
        this.closedAt = closedAt;
        return this;
    }
}
