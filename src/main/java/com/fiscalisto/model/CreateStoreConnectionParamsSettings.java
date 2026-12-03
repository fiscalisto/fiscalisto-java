// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * CreateStoreConnectionParamsSettings: Cómo se vuelve ticket cada pedido.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateStoreConnectionParamsSettings {
    /**
     * c_ClaveProdServ de lo que vende (8 dígitos).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("product_key")
    private String productKey;

    /**
     * c_ClaveUnidad. Por omisión, la de la clave del producto.
     */
    @JsonProperty("unit_key")
    private String unitKey;

    /**
     * Tasa de IVA incluida en los precios. Por omisión 0.16; también como número (0.16 o 16).
     * <p>
     * Valores: 0, 0.16, 0.08, exento.
     */
    @JsonProperty("iva")
    private String iva;

    /**
     * El concepto de cada ticket. Por omisión, el pedido y sus artículos («Pedido 1001: Playera (2), Gorra»).
     */
    @JsonProperty("description")
    private String description;

    /**
     * Lo que va antes del número del pedido en el folio del ticket. Por omisión SHOP- o ML-.
     */
    @JsonProperty("folio_prefix")
    private String folioPrefix;

    /**
     * c_FormaPago cuando la forma de pago del pedido no está en payment_forms. Por omisión 04 (Shopify) o 31 (Mercado Libre).
     */
    @JsonProperty("payment_form")
    private String paymentForm;

    /**
     * c_FormaPago por pasarela de Shopify (shopify_payments, paypal, manual…) o tipo de pago de Mercado Libre y Mercado Pago (credit_card, debit_card, account_money, ticket, bank_transfer), o de Conekta y Openpay (credit_card, debit_card, cash, spei).
     */
    @JsonProperty("payment_forms")
    private Map<String, String> paymentForms;

    /**
     * Mercado Libre: timbrar en cuanto se paga si el comprador dejó sus datos fiscales completos. Por omisión true.
     */
    @JsonProperty("auto_invoice")
    private Boolean autoInvoice;

    /**
     * WooCommerce, Tiendanube, Mercado Pago, Conekta y Openpay: mandar al comprador el enlace para facturar (WooCommerce, como nota al cliente del pedido; los demás, por correo, cuando la plataforma da su correo). Por omisión true.
     */
    @JsonProperty("notify_buyer")
    private Boolean notifyBuyer;

    /**
     * c_ClaveProdServ de lo que vende (8 dígitos).
     * <p>
     * Obligatorio.
     */
    public String getProductKey() {
        return productKey;
    }

    public CreateStoreConnectionParamsSettings setProductKey(String productKey) {
        this.productKey = productKey;
        return this;
    }

    /**
     * c_ClaveUnidad. Por omisión, la de la clave del producto.
     */
    public String getUnitKey() {
        return unitKey;
    }

    public CreateStoreConnectionParamsSettings setUnitKey(String unitKey) {
        this.unitKey = unitKey;
        return this;
    }

    /**
     * Tasa de IVA incluida en los precios. Por omisión 0.16; también como número (0.16 o 16).
     * <p>
     * Valores: 0, 0.16, 0.08, exento.
     */
    public String getIva() {
        return iva;
    }

    public CreateStoreConnectionParamsSettings setIva(String iva) {
        this.iva = iva;
        return this;
    }

    /**
     * El concepto de cada ticket. Por omisión, el pedido y sus artículos («Pedido 1001: Playera (2), Gorra»).
     */
    public String getDescription() {
        return description;
    }

    public CreateStoreConnectionParamsSettings setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Lo que va antes del número del pedido en el folio del ticket. Por omisión SHOP- o ML-.
     */
    public String getFolioPrefix() {
        return folioPrefix;
    }

    public CreateStoreConnectionParamsSettings setFolioPrefix(String folioPrefix) {
        this.folioPrefix = folioPrefix;
        return this;
    }

    /**
     * c_FormaPago cuando la forma de pago del pedido no está en payment_forms. Por omisión 04 (Shopify) o 31 (Mercado Libre).
     */
    public String getPaymentForm() {
        return paymentForm;
    }

    public CreateStoreConnectionParamsSettings setPaymentForm(String paymentForm) {
        this.paymentForm = paymentForm;
        return this;
    }

    /**
     * c_FormaPago por pasarela de Shopify (shopify_payments, paypal, manual…) o tipo de pago de Mercado Libre y Mercado Pago (credit_card, debit_card, account_money, ticket, bank_transfer), o de Conekta y Openpay (credit_card, debit_card, cash, spei).
     */
    public Map<String, String> getPaymentForms() {
        return paymentForms;
    }

    public CreateStoreConnectionParamsSettings setPaymentForms(Map<String, String> paymentForms) {
        this.paymentForms = paymentForms;
        return this;
    }

    /**
     * Mercado Libre: timbrar en cuanto se paga si el comprador dejó sus datos fiscales completos. Por omisión true.
     */
    public Boolean getAutoInvoice() {
        return autoInvoice;
    }

    public CreateStoreConnectionParamsSettings setAutoInvoice(Boolean autoInvoice) {
        this.autoInvoice = autoInvoice;
        return this;
    }

    /**
     * WooCommerce, Tiendanube, Mercado Pago, Conekta y Openpay: mandar al comprador el enlace para facturar (WooCommerce, como nota al cliente del pedido; los demás, por correo, cuando la plataforma da su correo). Por omisión true.
     */
    public Boolean getNotifyBuyer() {
        return notifyBuyer;
    }

    public CreateStoreConnectionParamsSettings setNotifyBuyer(Boolean notifyBuyer) {
        this.notifyBuyer = notifyBuyer;
        return this;
    }
}
