// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * UpdatePurchaseOrderParams: los campos de «Cambiar una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdatePurchaseOrderParams {
    /**
     * El proveedor. Sin mandarlo, se queda el que tiene.
     */
    @JsonProperty("supplier")
    private UpdatePurchaseOrderParamsSupplier supplier;

    /**
     * El almacén donde se recibe (whs_…). Por omisión, el de la Matriz.
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Cuándo debe llegar (AAAA-MM-DD).
     */
    @JsonProperty("expected_date")
    private String expectedDate;

    /**
     * Una nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * ISO 4217 (MXN, USD…). Por omisión, la del proveedor o MXN.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Pesos por unidad de la moneda. Por omisión, el del día.
     */
    @JsonProperty("exchange_rate")
    private BigDecimal exchangeRate;

    /**
     * Un descuento a toda la orden, en % (o discount_amount).
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * Un descuento a toda la orden, en su moneda: se reparte entre sus líneas.
     */
    @JsonProperty("discount_amount")
    private BigDecimal discountAmount;

    /**
     * ISR que se le retiene, % del importe antes de impuestos (10 en honorarios o arrendamiento de persona física). Por omisión, el del proveedor.
     */
    @JsonProperty("isr_withholding_rate")
    private BigDecimal isrWithholdingRate;

    /**
     * IVA que se le retiene, % del importe (10.6667 en honorarios o arrendamiento, 4 en fletes). Por omisión, el del proveedor.
     */
    @JsonProperty("iva_withholding_rate")
    private BigDecimal ivaWithholdingRate;

    /**
     * Todas sus líneas (reemplazan las que tenía). Sin mandarlas, se quedan como están.
     */
    @JsonProperty("lines")
    private List<UpdatePurchaseOrderParamsLine> lines;

    /**
     * Por qué cambia una orden ya enviada: uno de los «Motivos de cambio» de Configurar compras.
     */
    @JsonProperty("change_reason")
    private String changeReason;

    /**
     * Reemplaza toda su metadata (null o {} la borra). Cambiar solo metadata no cambia la orden ni le pide motivo.
     */
    @JsonProperty("metadata")
    private Map<String, String> metadata;

    /**
     * El proveedor. Sin mandarlo, se queda el que tiene.
     */
    public UpdatePurchaseOrderParamsSupplier getSupplier() {
        return supplier;
    }

    public UpdatePurchaseOrderParams setSupplier(UpdatePurchaseOrderParamsSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El almacén donde se recibe (whs_…). Por omisión, el de la Matriz.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public UpdatePurchaseOrderParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Cuándo debe llegar (AAAA-MM-DD).
     */
    public String getExpectedDate() {
        return expectedDate;
    }

    public UpdatePurchaseOrderParams setExpectedDate(String expectedDate) {
        this.expectedDate = expectedDate;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public UpdatePurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * ISO 4217 (MXN, USD…). Por omisión, la del proveedor o MXN.
     */
    public String getCurrency() {
        return currency;
    }

    public UpdatePurchaseOrderParams setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Pesos por unidad de la moneda. Por omisión, el del día.
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public UpdatePurchaseOrderParams setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseOrderParams setExchangeRate(double exchangeRate) {
        return setExchangeRate(BigDecimal.valueOf(exchangeRate));
    }

    /**
     * Un descuento a toda la orden, en % (o discount_amount).
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public UpdatePurchaseOrderParams setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseOrderParams setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * Un descuento a toda la orden, en su moneda: se reparte entre sus líneas.
     */
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public UpdatePurchaseOrderParams setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseOrderParams setDiscountAmount(double discountAmount) {
        return setDiscountAmount(BigDecimal.valueOf(discountAmount));
    }

    /**
     * ISR que se le retiene, % del importe antes de impuestos (10 en honorarios o arrendamiento de persona física). Por omisión, el del proveedor.
     */
    public BigDecimal getIsrWithholdingRate() {
        return isrWithholdingRate;
    }

    public UpdatePurchaseOrderParams setIsrWithholdingRate(BigDecimal isrWithholdingRate) {
        this.isrWithholdingRate = isrWithholdingRate;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseOrderParams setIsrWithholdingRate(double isrWithholdingRate) {
        return setIsrWithholdingRate(BigDecimal.valueOf(isrWithholdingRate));
    }

    /**
     * IVA que se le retiene, % del importe (10.6667 en honorarios o arrendamiento, 4 en fletes). Por omisión, el del proveedor.
     */
    public BigDecimal getIvaWithholdingRate() {
        return ivaWithholdingRate;
    }

    public UpdatePurchaseOrderParams setIvaWithholdingRate(BigDecimal ivaWithholdingRate) {
        this.ivaWithholdingRate = ivaWithholdingRate;
        return this;
    }

    @JsonIgnore
    public UpdatePurchaseOrderParams setIvaWithholdingRate(double ivaWithholdingRate) {
        return setIvaWithholdingRate(BigDecimal.valueOf(ivaWithholdingRate));
    }

    /**
     * Todas sus líneas (reemplazan las que tenía). Sin mandarlas, se quedan como están.
     */
    public List<UpdatePurchaseOrderParamsLine> getLines() {
        return lines;
    }

    public UpdatePurchaseOrderParams setLines(List<UpdatePurchaseOrderParamsLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Por qué cambia una orden ya enviada: uno de los «Motivos de cambio» de Configurar compras.
     */
    public String getChangeReason() {
        return changeReason;
    }

    public UpdatePurchaseOrderParams setChangeReason(String changeReason) {
        this.changeReason = changeReason;
        return this;
    }

    /**
     * Reemplaza toda su metadata (null o {} la borra). Cambiar solo metadata no cambia la orden ni le pide motivo.
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public UpdatePurchaseOrderParams setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }
}
