// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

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
     * true si pide la ubicación al marcar por teléfono.
     */
    @JsonProperty("ask_location")
    private Boolean askLocation;

    /**
     * true si su checador pide el PIN de cada persona.
     */
    @JsonProperty("kiosk_pin")
    private Boolean kioskPin;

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
     * true si pide la ubicación al marcar por teléfono.
     */
    public Boolean getAskLocation() {
        return askLocation;
    }

    public AttendanceSite setAskLocation(Boolean askLocation) {
        this.askLocation = askLocation;
        return this;
    }

    /**
     * true si su checador pide el PIN de cada persona.
     */
    public Boolean getKioskPin() {
        return kioskPin;
    }

    public AttendanceSite setKioskPin(Boolean kioskPin) {
        this.kioskPin = kioskPin;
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
