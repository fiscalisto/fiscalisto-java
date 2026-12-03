// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * UpdateInventorySettingsParams: los campos de «Cambiar la configuración del inventario».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInventorySettingsParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Las funciones encendidas (las que no mande se apagan): warehouses (varios almacenes y traspasos), lots, serials, variants, kits, production, units, counts, reservations, bins, landed_costs, approvals (aprobar ajustes) y custom_fields. Las de Inventario avanzado piden ese plan.
     */
    @JsonProperty("features")
    private List<String> features;

    /**
     * Al facturar más de lo que hay: warn (avisar y timbrar), allow (permitir sin avisar) o block (no permitir).
     * <p>
     * Valores: allow, warn, block.
     */
    @JsonProperty("negative_stock")
    private String negativeStock;

    /**
     * Con approvals encendido, los ajustes que valen más de esto (en pesos) esperan aprobación; null: todos.
     */
    @JsonProperty("approval_over")
    private BigDecimal approvalOver;

    /**
     * A quién avisar cuando un producto baja de su mínimo, hasta 10 correos.
     */
    @JsonProperty("low_stock_emails")
    private List<String> lowStockEmails;

    /**
     * Cómo se valúan las salidas de este emisor: average (costo promedio) o fifo (PEPS). Con movimientos, la ley (LISR art. 41) lo mantiene cinco ejercicios.
     * <p>
     * Valores: average, fifo.
     */
    @JsonProperty("valuation_method")
    private String valuationMethod;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateInventorySettingsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Las funciones encendidas (las que no mande se apagan): warehouses (varios almacenes y traspasos), lots, serials, variants, kits, production, units, counts, reservations, bins, landed_costs, approvals (aprobar ajustes) y custom_fields. Las de Inventario avanzado piden ese plan.
     */
    public List<String> getFeatures() {
        return features;
    }

    public UpdateInventorySettingsParams setFeatures(List<String> features) {
        this.features = features;
        return this;
    }

    /**
     * Al facturar más de lo que hay: warn (avisar y timbrar), allow (permitir sin avisar) o block (no permitir).
     * <p>
     * Valores: allow, warn, block.
     */
    public String getNegativeStock() {
        return negativeStock;
    }

    public UpdateInventorySettingsParams setNegativeStock(String negativeStock) {
        this.negativeStock = negativeStock;
        return this;
    }

    /**
     * Con approvals encendido, los ajustes que valen más de esto (en pesos) esperan aprobación; null: todos.
     */
    public BigDecimal getApprovalOver() {
        return approvalOver;
    }

    public UpdateInventorySettingsParams setApprovalOver(BigDecimal approvalOver) {
        this.approvalOver = approvalOver;
        return this;
    }

    @JsonIgnore
    public UpdateInventorySettingsParams setApprovalOver(double approvalOver) {
        return setApprovalOver(BigDecimal.valueOf(approvalOver));
    }

    /**
     * A quién avisar cuando un producto baja de su mínimo, hasta 10 correos.
     */
    public List<String> getLowStockEmails() {
        return lowStockEmails;
    }

    public UpdateInventorySettingsParams setLowStockEmails(List<String> lowStockEmails) {
        this.lowStockEmails = lowStockEmails;
        return this;
    }

    /**
     * Cómo se valúan las salidas de este emisor: average (costo promedio) o fifo (PEPS). Con movimientos, la ley (LISR art. 41) lo mantiene cinco ejercicios.
     * <p>
     * Valores: average, fifo.
     */
    public String getValuationMethod() {
        return valuationMethod;
    }

    public UpdateInventorySettingsParams setValuationMethod(String valuationMethod) {
        this.valuationMethod = valuationMethod;
        return this;
    }
}
