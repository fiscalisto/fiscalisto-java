// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * ClosedPeriodChangesCfdiItem: ClosedPeriodChangesCfdiItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClosedPeriodChangesCfdiItem {
    /**
     * Su folio fiscal.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * Su fecha (AAAA-MM-DD).
     */
    @JsonProperty("date")
    private String date;

    /**
     * Su tipo de comprobante (I, E, P…).
     */
    @JsonProperty("type")
    private String type;

    /**
     * Su total.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * El cliente o proveedor.
     */
    @JsonProperty("counterparty")
    private String counterparty;

    /**
     * new (llegó después del cierre) o canceled (se canceló después).
     * <p>
     * Valores: new, canceled.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Su folio fiscal.
     */
    public String getUuid() {
        return uuid;
    }

    public ClosedPeriodChangesCfdiItem setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * Su fecha (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public ClosedPeriodChangesCfdiItem setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Su tipo de comprobante (I, E, P…).
     */
    public String getType() {
        return type;
    }

    public ClosedPeriodChangesCfdiItem setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Su total.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public ClosedPeriodChangesCfdiItem setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public ClosedPeriodChangesCfdiItem setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * El cliente o proveedor.
     */
    public String getCounterparty() {
        return counterparty;
    }

    public ClosedPeriodChangesCfdiItem setCounterparty(String counterparty) {
        this.counterparty = counterparty;
        return this;
    }

    /**
     * new (llegó después del cierre) o canceled (se canceló después).
     * <p>
     * Valores: new, canceled.
     */
    public String getReason() {
        return reason;
    }

    public ClosedPeriodChangesCfdiItem setReason(String reason) {
        this.reason = reason;
        return this;
    }
}
