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
 * InventoryReport: Un reporte de Inventario › Reportes: valuación a una fecha, rotación, sin movimiento, por caducar o ABC.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InventoryReport {
    /**
     * Siempre inventory_report.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Qué reporte es (ver GET /v1/inventory_report).
     * <p>
     * Valores: valuation, rotation, slow_moving, expiring, abc.
     */
    @JsonProperty("type")
    private String type;

    /**
     * El almacén (whs_…), o null: todos.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * valuation: el día al cierre del cual se valúa; si no, null.
     */
    @JsonProperty("date")
    private String date;

    /**
     * El periodo en días; null en valuation.
     */
    @JsonProperty("days")
    private Long days;

    /**
     * Cuántas filas tiene el reporte completo.
     */
    @JsonProperty("total_rows")
    private Long totalRows;

    /**
     * Lo que valen sus existencias, en pesos sin IVA.
     */
    @JsonProperty("total_value")
    private BigDecimal totalValue;

    /**
     * Sus filas, hasta las primeras del reporte; cada una con los campos de su tipo.
     */
    @JsonProperty("rows")
    private List<InventoryReportRow> rows;

    /**
     * Siempre inventory_report.
     */
    public String getObject() {
        return object;
    }

    public InventoryReport setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public InventoryReport setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public InventoryReport setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InventoryReport setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public InventoryReport setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Qué reporte es (ver GET /v1/inventory_report).
     * <p>
     * Valores: valuation, rotation, slow_moving, expiring, abc.
     */
    public String getType() {
        return type;
    }

    public InventoryReport setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * El almacén (whs_…), o null: todos.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public InventoryReport setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * valuation: el día al cierre del cual se valúa; si no, null.
     */
    public String getDate() {
        return date;
    }

    public InventoryReport setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * El periodo en días; null en valuation.
     */
    public Long getDays() {
        return days;
    }

    public InventoryReport setDays(Long days) {
        this.days = days;
        return this;
    }

    @JsonIgnore
    public InventoryReport setDays(long days) {
        return setDays(Long.valueOf(days));
    }

    /**
     * Cuántas filas tiene el reporte completo.
     */
    public Long getTotalRows() {
        return totalRows;
    }

    public InventoryReport setTotalRows(Long totalRows) {
        this.totalRows = totalRows;
        return this;
    }

    @JsonIgnore
    public InventoryReport setTotalRows(long totalRows) {
        return setTotalRows(Long.valueOf(totalRows));
    }

    /**
     * Lo que valen sus existencias, en pesos sin IVA.
     */
    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public InventoryReport setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
        return this;
    }

    @JsonIgnore
    public InventoryReport setTotalValue(double totalValue) {
        return setTotalValue(BigDecimal.valueOf(totalValue));
    }

    /**
     * Sus filas, hasta las primeras del reporte; cada una con los campos de su tipo.
     */
    public List<InventoryReportRow> getRows() {
        return rows;
    }

    public InventoryReport setRows(List<InventoryReportRow> rows) {
        this.rows = rows;
        return this;
    }
}
