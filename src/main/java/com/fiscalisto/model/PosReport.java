// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * PosReport: Resumen de ventas y control operativo de Punto de venta.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosReport {
    /**
     * Tipo de objeto (`pos_report`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) consultado.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Periodo consultado.
     * <p>
     * Valores: today, 7d, 30d, month.
     */
    @JsonProperty("period")
    private String period;

    /**
     * Fecha inicial del reporte (AAAA-MM-DD).
     */
    @JsonProperty("from_date")
    private String fromDate;

    /**
     * Fecha final del reporte (AAAA-MM-DD).
     */
    @JsonProperty("to_date")
    private String toDate;

    /**
     * Ventas brutas del periodo.
     */
    @JsonProperty("gross_sales")
    private BigDecimal grossSales;

    /**
     * Ventas netas después de devoluciones.
     */
    @JsonProperty("net_sales")
    private BigDecimal netSales;

    /**
     * Monto total devuelto en el periodo.
     */
    @JsonProperty("returns_total")
    private BigDecimal returnsTotal;

    /**
     * Monto total otorgado en descuentos.
     */
    @JsonProperty("discounts_total")
    private BigDecimal discountsTotal;

    /**
     * Propinas registradas en el periodo.
     */
    @JsonProperty("tips_total")
    private BigDecimal tipsTotal;

    /**
     * Número de tickets emitidos.
     */
    @JsonProperty("ticket_count")
    private Long ticketCount;

    /**
     * Ticket promedio del periodo.
     */
    @JsonProperty("average_ticket")
    private BigDecimal averageTicket;

    /**
     * Suma absoluta de diferencias de caja.
     */
    @JsonProperty("cash_variance_abs")
    private BigDecimal cashVarianceAbs;

    /**
     * Tickets cancelados en el periodo.
     */
    @JsonProperty("void_count")
    private Long voidCount;

    /**
     * Alertas operativas o antifraude activas.
     */
    @JsonProperty("alert_count")
    private Long alertCount;

    /**
     * Tipo de objeto (`pos_report`).
     */
    public String getObject() {
        return object;
    }

    public PosReport setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosReport setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) consultado.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosReport setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosReport setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosReport setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Periodo consultado.
     * <p>
     * Valores: today, 7d, 30d, month.
     */
    public String getPeriod() {
        return period;
    }

    public PosReport setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * Fecha inicial del reporte (AAAA-MM-DD).
     */
    public String getFromDate() {
        return fromDate;
    }

    public PosReport setFromDate(String fromDate) {
        this.fromDate = fromDate;
        return this;
    }

    /**
     * Fecha final del reporte (AAAA-MM-DD).
     */
    public String getToDate() {
        return toDate;
    }

    public PosReport setToDate(String toDate) {
        this.toDate = toDate;
        return this;
    }

    /**
     * Ventas brutas del periodo.
     */
    public BigDecimal getGrossSales() {
        return grossSales;
    }

    public PosReport setGrossSales(BigDecimal grossSales) {
        this.grossSales = grossSales;
        return this;
    }

    @JsonIgnore
    public PosReport setGrossSales(double grossSales) {
        return setGrossSales(BigDecimal.valueOf(grossSales));
    }

    /**
     * Ventas netas después de devoluciones.
     */
    public BigDecimal getNetSales() {
        return netSales;
    }

    public PosReport setNetSales(BigDecimal netSales) {
        this.netSales = netSales;
        return this;
    }

    @JsonIgnore
    public PosReport setNetSales(double netSales) {
        return setNetSales(BigDecimal.valueOf(netSales));
    }

    /**
     * Monto total devuelto en el periodo.
     */
    public BigDecimal getReturnsTotal() {
        return returnsTotal;
    }

    public PosReport setReturnsTotal(BigDecimal returnsTotal) {
        this.returnsTotal = returnsTotal;
        return this;
    }

    @JsonIgnore
    public PosReport setReturnsTotal(double returnsTotal) {
        return setReturnsTotal(BigDecimal.valueOf(returnsTotal));
    }

    /**
     * Monto total otorgado en descuentos.
     */
    public BigDecimal getDiscountsTotal() {
        return discountsTotal;
    }

    public PosReport setDiscountsTotal(BigDecimal discountsTotal) {
        this.discountsTotal = discountsTotal;
        return this;
    }

    @JsonIgnore
    public PosReport setDiscountsTotal(double discountsTotal) {
        return setDiscountsTotal(BigDecimal.valueOf(discountsTotal));
    }

    /**
     * Propinas registradas en el periodo.
     */
    public BigDecimal getTipsTotal() {
        return tipsTotal;
    }

    public PosReport setTipsTotal(BigDecimal tipsTotal) {
        this.tipsTotal = tipsTotal;
        return this;
    }

    @JsonIgnore
    public PosReport setTipsTotal(double tipsTotal) {
        return setTipsTotal(BigDecimal.valueOf(tipsTotal));
    }

    /**
     * Número de tickets emitidos.
     */
    public Long getTicketCount() {
        return ticketCount;
    }

    public PosReport setTicketCount(Long ticketCount) {
        this.ticketCount = ticketCount;
        return this;
    }

    @JsonIgnore
    public PosReport setTicketCount(long ticketCount) {
        return setTicketCount(Long.valueOf(ticketCount));
    }

    /**
     * Ticket promedio del periodo.
     */
    public BigDecimal getAverageTicket() {
        return averageTicket;
    }

    public PosReport setAverageTicket(BigDecimal averageTicket) {
        this.averageTicket = averageTicket;
        return this;
    }

    @JsonIgnore
    public PosReport setAverageTicket(double averageTicket) {
        return setAverageTicket(BigDecimal.valueOf(averageTicket));
    }

    /**
     * Suma absoluta de diferencias de caja.
     */
    public BigDecimal getCashVarianceAbs() {
        return cashVarianceAbs;
    }

    public PosReport setCashVarianceAbs(BigDecimal cashVarianceAbs) {
        this.cashVarianceAbs = cashVarianceAbs;
        return this;
    }

    @JsonIgnore
    public PosReport setCashVarianceAbs(double cashVarianceAbs) {
        return setCashVarianceAbs(BigDecimal.valueOf(cashVarianceAbs));
    }

    /**
     * Tickets cancelados en el periodo.
     */
    public Long getVoidCount() {
        return voidCount;
    }

    public PosReport setVoidCount(Long voidCount) {
        this.voidCount = voidCount;
        return this;
    }

    @JsonIgnore
    public PosReport setVoidCount(long voidCount) {
        return setVoidCount(Long.valueOf(voidCount));
    }

    /**
     * Alertas operativas o antifraude activas.
     */
    public Long getAlertCount() {
        return alertCount;
    }

    public PosReport setAlertCount(Long alertCount) {
        this.alertCount = alertCount;
        return this;
    }

    @JsonIgnore
    public PosReport setAlertCount(long alertCount) {
        return setAlertCount(Long.valueOf(alertCount));
    }
}
