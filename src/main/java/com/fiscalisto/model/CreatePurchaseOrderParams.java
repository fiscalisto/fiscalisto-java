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
 * CreatePurchaseOrderParams: los campos de «Crear una orden de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePurchaseOrderParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El proveedor.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("supplier")
    private CreatePurchaseOrderParamsSupplier supplier;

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
     * Lo que se pide: hasta 500 productos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("lines")
    private List<CreatePurchaseOrderParamsLine> lines;

    /**
     * Sus propios datos de la orden (su id en el ERP…): hasta 50 llaves de texto. Solo la API los ve.
     */
    @JsonProperty("metadata")
    private Map<String, String> metadata;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePurchaseOrderParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El proveedor.
     * <p>
     * Obligatorio.
     */
    public CreatePurchaseOrderParamsSupplier getSupplier() {
        return supplier;
    }

    public CreatePurchaseOrderParams setSupplier(CreatePurchaseOrderParamsSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El almacén donde se recibe (whs_…). Por omisión, el de la Matriz.
     */
    public String getWarehouse() {
        return warehouse;
    }

    public CreatePurchaseOrderParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Cuándo debe llegar (AAAA-MM-DD).
     */
    public String getExpectedDate() {
        return expectedDate;
    }

    public CreatePurchaseOrderParams setExpectedDate(String expectedDate) {
        this.expectedDate = expectedDate;
        return this;
    }

    /**
     * Una nota.
     */
    public String getNote() {
        return note;
    }

    public CreatePurchaseOrderParams setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * ISO 4217 (MXN, USD…). Por omisión, la del proveedor o MXN.
     */
    public String getCurrency() {
        return currency;
    }

    public CreatePurchaseOrderParams setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Pesos por unidad de la moneda. Por omisión, el del día.
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public CreatePurchaseOrderParams setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParams setExchangeRate(double exchangeRate) {
        return setExchangeRate(BigDecimal.valueOf(exchangeRate));
    }

    /**
     * Un descuento a toda la orden, en % (o discount_amount).
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public CreatePurchaseOrderParams setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParams setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * Un descuento a toda la orden, en su moneda: se reparte entre sus líneas.
     */
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public CreatePurchaseOrderParams setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParams setDiscountAmount(double discountAmount) {
        return setDiscountAmount(BigDecimal.valueOf(discountAmount));
    }

    /**
     * ISR que se le retiene, % del importe antes de impuestos (10 en honorarios o arrendamiento de persona física). Por omisión, el del proveedor.
     */
    public BigDecimal getIsrWithholdingRate() {
        return isrWithholdingRate;
    }

    public CreatePurchaseOrderParams setIsrWithholdingRate(BigDecimal isrWithholdingRate) {
        this.isrWithholdingRate = isrWithholdingRate;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParams setIsrWithholdingRate(double isrWithholdingRate) {
        return setIsrWithholdingRate(BigDecimal.valueOf(isrWithholdingRate));
    }

    /**
     * IVA que se le retiene, % del importe (10.6667 en honorarios o arrendamiento, 4 en fletes). Por omisión, el del proveedor.
     */
    public BigDecimal getIvaWithholdingRate() {
        return ivaWithholdingRate;
    }

    public CreatePurchaseOrderParams setIvaWithholdingRate(BigDecimal ivaWithholdingRate) {
        this.ivaWithholdingRate = ivaWithholdingRate;
        return this;
    }

    @JsonIgnore
    public CreatePurchaseOrderParams setIvaWithholdingRate(double ivaWithholdingRate) {
        return setIvaWithholdingRate(BigDecimal.valueOf(ivaWithholdingRate));
    }

    /**
     * Lo que se pide: hasta 500 productos.
     * <p>
     * Obligatorio.
     */
    public List<CreatePurchaseOrderParamsLine> getLines() {
        return lines;
    }

    public CreatePurchaseOrderParams setLines(List<CreatePurchaseOrderParamsLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Sus propios datos de la orden (su id en el ERP…): hasta 50 llaves de texto. Solo la API los ve.
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public CreatePurchaseOrderParams setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }
}
