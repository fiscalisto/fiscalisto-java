// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PosClosedShiftPaymentTotal: PosClosedShiftPaymentTotal.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosClosedShiftPaymentTotal {
    /**
     * Código de forma de pago del punto de venta.
     */
    @JsonProperty("method")
    private String method;

    /**
     * Tickets que usaron esta forma de pago.
     */
    @JsonProperty("ticket_count")
    private Long ticketCount;

    /**
     * Total cobrado con esta forma de pago.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Código de forma de pago del punto de venta.
     */
    public String getMethod() {
        return method;
    }

    public PosClosedShiftPaymentTotal setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Tickets que usaron esta forma de pago.
     */
    public Long getTicketCount() {
        return ticketCount;
    }

    public PosClosedShiftPaymentTotal setTicketCount(Long ticketCount) {
        this.ticketCount = ticketCount;
        return this;
    }

    @JsonIgnore
    public PosClosedShiftPaymentTotal setTicketCount(long ticketCount) {
        return setTicketCount(Long.valueOf(ticketCount));
    }

    /**
     * Total cobrado con esta forma de pago.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PosClosedShiftPaymentTotal setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PosClosedShiftPaymentTotal setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }
}
