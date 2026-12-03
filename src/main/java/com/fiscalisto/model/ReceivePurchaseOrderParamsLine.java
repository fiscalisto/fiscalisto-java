// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * ReceivePurchaseOrderParamsLine: ReceivePurchaseOrderParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReceivePurchaseOrderParamsLine {
    /**
     * La línea de la orden (pol_…).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("line")
    private String line;

    /**
     * Cuánto llegó.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * El lote, si el producto lleva lotes.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * La caducidad de ese lote (AAAA-MM-DD).
     */
    @JsonProperty("expires_on")
    private String expiresOn;

    /**
     * Los números de serie, si el producto lleva series: uno por pieza.
     */
    @JsonProperty("serials")
    private List<String> serials;

    /**
     * La línea de la orden (pol_…).
     * <p>
     * Obligatorio.
     */
    public String getLine() {
        return line;
    }

    public ReceivePurchaseOrderParamsLine setLine(String line) {
        this.line = line;
        return this;
    }

    /**
     * Cuánto llegó.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public ReceivePurchaseOrderParamsLine setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public ReceivePurchaseOrderParamsLine setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * El lote, si el producto lleva lotes.
     */
    public String getLot() {
        return lot;
    }

    public ReceivePurchaseOrderParamsLine setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * La caducidad de ese lote (AAAA-MM-DD).
     */
    public String getExpiresOn() {
        return expiresOn;
    }

    public ReceivePurchaseOrderParamsLine setExpiresOn(String expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    /**
     * Los números de serie, si el producto lleva series: uno por pieza.
     */
    public List<String> getSerials() {
        return serials;
    }

    public ReceivePurchaseOrderParamsLine setSerials(List<String> serials) {
        this.serials = serials;
        return this;
    }
}
