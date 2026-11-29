// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateInvoiceParamsDetallista: Complemento Detallista 1.3.1 (sector retail, esquema AMC 8.1).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsDetallista {
    /**
     * Estado del documento Detallista (documentStatus): ORIGINAL, COPY, REEMPLAZA o DELETE.
     * <p>
     * Valores: ORIGINAL, COPY, REEMPLAZA, DELETE.
     */
    @JsonProperty("document_status")
    private String documentStatus;

    /**
     * Número de orden de compra (orderIdentification / referenceIdentification ON).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("order_number")
    private String orderNumber;

    /**
     * Fecha de la orden de compra (ReferenceDate), AAAA-MM-DD.
     */
    @JsonProperty("order_date")
    private String orderDate;

    /**
     * Folio de recepción o entrega (DeliveryNote / referenceIdentification).
     */
    @JsonProperty("delivery_note")
    private String deliveryNote;

    /**
     * Fecha de recepción o entrega (DeliveryNote / ReferenceDate), AAAA-MM-DD.
     */
    @JsonProperty("delivery_date")
    private String deliveryDate;

    /**
     * GLN del comprador (buyer / gln), 13 dígitos GS1.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("buyer_gln")
    private String buyerGln;

    /**
     * Departamento o contacto del comprador (buyer / contactInformation).
     */
    @JsonProperty("buyer_contact")
    private String buyerContact;

    /**
     * GLN del proveedor (seller / gln), 13 dígitos GS1.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("seller_gln")
    private String sellerGln;

    /**
     * Número de proveedor asignado por el comprador (alternatePartyIdentification).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("seller_id")
    private String sellerId;

    /**
     * GLN del lugar de entrega (shipTo / gln), 13 dígitos GS1.
     */
    @JsonProperty("ship_to_gln")
    private String shipToGln;

    /**
     * Nombre del lugar de entrega (shipTo / nameAndAddress / name).
     */
    @JsonProperty("ship_to_name")
    private String shipToName;

    /**
     * Plazo de pago en días (paymentTerms).
     */
    @JsonProperty("payment_days")
    private Long paymentDays;

    /**
     * Códigos de barras GTIN (8 a 14 dígitos) por concepto, en el orden de items.
     */
    @JsonProperty("line_gtins")
    private List<String> lineGtins;

    /**
     * Estado del documento Detallista (documentStatus): ORIGINAL, COPY, REEMPLAZA o DELETE.
     * <p>
     * Valores: ORIGINAL, COPY, REEMPLAZA, DELETE.
     */
    public String getDocumentStatus() {
        return documentStatus;
    }

    public UpdateInvoiceParamsDetallista setDocumentStatus(String documentStatus) {
        this.documentStatus = documentStatus;
        return this;
    }

    /**
     * Número de orden de compra (orderIdentification / referenceIdentification ON).
     * <p>
     * Obligatorio.
     */
    public String getOrderNumber() {
        return orderNumber;
    }

    public UpdateInvoiceParamsDetallista setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
        return this;
    }

    /**
     * Fecha de la orden de compra (ReferenceDate), AAAA-MM-DD.
     */
    public String getOrderDate() {
        return orderDate;
    }

    public UpdateInvoiceParamsDetallista setOrderDate(String orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    /**
     * Folio de recepción o entrega (DeliveryNote / referenceIdentification).
     */
    public String getDeliveryNote() {
        return deliveryNote;
    }

    public UpdateInvoiceParamsDetallista setDeliveryNote(String deliveryNote) {
        this.deliveryNote = deliveryNote;
        return this;
    }

    /**
     * Fecha de recepción o entrega (DeliveryNote / ReferenceDate), AAAA-MM-DD.
     */
    public String getDeliveryDate() {
        return deliveryDate;
    }

    public UpdateInvoiceParamsDetallista setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
        return this;
    }

    /**
     * GLN del comprador (buyer / gln), 13 dígitos GS1.
     * <p>
     * Obligatorio.
     */
    public String getBuyerGln() {
        return buyerGln;
    }

    public UpdateInvoiceParamsDetallista setBuyerGln(String buyerGln) {
        this.buyerGln = buyerGln;
        return this;
    }

    /**
     * Departamento o contacto del comprador (buyer / contactInformation).
     */
    public String getBuyerContact() {
        return buyerContact;
    }

    public UpdateInvoiceParamsDetallista setBuyerContact(String buyerContact) {
        this.buyerContact = buyerContact;
        return this;
    }

    /**
     * GLN del proveedor (seller / gln), 13 dígitos GS1.
     * <p>
     * Obligatorio.
     */
    public String getSellerGln() {
        return sellerGln;
    }

    public UpdateInvoiceParamsDetallista setSellerGln(String sellerGln) {
        this.sellerGln = sellerGln;
        return this;
    }

    /**
     * Número de proveedor asignado por el comprador (alternatePartyIdentification).
     * <p>
     * Obligatorio.
     */
    public String getSellerId() {
        return sellerId;
    }

    public UpdateInvoiceParamsDetallista setSellerId(String sellerId) {
        this.sellerId = sellerId;
        return this;
    }

    /**
     * GLN del lugar de entrega (shipTo / gln), 13 dígitos GS1.
     */
    public String getShipToGln() {
        return shipToGln;
    }

    public UpdateInvoiceParamsDetallista setShipToGln(String shipToGln) {
        this.shipToGln = shipToGln;
        return this;
    }

    /**
     * Nombre del lugar de entrega (shipTo / nameAndAddress / name).
     */
    public String getShipToName() {
        return shipToName;
    }

    public UpdateInvoiceParamsDetallista setShipToName(String shipToName) {
        this.shipToName = shipToName;
        return this;
    }

    /**
     * Plazo de pago en días (paymentTerms).
     */
    public Long getPaymentDays() {
        return paymentDays;
    }

    public UpdateInvoiceParamsDetallista setPaymentDays(Long paymentDays) {
        this.paymentDays = paymentDays;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsDetallista setPaymentDays(long paymentDays) {
        return setPaymentDays(Long.valueOf(paymentDays));
    }

    /**
     * Códigos de barras GTIN (8 a 14 dígitos) por concepto, en el orden de items.
     */
    public List<String> getLineGtins() {
        return lineGtins;
    }

    public UpdateInvoiceParamsDetallista setLineGtins(List<String> lineGtins) {
        this.lineGtins = lineGtins;
        return this;
    }
}
