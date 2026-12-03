// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * IdseEmisionRegistration: IdseEmisionRegistration.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionRegistration {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Registro patronal ante el IMSS (RegistroPatronal), 11 caracteres. Necesario para timbrar nómina.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Clave de subdelegación de 2 dígitos leída de la emisión.
     */
    @JsonProperty("subdelegacion")
    private String subdelegacion;

    /**
     * Prima de riesgo de trabajo (fracción) leída de la emisión EMA.
     */
    @JsonProperty("risk_premium")
    private BigDecimal riskPremium;

    /**
     * Total mensual (EMA) de este registro patronal.
     */
    @JsonProperty("ema_total")
    private BigDecimal emaTotal;

    /**
     * Total bimestral (EBA) de este registro patronal.
     */
    @JsonProperty("eba_total")
    private BigDecimal ebaTotal;

    /**
     * Trabajadores en la emisión de este registro patronal.
     */
    @JsonProperty("workers")
    private Long workers;

    /**
     * Archivos originales descargables de este registro patronal.
     */
    @JsonProperty("files")
    private List<IdseEmisionRegistrationFile> files;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public IdseEmisionRegistration setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Registro patronal ante el IMSS (RegistroPatronal), 11 caracteres. Necesario para timbrar nómina.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public IdseEmisionRegistration setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Clave de subdelegación de 2 dígitos leída de la emisión.
     */
    public String getSubdelegacion() {
        return subdelegacion;
    }

    public IdseEmisionRegistration setSubdelegacion(String subdelegacion) {
        this.subdelegacion = subdelegacion;
        return this;
    }

    /**
     * Prima de riesgo de trabajo (fracción) leída de la emisión EMA.
     */
    public BigDecimal getRiskPremium() {
        return riskPremium;
    }

    public IdseEmisionRegistration setRiskPremium(BigDecimal riskPremium) {
        this.riskPremium = riskPremium;
        return this;
    }

    @JsonIgnore
    public IdseEmisionRegistration setRiskPremium(double riskPremium) {
        return setRiskPremium(BigDecimal.valueOf(riskPremium));
    }

    /**
     * Total mensual (EMA) de este registro patronal.
     */
    public BigDecimal getEmaTotal() {
        return emaTotal;
    }

    public IdseEmisionRegistration setEmaTotal(BigDecimal emaTotal) {
        this.emaTotal = emaTotal;
        return this;
    }

    @JsonIgnore
    public IdseEmisionRegistration setEmaTotal(double emaTotal) {
        return setEmaTotal(BigDecimal.valueOf(emaTotal));
    }

    /**
     * Total bimestral (EBA) de este registro patronal.
     */
    public BigDecimal getEbaTotal() {
        return ebaTotal;
    }

    public IdseEmisionRegistration setEbaTotal(BigDecimal ebaTotal) {
        this.ebaTotal = ebaTotal;
        return this;
    }

    @JsonIgnore
    public IdseEmisionRegistration setEbaTotal(double ebaTotal) {
        return setEbaTotal(BigDecimal.valueOf(ebaTotal));
    }

    /**
     * Trabajadores en la emisión de este registro patronal.
     */
    public Long getWorkers() {
        return workers;
    }

    public IdseEmisionRegistration setWorkers(Long workers) {
        this.workers = workers;
        return this;
    }

    @JsonIgnore
    public IdseEmisionRegistration setWorkers(long workers) {
        return setWorkers(Long.valueOf(workers));
    }

    /**
     * Archivos originales descargables de este registro patronal.
     */
    public List<IdseEmisionRegistrationFile> getFiles() {
        return files;
    }

    public IdseEmisionRegistration setFiles(List<IdseEmisionRegistrationFile> files) {
        this.files = files;
        return this;
    }
}
