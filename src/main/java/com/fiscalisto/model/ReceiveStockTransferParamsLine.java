// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * ReceiveStockTransferParamsLine: ReceiveStockTransferParamsLine.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReceiveStockTransferParamsLine {
    /**
     * El producto (prd_…) de la línea.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product")
    private String product;

    /**
     * El lote o número de serie, si el producto los lleva.
     */
    @JsonProperty("lot")
    private String lot;

    /**
     * Lo que llegó. Menos de lo que salió: la diferencia se perdió en el camino (merma).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("quantity_received")
    private BigDecimal quantityReceived;

    /**
     * El producto (prd_…) de la línea.
     * <p>
     * Obligatorio.
     */
    public String getProduct() {
        return product;
    }

    public ReceiveStockTransferParamsLine setProduct(String product) {
        this.product = product;
        return this;
    }

    /**
     * El lote o número de serie, si el producto los lleva.
     */
    public String getLot() {
        return lot;
    }

    public ReceiveStockTransferParamsLine setLot(String lot) {
        this.lot = lot;
        return this;
    }

    /**
     * Lo que llegó. Menos de lo que salió: la diferencia se perdió en el camino (merma).
     * <p>
     * Obligatorio.
     */
    public BigDecimal getQuantityReceived() {
        return quantityReceived;
    }

    public ReceiveStockTransferParamsLine setQuantityReceived(BigDecimal quantityReceived) {
        this.quantityReceived = quantityReceived;
        return this;
    }

    @JsonIgnore
    public ReceiveStockTransferParamsLine setQuantityReceived(double quantityReceived) {
        return setQuantityReceived(BigDecimal.valueOf(quantityReceived));
    }
}
