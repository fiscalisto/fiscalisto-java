// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PosReturnItem: PosReturnItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosReturnItem {
    /**
     * El renglón de la venta.
     */
    @JsonProperty("line_index")
    private Long lineIndex;

    /**
     * El producto, o null.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * Descripción.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Cuánto regresó.
     */
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * Lo que se reembolsa por él.
     */
    @JsonProperty("refund_total")
    private BigDecimal refundTotal;

    /**
     * `restock` regresó al inventario; `merma` se dio de baja.
     * <p>
     * Valores: restock, merma.
     */
    @JsonProperty("disposition")
    private String disposition;

    /**
     * El renglón de la venta.
     */
    public Long getLineIndex() {
        return lineIndex;
    }

    public PosReturnItem setLineIndex(Long lineIndex) {
        this.lineIndex = lineIndex;
        return this;
    }

    @JsonIgnore
    public PosReturnItem setLineIndex(long lineIndex) {
        return setLineIndex(Long.valueOf(lineIndex));
    }

    /**
     * El producto, o null.
     */
    public Long getProductId() {
        return productId;
    }

    public PosReturnItem setProductId(Long productId) {
        this.productId = productId;
        return this;
    }

    @JsonIgnore
    public PosReturnItem setProductId(long productId) {
        return setProductId(Long.valueOf(productId));
    }

    /**
     * Descripción.
     */
    public String getDescription() {
        return description;
    }

    public PosReturnItem setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Cuánto regresó.
     */
    public BigDecimal getQuantity() {
        return quantity;
    }

    public PosReturnItem setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        return this;
    }

    @JsonIgnore
    public PosReturnItem setQuantity(double quantity) {
        return setQuantity(BigDecimal.valueOf(quantity));
    }

    /**
     * Lo que se reembolsa por él.
     */
    public BigDecimal getRefundTotal() {
        return refundTotal;
    }

    public PosReturnItem setRefundTotal(BigDecimal refundTotal) {
        this.refundTotal = refundTotal;
        return this;
    }

    @JsonIgnore
    public PosReturnItem setRefundTotal(double refundTotal) {
        return setRefundTotal(BigDecimal.valueOf(refundTotal));
    }

    /**
     * `restock` regresó al inventario; `merma` se dio de baja.
     * <p>
     * Valores: restock, merma.
     */
    public String getDisposition() {
        return disposition;
    }

    public PosReturnItem setDisposition(String disposition) {
        this.disposition = disposition;
        return this;
    }
}
