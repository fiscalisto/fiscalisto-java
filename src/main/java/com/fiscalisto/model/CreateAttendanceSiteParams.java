// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * CreateAttendanceSiteParams: los campos de «Crear un lugar de asistencia».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateAttendanceSiteParams {
    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nombre: «Planta Norte».
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su sucursal (brn_…), o null.
     */
    @JsonProperty("branch")
    private String branch;

    /**
     * Su zona horaria (America/Mexico_City, America/Cancun, America/Tijuana…). Por omisión la de su sucursal o la de la empresa.
     * <p>
     * Valores: America/Mexico_City, America/Cancun, America/Hermosillo, America/Mazatlan, America/Tijuana, America/Chihuahua, America/Ciudad_Juarez, America/Matamoros.
     */
    @JsonProperty("zone")
    private String zone;

    /**
     * Su latitud; con longitude, las marcas por teléfono deben ser cerca.
     */
    @JsonProperty("latitude")
    private BigDecimal latitude;

    /**
     * Su longitud.
     */
    @JsonProperty("longitude")
    private BigDecimal longitude;

    /**
     * Hasta cuántos metros de ahí se puede marcar (30 a 5,000). Por omisión 150.
     */
    @JsonProperty("radius_m")
    private Long radiusM;

    /**
     * false: no pide la ubicación al marcar por teléfono (location_policy off en este lugar); true la vuelve a pedir. Mejor use location_policy.
     */
    @JsonProperty("ask_location")
    private Boolean askLocation;

    /**
     * false quita el NIP de las formas de checar de este lugar; true lo agrega. Mejor use methods.
     */
    @JsonProperty("kiosk_pin")
    private Boolean kioskPin;

    /**
     * Sus propias formas de checar (kiosk_qr, printed_qr, kiosk_pin, remote); null: las de la empresa.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * Su propia regla de ubicación (off, flag, block); null: la de la empresa.
     * <p>
     * Valores: off, flag, block.
     */
    @JsonProperty("location_policy")
    private String locationPolicy;

    /**
     * Su propia foto al checar (off, optional, required); null: la de la empresa. Pedir foto necesita el aviso de privacidad aceptado.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Sus propias horas para aceptar una marca sin conexión (0 a 168); null: las de la empresa.
     */
    @JsonProperty("offline_hours")
    private Long offlineHours;

    /**
     * Su propia tolerancia de retardo (0 a 60); null: la de la empresa.
     */
    @JsonProperty("tolerance_minutes")
    private Long toleranceMinutes;

    /**
     * Su propia tolerancia de horas extra (0 a 60); null: la de la empresa.
     */
    @JsonProperty("overtime_tolerance_minutes")
    private Long overtimeToleranceMinutes;

    /**
     * Su propia tolerancia de salida anticipada (0 a 60); null: la de la empresa.
     */
    @JsonProperty("early_leave_tolerance_minutes")
    private Long earlyLeaveToleranceMinutes;

    /**
     * Su propio redondeo de marcas (0, 5, 10 o 15); null: el de la empresa.
     */
    @JsonProperty("round_minutes")
    private Long roundMinutes;

    /**
     * Su propia dirección del redondeo (nearest, company, employee); null: la de la empresa. Aviso: redondear a favor de la empresa (company) puede quitarle al trabajador tiempo que sí trabajó; consúltelo con su abogado laboral.
     * <p>
     * Valores: nearest, company, employee.
     */
    @JsonProperty("round_mode")
    private String roundMode;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateAttendanceSiteParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nombre: «Planta Norte».
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public CreateAttendanceSiteParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Su sucursal (brn_…), o null.
     */
    public String getBranch() {
        return branch;
    }

    public CreateAttendanceSiteParams setBranch(String branch) {
        this.branch = branch;
        return this;
    }

    /**
     * Su zona horaria (America/Mexico_City, America/Cancun, America/Tijuana…). Por omisión la de su sucursal o la de la empresa.
     * <p>
     * Valores: America/Mexico_City, America/Cancun, America/Hermosillo, America/Mazatlan, America/Tijuana, America/Chihuahua, America/Ciudad_Juarez, America/Matamoros.
     */
    public String getZone() {
        return zone;
    }

    public CreateAttendanceSiteParams setZone(String zone) {
        this.zone = zone;
        return this;
    }

    /**
     * Su latitud; con longitude, las marcas por teléfono deben ser cerca.
     */
    public BigDecimal getLatitude() {
        return latitude;
    }

    public CreateAttendanceSiteParams setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setLatitude(double latitude) {
        return setLatitude(BigDecimal.valueOf(latitude));
    }

    /**
     * Su longitud.
     */
    public BigDecimal getLongitude() {
        return longitude;
    }

    public CreateAttendanceSiteParams setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setLongitude(double longitude) {
        return setLongitude(BigDecimal.valueOf(longitude));
    }

    /**
     * Hasta cuántos metros de ahí se puede marcar (30 a 5,000). Por omisión 150.
     */
    public Long getRadiusM() {
        return radiusM;
    }

    public CreateAttendanceSiteParams setRadiusM(Long radiusM) {
        this.radiusM = radiusM;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setRadiusM(long radiusM) {
        return setRadiusM(Long.valueOf(radiusM));
    }

    /**
     * false: no pide la ubicación al marcar por teléfono (location_policy off en este lugar); true la vuelve a pedir. Mejor use location_policy.
     */
    public Boolean getAskLocation() {
        return askLocation;
    }

    public CreateAttendanceSiteParams setAskLocation(Boolean askLocation) {
        this.askLocation = askLocation;
        return this;
    }

    /**
     * false quita el NIP de las formas de checar de este lugar; true lo agrega. Mejor use methods.
     */
    public Boolean getKioskPin() {
        return kioskPin;
    }

    public CreateAttendanceSiteParams setKioskPin(Boolean kioskPin) {
        this.kioskPin = kioskPin;
        return this;
    }

    /**
     * Sus propias formas de checar (kiosk_qr, printed_qr, kiosk_pin, remote); null: las de la empresa.
     */
    public List<String> getMethods() {
        return methods;
    }

    public CreateAttendanceSiteParams setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * Su propia regla de ubicación (off, flag, block); null: la de la empresa.
     * <p>
     * Valores: off, flag, block.
     */
    public String getLocationPolicy() {
        return locationPolicy;
    }

    public CreateAttendanceSiteParams setLocationPolicy(String locationPolicy) {
        this.locationPolicy = locationPolicy;
        return this;
    }

    /**
     * Su propia foto al checar (off, optional, required); null: la de la empresa. Pedir foto necesita el aviso de privacidad aceptado.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public CreateAttendanceSiteParams setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }

    /**
     * Sus propias horas para aceptar una marca sin conexión (0 a 168); null: las de la empresa.
     */
    public Long getOfflineHours() {
        return offlineHours;
    }

    public CreateAttendanceSiteParams setOfflineHours(Long offlineHours) {
        this.offlineHours = offlineHours;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setOfflineHours(long offlineHours) {
        return setOfflineHours(Long.valueOf(offlineHours));
    }

    /**
     * Su propia tolerancia de retardo (0 a 60); null: la de la empresa.
     */
    public Long getToleranceMinutes() {
        return toleranceMinutes;
    }

    public CreateAttendanceSiteParams setToleranceMinutes(Long toleranceMinutes) {
        this.toleranceMinutes = toleranceMinutes;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setToleranceMinutes(long toleranceMinutes) {
        return setToleranceMinutes(Long.valueOf(toleranceMinutes));
    }

    /**
     * Su propia tolerancia de horas extra (0 a 60); null: la de la empresa.
     */
    public Long getOvertimeToleranceMinutes() {
        return overtimeToleranceMinutes;
    }

    public CreateAttendanceSiteParams setOvertimeToleranceMinutes(Long overtimeToleranceMinutes) {
        this.overtimeToleranceMinutes = overtimeToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setOvertimeToleranceMinutes(long overtimeToleranceMinutes) {
        return setOvertimeToleranceMinutes(Long.valueOf(overtimeToleranceMinutes));
    }

    /**
     * Su propia tolerancia de salida anticipada (0 a 60); null: la de la empresa.
     */
    public Long getEarlyLeaveToleranceMinutes() {
        return earlyLeaveToleranceMinutes;
    }

    public CreateAttendanceSiteParams setEarlyLeaveToleranceMinutes(Long earlyLeaveToleranceMinutes) {
        this.earlyLeaveToleranceMinutes = earlyLeaveToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setEarlyLeaveToleranceMinutes(long earlyLeaveToleranceMinutes) {
        return setEarlyLeaveToleranceMinutes(Long.valueOf(earlyLeaveToleranceMinutes));
    }

    /**
     * Su propio redondeo de marcas (0, 5, 10 o 15); null: el de la empresa.
     */
    public Long getRoundMinutes() {
        return roundMinutes;
    }

    public CreateAttendanceSiteParams setRoundMinutes(Long roundMinutes) {
        this.roundMinutes = roundMinutes;
        return this;
    }

    @JsonIgnore
    public CreateAttendanceSiteParams setRoundMinutes(long roundMinutes) {
        return setRoundMinutes(Long.valueOf(roundMinutes));
    }

    /**
     * Su propia dirección del redondeo (nearest, company, employee); null: la de la empresa. Aviso: redondear a favor de la empresa (company) puede quitarle al trabajador tiempo que sí trabajó; consúltelo con su abogado laboral.
     * <p>
     * Valores: nearest, company, employee.
     */
    public String getRoundMode() {
        return roundMode;
    }

    public CreateAttendanceSiteParams setRoundMode(String roundMode) {
        this.roundMode = roundMode;
        return this;
    }
}
