// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * CreatePosSaleParams: los campos de «Cobrar una venta».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosSaleParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Lo que se vende.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("items")
    private List<CreatePosSaleParamsItem> items;

    /**
     * Cómo se paga; varias si la caja permite pagos divididos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("payments")
    private List<CreatePosSaleParamsPayment> payments;

    /**
     * Descuento a toda la venta, si la caja lo permite.
     */
    @JsonProperty("global_discount")
    private CreatePosSaleParamsGlobalDiscount globalDiscount;

    /**
     * RFC del cliente.
     */
    @JsonProperty("customer_tax_id")
    private String customerTaxId;

    /**
     * Nombre del cliente.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * Correo del cliente.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * Propina, si la caja las acepta.
     */
    @JsonProperty("tip")
    private BigDecimal tip;

    /**
     * Un cupón de las promociones de la caja.
     */
    @JsonProperty("coupon_code")
    private String couponCode;

    /**
     * La cuenta de lealtad que acumula (o canjea) puntos.
     */
    @JsonProperty("loyalty_account_id")
    private String loyaltyAccountId;

    /**
     * Puntos a canjear como descuento.
     */
    @JsonProperty("loyalty_redeem_points")
    private Long loyaltyRedeemPoints;

    /**
     * Manda el ticket a este correo con su liga para facturarlo. En pruebas solo a las personas de su cuenta.
     */
    @JsonProperty("receipt_email")
    private String receiptEmail;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreatePosSaleParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Lo que se vende.
     * <p>
     * Obligatorio.
     */
    public List<CreatePosSaleParamsItem> getItems() {
        return items;
    }

    public CreatePosSaleParams setItems(List<CreatePosSaleParamsItem> items) {
        this.items = items;
        return this;
    }

    /**
     * Cómo se paga; varias si la caja permite pagos divididos.
     * <p>
     * Obligatorio.
     */
    public List<CreatePosSaleParamsPayment> getPayments() {
        return payments;
    }

    public CreatePosSaleParams setPayments(List<CreatePosSaleParamsPayment> payments) {
        this.payments = payments;
        return this;
    }

    /**
     * Descuento a toda la venta, si la caja lo permite.
     */
    public CreatePosSaleParamsGlobalDiscount getGlobalDiscount() {
        return globalDiscount;
    }

    public CreatePosSaleParams setGlobalDiscount(CreatePosSaleParamsGlobalDiscount globalDiscount) {
        this.globalDiscount = globalDiscount;
        return this;
    }

    /**
     * RFC del cliente.
     */
    public String getCustomerTaxId() {
        return customerTaxId;
    }

    public CreatePosSaleParams setCustomerTaxId(String customerTaxId) {
        this.customerTaxId = customerTaxId;
        return this;
    }

    /**
     * Nombre del cliente.
     */
    public String getCustomerName() {
        return customerName;
    }

    public CreatePosSaleParams setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * Correo del cliente.
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    public CreatePosSaleParams setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        return this;
    }

    /**
     * Propina, si la caja las acepta.
     */
    public BigDecimal getTip() {
        return tip;
    }

    public CreatePosSaleParams setTip(BigDecimal tip) {
        this.tip = tip;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParams setTip(double tip) {
        return setTip(BigDecimal.valueOf(tip));
    }

    /**
     * Un cupón de las promociones de la caja.
     */
    public String getCouponCode() {
        return couponCode;
    }

    public CreatePosSaleParams setCouponCode(String couponCode) {
        this.couponCode = couponCode;
        return this;
    }

    /**
     * La cuenta de lealtad que acumula (o canjea) puntos.
     */
    public String getLoyaltyAccountId() {
        return loyaltyAccountId;
    }

    public CreatePosSaleParams setLoyaltyAccountId(String loyaltyAccountId) {
        this.loyaltyAccountId = loyaltyAccountId;
        return this;
    }

    /**
     * Puntos a canjear como descuento.
     */
    public Long getLoyaltyRedeemPoints() {
        return loyaltyRedeemPoints;
    }

    public CreatePosSaleParams setLoyaltyRedeemPoints(Long loyaltyRedeemPoints) {
        this.loyaltyRedeemPoints = loyaltyRedeemPoints;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParams setLoyaltyRedeemPoints(long loyaltyRedeemPoints) {
        return setLoyaltyRedeemPoints(Long.valueOf(loyaltyRedeemPoints));
    }

    /**
     * Manda el ticket a este correo con su liga para facturarlo. En pruebas solo a las personas de su cuenta.
     */
    public String getReceiptEmail() {
        return receiptEmail;
    }

    public CreatePosSaleParams setReceiptEmail(String receiptEmail) {
        this.receiptEmail = receiptEmail;
        return this;
    }
}
