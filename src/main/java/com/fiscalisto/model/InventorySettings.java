// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;

/**
 * InventorySettings: La configuración del inventario (Inventario › Configurar inventario): sus funciones y reglas son de toda la empresa; el método de valuación, de cada emisor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class InventorySettings {
    /**
     * Siempre inventory_settings.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true si el inventario está encendido.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * Las funciones encendidas (ver POST /v1/inventory_settings).
     */
    @JsonProperty("features")
    private List<String> features;

    /**
     * Al facturar más de lo que hay: warn, allow o block.
     * <p>
     * Valores: allow, warn, block.
     */
    @JsonProperty("negative_stock")
    private String negativeStock;

    /**
     * Desde cuánto (pesos) un ajuste espera aprobación con approvals encendido; null: todos.
     */
    @JsonProperty("approval_over")
    private BigDecimal approvalOver;

    /**
     * A quién se avisa cuando un producto baja de su mínimo.
     */
    @JsonProperty("low_stock_emails")
    private List<String> lowStockEmails;

    /**
     * Cómo se valúan las salidas del emisor: average (costo promedio) o fifo (PEPS).
     * <p>
     * Valores: average, fifo.
     */
    @JsonProperty("valuation_method")
    private String valuationMethod;

    /**
     * Siempre inventory_settings.
     */
    public String getObject() {
        return object;
    }

    public InventorySettings setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public InventorySettings setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public InventorySettings setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public InventorySettings setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public InventorySettings setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true si el inventario está encendido.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public InventorySettings setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * Las funciones encendidas (ver POST /v1/inventory_settings).
     */
    public List<String> getFeatures() {
        return features;
    }

    public InventorySettings setFeatures(List<String> features) {
        this.features = features;
        return this;
    }

    /**
     * Al facturar más de lo que hay: warn, allow o block.
     * <p>
     * Valores: allow, warn, block.
     */
    public String getNegativeStock() {
        return negativeStock;
    }

    public InventorySettings setNegativeStock(String negativeStock) {
        this.negativeStock = negativeStock;
        return this;
    }

    /**
     * Desde cuánto (pesos) un ajuste espera aprobación con approvals encendido; null: todos.
     */
    public BigDecimal getApprovalOver() {
        return approvalOver;
    }

    public InventorySettings setApprovalOver(BigDecimal approvalOver) {
        this.approvalOver = approvalOver;
        return this;
    }

    @JsonIgnore
    public InventorySettings setApprovalOver(double approvalOver) {
        return setApprovalOver(BigDecimal.valueOf(approvalOver));
    }

    /**
     * A quién se avisa cuando un producto baja de su mínimo.
     */
    public List<String> getLowStockEmails() {
        return lowStockEmails;
    }

    public InventorySettings setLowStockEmails(List<String> lowStockEmails) {
        this.lowStockEmails = lowStockEmails;
        return this;
    }

    /**
     * Cómo se valúan las salidas del emisor: average (costo promedio) o fifo (PEPS).
     * <p>
     * Valores: average, fifo.
     */
    public String getValuationMethod() {
        return valuationMethod;
    }

    public InventorySettings setValuationMethod(String valuationMethod) {
        this.valuationMethod = valuationMethod;
        return this;
    }
}
