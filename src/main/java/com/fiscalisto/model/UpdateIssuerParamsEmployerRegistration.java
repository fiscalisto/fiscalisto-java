// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateIssuerParamsEmployerRegistration: UpdateIssuerParamsEmployerRegistration.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateIssuerParamsEmployerRegistration {
    /**
     * Registro patronal ante el IMSS (11 caracteres).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("registration")
    private String registration;

    /**
     * Etiqueta opcional para identificar la sucursal o centro de trabajo.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Guía de 5 dígitos de su subdelegación del IMSS.
     */
    @JsonProperty("imss_guide")
    private String imssGuide;

    /**
     * Prima de riesgo de trabajo de este registro (como fracción).
     */
    @JsonProperty("risk_premium")
    private BigDecimal riskPremium;

    /**
     * true si es el registro patronal principal del emisor.
     */
    @JsonProperty("is_default")
    private Boolean isDefault;

    /**
     * Registro patronal ante el IMSS (11 caracteres).
     * <p>
     * Obligatorio.
     */
    public String getRegistration() {
        return registration;
    }

    public UpdateIssuerParamsEmployerRegistration setRegistration(String registration) {
        this.registration = registration;
        return this;
    }

    /**
     * Etiqueta opcional para identificar la sucursal o centro de trabajo.
     */
    public String getLabel() {
        return label;
    }

    public UpdateIssuerParamsEmployerRegistration setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Guía de 5 dígitos de su subdelegación del IMSS.
     */
    public String getImssGuide() {
        return imssGuide;
    }

    public UpdateIssuerParamsEmployerRegistration setImssGuide(String imssGuide) {
        this.imssGuide = imssGuide;
        return this;
    }

    /**
     * Prima de riesgo de trabajo de este registro (como fracción).
     */
    public BigDecimal getRiskPremium() {
        return riskPremium;
    }

    public UpdateIssuerParamsEmployerRegistration setRiskPremium(BigDecimal riskPremium) {
        this.riskPremium = riskPremium;
        return this;
    }

    @JsonIgnore
    public UpdateIssuerParamsEmployerRegistration setRiskPremium(double riskPremium) {
        return setRiskPremium(BigDecimal.valueOf(riskPremium));
    }

    /**
     * true si es el registro patronal principal del emisor.
     */
    public Boolean getIsDefault() {
        return isDefault;
    }

    public UpdateIssuerParamsEmployerRegistration setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }
}
