// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * PurchaseOrder: Una orden de compra: lo que se le pide a un proveedor, aprobado si hace falta, enviado, recibido, facturado y pagado.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrder {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Su número, con la serie de Ajustes › Series y folios: OC-12.
     */
    @JsonProperty("number")
    private String number;

    /**
     * draft (borrador), sent (enviada), partially_received (llegó una parte), received (llegó todo), closed (cerrada) o canceled.
     * <p>
     * Valores: draft, sent, partially_received, received, closed, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * null si no necesita aprobación (o aún no se pide); pending espera, approved o rejected.
     * <p>
     * Valores: pending, approved, rejected.
     */
    @JsonProperty("approval")
    private String approval;

    /**
     * El comentario de quien la aprobó o rechazó.
     */
    @JsonProperty("approval_note")
    private String approvalNote;

    /**
     * El proveedor.
     */
    @JsonProperty("supplier")
    private PurchaseOrderSupplier supplier;

    /**
     * El almacén donde se recibe (whs_…).
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * true si es una compra registrada (POST /v1/direct_purchases): ya pagada, nunca se envía.
     */
    @JsonProperty("direct")
    private Boolean direct;

    /**
     * false cuando no llegará factura (una nota a mano): no es deducible.
     */
    @JsonProperty("invoice_expected")
    private Boolean invoiceExpected;

    /**
     * ISO 4217: sus precios están en ella.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Pesos por unidad de la moneda; null en MXN.
     */
    @JsonProperty("exchange_rate")
    private BigDecimal exchangeRate;

    /**
     * Cuándo debe llegar (AAAA-MM-DD).
     */
    @JsonProperty("expected_date")
    private String expectedDate;

    /**
     * Su nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que se pide.
     */
    @JsonProperty("lines")
    private List<PurchaseOrderLine> lines;

    /**
     * Un descuento a toda la orden, en %.
     */
    @JsonProperty("discount_percent")
    private BigDecimal discountPercent;

    /**
     * Un descuento a toda la orden, en su moneda.
     */
    @JsonProperty("discount_amount")
    private BigDecimal discountAmount;

    /**
     * El ISR que se le retiene, en %.
     */
    @JsonProperty("isr_withholding_rate")
    private BigDecimal isrWithholdingRate;

    /**
     * El IVA que se le retiene, en %.
     */
    @JsonProperty("iva_withholding_rate")
    private BigDecimal ivaWithholdingRate;

    /**
     * Antes de descuentos e impuestos.
     */
    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    /**
     * Su IVA.
     */
    @JsonProperty("tax")
    private BigDecimal tax;

    /**
     * Lo que se paga: menos descuentos, más IEPS e IVA, menos retenciones.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Lo pagado: su anticipo y los pagos no anulados.
     */
    @JsonProperty("amount_paid")
    private BigDecimal amountPaid;

    /**
     * Sin pagar, en parte o pagada.
     * <p>
     * Valores: unpaid, partial, paid.
     */
    @JsonProperty("payment_status")
    private String paymentStatus;

    /**
     * Lo que respondió el proveedor en su página: confirmed, o changes (propuso cambios; POST /v1/purchase_orders/{id}/accept_changes los acepta).
     * <p>
     * Valores: confirmed, changes.
     */
    @JsonProperty("supplier_response")
    private String supplierResponse;

    /**
     * La nota del proveedor con su respuesta.
     */
    @JsonProperty("supplier_note")
    private String supplierNote;

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo se envió.
     */
    @JsonProperty("sent_at")
    private String sentAt;

    /**
     * La última vez que llegó mercancía.
     */
    @JsonProperty("received_at")
    private String receivedAt;

    /**
     * Cuándo se cerró o canceló.
     */
    @JsonProperty("closed_at")
    private String closedAt;

    /**
     * Sus propios datos: hasta 50 llaves de 40 caracteres con valores de texto de hasta 500. No van al CFDI; vuelven en el objeto y en los webhooks.
     */
    @JsonProperty("metadata")
    private Map<String, String> metadata;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public PurchaseOrder setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PurchaseOrder setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseOrder setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PurchaseOrder setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PurchaseOrder setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PurchaseOrder setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Su número, con la serie de Ajustes › Series y folios: OC-12.
     */
    public String getNumber() {
        return number;
    }

    public PurchaseOrder setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * draft (borrador), sent (enviada), partially_received (llegó una parte), received (llegó todo), closed (cerrada) o canceled.
     * <p>
     * Valores: draft, sent, partially_received, received, closed, canceled.
     */
    public String getStatus() {
        return status;
    }

    public PurchaseOrder setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * null si no necesita aprobación (o aún no se pide); pending espera, approved o rejected.
     * <p>
     * Valores: pending, approved, rejected.
     */
    public String getApproval() {
        return approval;
    }

    public PurchaseOrder setApproval(String approval) {
        this.approval = approval;
        return this;
    }

    /**
     * El comentario de quien la aprobó o rechazó.
     */
    public String getApprovalNote() {
        return approvalNote;
    }

    public PurchaseOrder setApprovalNote(String approvalNote) {
        this.approvalNote = approvalNote;
        return this;
    }

    /**
     * El proveedor.
     */
    public PurchaseOrderSupplier getSupplier() {
        return supplier;
    }

    public PurchaseOrder setSupplier(PurchaseOrderSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El almacén donde se recibe (whs_…).
     */
    public String getWarehouse() {
        return warehouse;
    }

    public PurchaseOrder setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * true si es una compra registrada (POST /v1/direct_purchases): ya pagada, nunca se envía.
     */
    public Boolean getDirect() {
        return direct;
    }

    public PurchaseOrder setDirect(Boolean direct) {
        this.direct = direct;
        return this;
    }

    /**
     * false cuando no llegará factura (una nota a mano): no es deducible.
     */
    public Boolean getInvoiceExpected() {
        return invoiceExpected;
    }

    public PurchaseOrder setInvoiceExpected(Boolean invoiceExpected) {
        this.invoiceExpected = invoiceExpected;
        return this;
    }

    /**
     * ISO 4217: sus precios están en ella.
     */
    public String getCurrency() {
        return currency;
    }

    public PurchaseOrder setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Pesos por unidad de la moneda; null en MXN.
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public PurchaseOrder setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setExchangeRate(double exchangeRate) {
        return setExchangeRate(BigDecimal.valueOf(exchangeRate));
    }

    /**
     * Cuándo debe llegar (AAAA-MM-DD).
     */
    public String getExpectedDate() {
        return expectedDate;
    }

    public PurchaseOrder setExpectedDate(String expectedDate) {
        this.expectedDate = expectedDate;
        return this;
    }

    /**
     * Su nota.
     */
    public String getNote() {
        return note;
    }

    public PurchaseOrder setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo que se pide.
     */
    public List<PurchaseOrderLine> getLines() {
        return lines;
    }

    public PurchaseOrder setLines(List<PurchaseOrderLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Un descuento a toda la orden, en %.
     */
    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public PurchaseOrder setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setDiscountPercent(double discountPercent) {
        return setDiscountPercent(BigDecimal.valueOf(discountPercent));
    }

    /**
     * Un descuento a toda la orden, en su moneda.
     */
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public PurchaseOrder setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setDiscountAmount(double discountAmount) {
        return setDiscountAmount(BigDecimal.valueOf(discountAmount));
    }

    /**
     * El ISR que se le retiene, en %.
     */
    public BigDecimal getIsrWithholdingRate() {
        return isrWithholdingRate;
    }

    public PurchaseOrder setIsrWithholdingRate(BigDecimal isrWithholdingRate) {
        this.isrWithholdingRate = isrWithholdingRate;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setIsrWithholdingRate(double isrWithholdingRate) {
        return setIsrWithholdingRate(BigDecimal.valueOf(isrWithholdingRate));
    }

    /**
     * El IVA que se le retiene, en %.
     */
    public BigDecimal getIvaWithholdingRate() {
        return ivaWithholdingRate;
    }

    public PurchaseOrder setIvaWithholdingRate(BigDecimal ivaWithholdingRate) {
        this.ivaWithholdingRate = ivaWithholdingRate;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setIvaWithholdingRate(double ivaWithholdingRate) {
        return setIvaWithholdingRate(BigDecimal.valueOf(ivaWithholdingRate));
    }

    /**
     * Antes de descuentos e impuestos.
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public PurchaseOrder setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setSubtotal(double subtotal) {
        return setSubtotal(BigDecimal.valueOf(subtotal));
    }

    /**
     * Su IVA.
     */
    public BigDecimal getTax() {
        return tax;
    }

    public PurchaseOrder setTax(BigDecimal tax) {
        this.tax = tax;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setTax(double tax) {
        return setTax(BigDecimal.valueOf(tax));
    }

    /**
     * Lo que se paga: menos descuentos, más IEPS e IVA, menos retenciones.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public PurchaseOrder setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Lo pagado: su anticipo y los pagos no anulados.
     */
    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public PurchaseOrder setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
        return this;
    }

    @JsonIgnore
    public PurchaseOrder setAmountPaid(double amountPaid) {
        return setAmountPaid(BigDecimal.valueOf(amountPaid));
    }

    /**
     * Sin pagar, en parte o pagada.
     * <p>
     * Valores: unpaid, partial, paid.
     */
    public String getPaymentStatus() {
        return paymentStatus;
    }

    public PurchaseOrder setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
        return this;
    }

    /**
     * Lo que respondió el proveedor en su página: confirmed, o changes (propuso cambios; POST /v1/purchase_orders/{id}/accept_changes los acepta).
     * <p>
     * Valores: confirmed, changes.
     */
    public String getSupplierResponse() {
        return supplierResponse;
    }

    public PurchaseOrder setSupplierResponse(String supplierResponse) {
        this.supplierResponse = supplierResponse;
        return this;
    }

    /**
     * La nota del proveedor con su respuesta.
     */
    public String getSupplierNote() {
        return supplierNote;
    }

    public PurchaseOrder setSupplierNote(String supplierNote) {
        this.supplierNote = supplierNote;
        return this;
    }

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PurchaseOrder setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo se envió.
     */
    public String getSentAt() {
        return sentAt;
    }

    public PurchaseOrder setSentAt(String sentAt) {
        this.sentAt = sentAt;
        return this;
    }

    /**
     * La última vez que llegó mercancía.
     */
    public String getReceivedAt() {
        return receivedAt;
    }

    public PurchaseOrder setReceivedAt(String receivedAt) {
        this.receivedAt = receivedAt;
        return this;
    }

    /**
     * Cuándo se cerró o canceló.
     */
    public String getClosedAt() {
        return closedAt;
    }

    public PurchaseOrder setClosedAt(String closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    /**
     * Sus propios datos: hasta 50 llaves de 40 caracteres con valores de texto de hasta 500. No van al CFDI; vuelven en el objeto y en los webhooks.
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public PurchaseOrder setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }
}
