// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PayrollProvisionRegistration: PayrollProvisionRegistration.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PayrollProvisionRegistration {
    /**
     * Registro patronal ante el IMSS (11 caracteres).
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Etiqueta opcional para identificar la sucursal o centro de trabajo.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Prima de riesgo de trabajo de este registro (como fracción).
     */
    @JsonProperty("employer_risk_premium")
    private BigDecimal employerRiskPremium;

    /**
     * true si la prima de riesgo de este registro fue guardada explícitamente.
     */
    @JsonProperty("employer_risk_premium_saved")
    private Boolean employerRiskPremiumSaved;

    /**
     * Prima de riesgo de trabajo (fracción) leída de la emisión EMA.
     */
    @JsonProperty("emision_risk_premium")
    private BigDecimal emisionRiskPremium;

    /**
     * Trabajadores en la emisión de este registro patronal.
     */
    @JsonProperty("employees_count")
    private Long employeesCount;

    /**
     * Cuotas patronales al IMSS de este registro patronal.
     */
    @JsonProperty("imss")
    private BigDecimal imss;

    /**
     * Retiro y cesantía y vejez de este registro patronal.
     */
    @JsonProperty("sar")
    private BigDecimal sar;

    /**
     * Aportación al Infonavit de este registro patronal.
     */
    @JsonProperty("infonavit")
    private BigDecimal infonavit;

    /**
     * Registro patronal ante el IMSS (11 caracteres).
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public PayrollProvisionRegistration setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Etiqueta opcional para identificar la sucursal o centro de trabajo.
     */
    public String getLabel() {
        return label;
    }

    public PayrollProvisionRegistration setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Prima de riesgo de trabajo de este registro (como fracción).
     */
    public BigDecimal getEmployerRiskPremium() {
        return employerRiskPremium;
    }

    public PayrollProvisionRegistration setEmployerRiskPremium(BigDecimal employerRiskPremium) {
        this.employerRiskPremium = employerRiskPremium;
        return this;
    }

    @JsonIgnore
    public PayrollProvisionRegistration setEmployerRiskPremium(double employerRiskPremium) {
        return setEmployerRiskPremium(BigDecimal.valueOf(employerRiskPremium));
    }

    /**
     * true si la prima de riesgo de este registro fue guardada explícitamente.
     */
    public Boolean getEmployerRiskPremiumSaved() {
        return employerRiskPremiumSaved;
    }

    public PayrollProvisionRegistration setEmployerRiskPremiumSaved(Boolean employerRiskPremiumSaved) {
        this.employerRiskPremiumSaved = employerRiskPremiumSaved;
        return this;
    }

    /**
     * Prima de riesgo de trabajo (fracción) leída de la emisión EMA.
     */
    public BigDecimal getEmisionRiskPremium() {
        return emisionRiskPremium;
    }

    public PayrollProvisionRegistration setEmisionRiskPremium(BigDecimal emisionRiskPremium) {
        this.emisionRiskPremium = emisionRiskPremium;
        return this;
    }

    @JsonIgnore
    public PayrollProvisionRegistration setEmisionRiskPremium(double emisionRiskPremium) {
        return setEmisionRiskPremium(BigDecimal.valueOf(emisionRiskPremium));
    }

    /**
     * Trabajadores en la emisión de este registro patronal.
     */
    public Long getEmployeesCount() {
        return employeesCount;
    }

    public PayrollProvisionRegistration setEmployeesCount(Long employeesCount) {
        this.employeesCount = employeesCount;
        return this;
    }

    @JsonIgnore
    public PayrollProvisionRegistration setEmployeesCount(long employeesCount) {
        return setEmployeesCount(Long.valueOf(employeesCount));
    }

    /**
     * Cuotas patronales al IMSS de este registro patronal.
     */
    public BigDecimal getImss() {
        return imss;
    }

    public PayrollProvisionRegistration setImss(BigDecimal imss) {
        this.imss = imss;
        return this;
    }

    @JsonIgnore
    public PayrollProvisionRegistration setImss(double imss) {
        return setImss(BigDecimal.valueOf(imss));
    }

    /**
     * Retiro y cesantía y vejez de este registro patronal.
     */
    public BigDecimal getSar() {
        return sar;
    }

    public PayrollProvisionRegistration setSar(BigDecimal sar) {
        this.sar = sar;
        return this;
    }

    @JsonIgnore
    public PayrollProvisionRegistration setSar(double sar) {
        return setSar(BigDecimal.valueOf(sar));
    }

    /**
     * Aportación al Infonavit de este registro patronal.
     */
    public BigDecimal getInfonavit() {
        return infonavit;
    }

    public PayrollProvisionRegistration setInfonavit(BigDecimal infonavit) {
        this.infonavit = infonavit;
        return this;
    }

    @JsonIgnore
    public PayrollProvisionRegistration setInfonavit(double infonavit) {
        return setInfonavit(BigDecimal.valueOf(infonavit));
    }
}
