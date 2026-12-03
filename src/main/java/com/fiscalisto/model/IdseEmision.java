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
 * IdseEmision: Emisión mensual (EMA) y bimestral (EBA) descargada del IDSE con confronta en vivo.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmision {
    /**
     * Identificador de la emisión (ide_…).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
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
     * Mes de la emisión en formato AAAA-MM.
     */
    @JsonProperty("period")
    private String period;

    /**
     * Registro patronal principal del periodo.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Total mensual (EMA) sumado entre los registros patronales del periodo.
     */
    @JsonProperty("ema_total")
    private BigDecimal emaTotal;

    /**
     * Total bimestral (EBA, RCV e Infonavit) cuando el mes cierra bimestre.
     */
    @JsonProperty("eba_total")
    private BigDecimal ebaTotal;

    /**
     * Trabajadores únicos facturados por el IMSS en el periodo.
     */
    @JsonProperty("workers")
    private Long workers;

    /**
     * true si la confronta también revisó créditos Infonavit contra la EBA.
     */
    @JsonProperty("infonavit_checked")
    private Boolean infonavitChecked;

    /**
     * Trabajadores con al menos una diferencia entre el IMSS y la nómina.
     */
    @JsonProperty("differences_count")
    private Long differencesCount;

    /**
     * Confronta en vivo entre la emisión del IMSS y los empleados actuales.
     */
    @JsonProperty("differences")
    private List<IdseEmisionDifference> differences;

    /**
     * Desglose por registro patronal y sus archivos descargables.
     */
    @JsonProperty("registrations")
    private List<IdseEmisionRegistration> registrations;

    /**
     * Última actualización de la emisión.
     */
    @JsonProperty("updated_at")
    private String updatedAt;

    /**
     * Identificador de la emisión (ide_…).
     */
    public String getId() {
        return id;
    }

    public IdseEmision setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseEmision setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public IdseEmision setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IdseEmision setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseEmision setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IdseEmision setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Mes de la emisión en formato AAAA-MM.
     */
    public String getPeriod() {
        return period;
    }

    public IdseEmision setPeriod(String period) {
        this.period = period;
        return this;
    }

    /**
     * Registro patronal principal del periodo.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public IdseEmision setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Total mensual (EMA) sumado entre los registros patronales del periodo.
     */
    public BigDecimal getEmaTotal() {
        return emaTotal;
    }

    public IdseEmision setEmaTotal(BigDecimal emaTotal) {
        this.emaTotal = emaTotal;
        return this;
    }

    @JsonIgnore
    public IdseEmision setEmaTotal(double emaTotal) {
        return setEmaTotal(BigDecimal.valueOf(emaTotal));
    }

    /**
     * Total bimestral (EBA, RCV e Infonavit) cuando el mes cierra bimestre.
     */
    public BigDecimal getEbaTotal() {
        return ebaTotal;
    }

    public IdseEmision setEbaTotal(BigDecimal ebaTotal) {
        this.ebaTotal = ebaTotal;
        return this;
    }

    @JsonIgnore
    public IdseEmision setEbaTotal(double ebaTotal) {
        return setEbaTotal(BigDecimal.valueOf(ebaTotal));
    }

    /**
     * Trabajadores únicos facturados por el IMSS en el periodo.
     */
    public Long getWorkers() {
        return workers;
    }

    public IdseEmision setWorkers(Long workers) {
        this.workers = workers;
        return this;
    }

    @JsonIgnore
    public IdseEmision setWorkers(long workers) {
        return setWorkers(Long.valueOf(workers));
    }

    /**
     * true si la confronta también revisó créditos Infonavit contra la EBA.
     */
    public Boolean getInfonavitChecked() {
        return infonavitChecked;
    }

    public IdseEmision setInfonavitChecked(Boolean infonavitChecked) {
        this.infonavitChecked = infonavitChecked;
        return this;
    }

    /**
     * Trabajadores con al menos una diferencia entre el IMSS y la nómina.
     */
    public Long getDifferencesCount() {
        return differencesCount;
    }

    public IdseEmision setDifferencesCount(Long differencesCount) {
        this.differencesCount = differencesCount;
        return this;
    }

    @JsonIgnore
    public IdseEmision setDifferencesCount(long differencesCount) {
        return setDifferencesCount(Long.valueOf(differencesCount));
    }

    /**
     * Confronta en vivo entre la emisión del IMSS y los empleados actuales.
     */
    public List<IdseEmisionDifference> getDifferences() {
        return differences;
    }

    public IdseEmision setDifferences(List<IdseEmisionDifference> differences) {
        this.differences = differences;
        return this;
    }

    /**
     * Desglose por registro patronal y sus archivos descargables.
     */
    public List<IdseEmisionRegistration> getRegistrations() {
        return registrations;
    }

    public IdseEmision setRegistrations(List<IdseEmisionRegistration> registrations) {
        this.registrations = registrations;
        return this;
    }

    /**
     * Última actualización de la emisión.
     */
    public String getUpdatedAt() {
        return updatedAt;
    }

    public IdseEmision setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
}
