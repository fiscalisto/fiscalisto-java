// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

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
     * true (por omisión): pide la ubicación al marcar por teléfono.
     */
    @JsonProperty("ask_location")
    private Boolean askLocation;

    /**
     * true (por omisión): el checador del lugar pide el PIN de cada persona.
     */
    @JsonProperty("kiosk_pin")
    private Boolean kioskPin;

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
     * true (por omisión): pide la ubicación al marcar por teléfono.
     */
    public Boolean getAskLocation() {
        return askLocation;
    }

    public CreateAttendanceSiteParams setAskLocation(Boolean askLocation) {
        this.askLocation = askLocation;
        return this;
    }

    /**
     * true (por omisión): el checador del lugar pide el PIN de cada persona.
     */
    public Boolean getKioskPin() {
        return kioskPin;
    }

    public CreateAttendanceSiteParams setKioskPin(Boolean kioskPin) {
        this.kioskPin = kioskPin;
        return this;
    }
}
