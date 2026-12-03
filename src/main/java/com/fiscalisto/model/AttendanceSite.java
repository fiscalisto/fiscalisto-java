// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * AttendanceSite: Un lugar donde se marca asistencia: una planta, una tienda, una obra.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceSite {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Siempre attendance_site.
     */
    @JsonProperty("object")
    private String object;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su sucursal (brn_…), o null.
     */
    @JsonProperty("branch")
    private String branch;

    /**
     * Su zona horaria (America/Mexico_City…).
     */
    @JsonProperty("zone")
    private String zone;

    /**
     * Su latitud, o null.
     */
    @JsonProperty("latitude")
    private BigDecimal latitude;

    /**
     * Su longitud, o null.
     */
    @JsonProperty("longitude")
    private BigDecimal longitude;

    /**
     * Hasta cuántos metros se puede marcar.
     */
    @JsonProperty("radius_m")
    private Long radiusM;

    /**
     * true si pide la ubicación al marcar por teléfono (rules.location_policy no es off).
     */
    @JsonProperty("ask_location")
    private Boolean askLocation;

    /**
     * true si su checador acepta número y NIP (rules.methods tiene kiosk_pin).
     */
    @JsonProperty("kiosk_pin")
    private Boolean kioskPin;

    /**
     * Sus propias formas de checar, o null: las de la empresa.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * Su propia regla de ubicación, o null: la de la empresa.
     * <p>
     * Valores: off, flag, block.
     */
    @JsonProperty("location_policy")
    private String locationPolicy;

    /**
     * Su propia foto al checar, o null: la de la empresa.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Sus propias horas para marcas sin conexión, o null: las de la empresa.
     */
    @JsonProperty("offline_hours")
    private Long offlineHours;

    /**
     * Las reglas que aplican ahí: las suyas, si no las de la empresa.
     */
    @JsonProperty("rules")
    private AttendanceSiteRules rules;

    /**
     * Su propia tolerancia de retardo, o null: la de la empresa.
     */
    @JsonProperty("tolerance_minutes")
    private Long toleranceMinutes;

    /**
     * Su propia tolerancia de horas extra, o null: la de la empresa.
     */
    @JsonProperty("overtime_tolerance_minutes")
    private Long overtimeToleranceMinutes;

    /**
     * Su propia tolerancia de salida anticipada, o null: la de la empresa.
     */
    @JsonProperty("early_leave_tolerance_minutes")
    private Long earlyLeaveToleranceMinutes;

    /**
     * Su propio redondeo de marcas (0, 5, 10 o 15), o null: el de la empresa.
     */
    @JsonProperty("round_minutes")
    private Long roundMinutes;

    /**
     * Su propia dirección del redondeo, o null: la de la empresa.
     * <p>
     * Valores: nearest, company, employee.
     */
    @JsonProperty("round_mode")
    private String roundMode;

    /**
     * Las tolerancias y el redondeo que aplican ahí: los suyos, si no los de la empresa.
     */
    @JsonProperty("calculation_rules")
    private AttendanceSiteCalculationRules calculationRules;

    /**
     * El enlace de su checador (tableta), o null si no tiene.
     */
    @JsonProperty("kiosk_url")
    private String kioskUrl;

    /**
     * true si está archivado.
     */
    @JsonProperty("archived")
    private Boolean archived;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public AttendanceSite setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendanceSite setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre attendance_site.
     */
    public String getObject() {
        return object;
    }

    public AttendanceSite setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public AttendanceSite setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Su sucursal (brn_…), o null.
     */
    public String getBranch() {
        return branch;
    }

    public AttendanceSite setBranch(String branch) {
        this.branch = branch;
        return this;
    }

    /**
     * Su zona horaria (America/Mexico_City…).
     */
    public String getZone() {
        return zone;
    }

    public AttendanceSite setZone(String zone) {
        this.zone = zone;
        return this;
    }

    /**
     * Su latitud, o null.
     */
    public BigDecimal getLatitude() {
        return latitude;
    }

    public AttendanceSite setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setLatitude(double latitude) {
        return setLatitude(BigDecimal.valueOf(latitude));
    }

    /**
     * Su longitud, o null.
     */
    public BigDecimal getLongitude() {
        return longitude;
    }

    public AttendanceSite setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setLongitude(double longitude) {
        return setLongitude(BigDecimal.valueOf(longitude));
    }

    /**
     * Hasta cuántos metros se puede marcar.
     */
    public Long getRadiusM() {
        return radiusM;
    }

    public AttendanceSite setRadiusM(Long radiusM) {
        this.radiusM = radiusM;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setRadiusM(long radiusM) {
        return setRadiusM(Long.valueOf(radiusM));
    }

    /**
     * true si pide la ubicación al marcar por teléfono (rules.location_policy no es off).
     */
    public Boolean getAskLocation() {
        return askLocation;
    }

    public AttendanceSite setAskLocation(Boolean askLocation) {
        this.askLocation = askLocation;
        return this;
    }

    /**
     * true si su checador acepta número y NIP (rules.methods tiene kiosk_pin).
     */
    public Boolean getKioskPin() {
        return kioskPin;
    }

    public AttendanceSite setKioskPin(Boolean kioskPin) {
        this.kioskPin = kioskPin;
        return this;
    }

    /**
     * Sus propias formas de checar, o null: las de la empresa.
     */
    public List<String> getMethods() {
        return methods;
    }

    public AttendanceSite setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * Su propia regla de ubicación, o null: la de la empresa.
     * <p>
     * Valores: off, flag, block.
     */
    public String getLocationPolicy() {
        return locationPolicy;
    }

    public AttendanceSite setLocationPolicy(String locationPolicy) {
        this.locationPolicy = locationPolicy;
        return this;
    }

    /**
     * Su propia foto al checar, o null: la de la empresa.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public AttendanceSite setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }

    /**
     * Sus propias horas para marcas sin conexión, o null: las de la empresa.
     */
    public Long getOfflineHours() {
        return offlineHours;
    }

    public AttendanceSite setOfflineHours(Long offlineHours) {
        this.offlineHours = offlineHours;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setOfflineHours(long offlineHours) {
        return setOfflineHours(Long.valueOf(offlineHours));
    }

    /**
     * Las reglas que aplican ahí: las suyas, si no las de la empresa.
     */
    public AttendanceSiteRules getRules() {
        return rules;
    }

    public AttendanceSite setRules(AttendanceSiteRules rules) {
        this.rules = rules;
        return this;
    }

    /**
     * Su propia tolerancia de retardo, o null: la de la empresa.
     */
    public Long getToleranceMinutes() {
        return toleranceMinutes;
    }

    public AttendanceSite setToleranceMinutes(Long toleranceMinutes) {
        this.toleranceMinutes = toleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setToleranceMinutes(long toleranceMinutes) {
        return setToleranceMinutes(Long.valueOf(toleranceMinutes));
    }

    /**
     * Su propia tolerancia de horas extra, o null: la de la empresa.
     */
    public Long getOvertimeToleranceMinutes() {
        return overtimeToleranceMinutes;
    }

    public AttendanceSite setOvertimeToleranceMinutes(Long overtimeToleranceMinutes) {
        this.overtimeToleranceMinutes = overtimeToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setOvertimeToleranceMinutes(long overtimeToleranceMinutes) {
        return setOvertimeToleranceMinutes(Long.valueOf(overtimeToleranceMinutes));
    }

    /**
     * Su propia tolerancia de salida anticipada, o null: la de la empresa.
     */
    public Long getEarlyLeaveToleranceMinutes() {
        return earlyLeaveToleranceMinutes;
    }

    public AttendanceSite setEarlyLeaveToleranceMinutes(Long earlyLeaveToleranceMinutes) {
        this.earlyLeaveToleranceMinutes = earlyLeaveToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setEarlyLeaveToleranceMinutes(long earlyLeaveToleranceMinutes) {
        return setEarlyLeaveToleranceMinutes(Long.valueOf(earlyLeaveToleranceMinutes));
    }

    /**
     * Su propio redondeo de marcas (0, 5, 10 o 15), o null: el de la empresa.
     */
    public Long getRoundMinutes() {
        return roundMinutes;
    }

    public AttendanceSite setRoundMinutes(Long roundMinutes) {
        this.roundMinutes = roundMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSite setRoundMinutes(long roundMinutes) {
        return setRoundMinutes(Long.valueOf(roundMinutes));
    }

    /**
     * Su propia dirección del redondeo, o null: la de la empresa.
     * <p>
     * Valores: nearest, company, employee.
     */
    public String getRoundMode() {
        return roundMode;
    }

    public AttendanceSite setRoundMode(String roundMode) {
        this.roundMode = roundMode;
        return this;
    }

    /**
     * Las tolerancias y el redondeo que aplican ahí: los suyos, si no los de la empresa.
     */
    public AttendanceSiteCalculationRules getCalculationRules() {
        return calculationRules;
    }

    public AttendanceSite setCalculationRules(AttendanceSiteCalculationRules calculationRules) {
        this.calculationRules = calculationRules;
        return this;
    }

    /**
     * El enlace de su checador (tableta), o null si no tiene.
     */
    public String getKioskUrl() {
        return kioskUrl;
    }

    public AttendanceSite setKioskUrl(String kioskUrl) {
        this.kioskUrl = kioskUrl;
        return this;
    }

    /**
     * true si está archivado.
     */
    public Boolean getArchived() {
        return archived;
    }

    public AttendanceSite setArchived(Boolean archived) {
        this.archived = archived;
        return this;
    }
}
