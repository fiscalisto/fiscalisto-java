// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * IssuerEmployerRegistration: IssuerEmployerRegistration.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IssuerEmployerRegistration {
    /**
     * Registro patronal ante el IMSS (11 caracteres).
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
     */
    public String getRegistration() {
        return registration;
    }

    public IssuerEmployerRegistration setRegistration(String registration) {
        this.registration = registration;
        return this;
    }

    /**
     * Etiqueta opcional para identificar la sucursal o centro de trabajo.
     */
    public String getLabel() {
        return label;
    }

    public IssuerEmployerRegistration setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Guía de 5 dígitos de su subdelegación del IMSS.
     */
    public String getImssGuide() {
        return imssGuide;
    }

    public IssuerEmployerRegistration setImssGuide(String imssGuide) {
        this.imssGuide = imssGuide;
        return this;
    }

    /**
     * Prima de riesgo de trabajo de este registro (como fracción).
     */
    public BigDecimal getRiskPremium() {
        return riskPremium;
    }

    public IssuerEmployerRegistration setRiskPremium(BigDecimal riskPremium) {
        this.riskPremium = riskPremium;
        return this;
    }

    @JsonIgnore
    public IssuerEmployerRegistration setRiskPremium(double riskPremium) {
        return setRiskPremium(BigDecimal.valueOf(riskPremium));
    }

    /**
     * true si es el registro patronal principal del emisor.
     */
    public Boolean getIsDefault() {
        return isDefault;
    }

    public IssuerEmployerRegistration setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
        return this;
    }
}
