// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AttendanceKiosk: Una tableta que pidió ser el checador de un lugar (Reloj checador › Checadores): espera con un código hasta que se aprueba, y se puede dar de baja.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceKiosk {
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
     * Siempre attendance_kiosk.
     */
    @JsonProperty("object")
    private String object;

    /**
     * Su lugar (ast_…).
     */
    @JsonProperty("site")
    private String site;

    /**
     * El nombre de su lugar.
     */
    @JsonProperty("place")
    private String place;

    /**
     * Su nombre, o null si aún espera aprobación.
     */
    @JsonProperty("name")
    private String name;

    /**
     * pending (espera aprobación con code), approved (funciona) o revoked (dado de baja).
     * <p>
     * Valores: pending, approved, revoked.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Los seis números que muestra mientras espera (duran 30 minutos), o null.
     */
    @JsonProperty("code")
    private String code;

    /**
     * El navegador de la tableta, o null.
     */
    @JsonProperty("user_agent")
    private String userAgent;

    /**
     * Cuándo pidió ser checador.
     */
    @JsonProperty("requested_at")
    private String requestedAt;

    /**
     * Cuándo se aprobó, o null.
     */
    @JsonProperty("approved_at")
    private String approvedAt;

    /**
     * Quién lo aprobó, o null.
     */
    @JsonProperty("approved_by")
    private String approvedBy;

    /**
     * Cuándo se dio de baja, o null.
     */
    @JsonProperty("revoked_at")
    private String revokedAt;

    /**
     * La última vez que se usó, o null.
     */
    @JsonProperty("last_seen_at")
    private String lastSeenAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public AttendanceKiosk setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendanceKiosk setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre attendance_kiosk.
     */
    public String getObject() {
        return object;
    }

    public AttendanceKiosk setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Su lugar (ast_…).
     */
    public String getSite() {
        return site;
    }

    public AttendanceKiosk setSite(String site) {
        this.site = site;
        return this;
    }

    /**
     * El nombre de su lugar.
     */
    public String getPlace() {
        return place;
    }

    public AttendanceKiosk setPlace(String place) {
        this.place = place;
        return this;
    }

    /**
     * Su nombre, o null si aún espera aprobación.
     */
    public String getName() {
        return name;
    }

    public AttendanceKiosk setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * pending (espera aprobación con code), approved (funciona) o revoked (dado de baja).
     * <p>
     * Valores: pending, approved, revoked.
     */
    public String getStatus() {
        return status;
    }

    public AttendanceKiosk setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Los seis números que muestra mientras espera (duran 30 minutos), o null.
     */
    public String getCode() {
        return code;
    }

    public AttendanceKiosk setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * El navegador de la tableta, o null.
     */
    public String getUserAgent() {
        return userAgent;
    }

    public AttendanceKiosk setUserAgent(String userAgent) {
        this.userAgent = userAgent;
        return this;
    }

    /**
     * Cuándo pidió ser checador.
     */
    public String getRequestedAt() {
        return requestedAt;
    }

    public AttendanceKiosk setRequestedAt(String requestedAt) {
        this.requestedAt = requestedAt;
        return this;
    }

    /**
     * Cuándo se aprobó, o null.
     */
    public String getApprovedAt() {
        return approvedAt;
    }

    public AttendanceKiosk setApprovedAt(String approvedAt) {
        this.approvedAt = approvedAt;
        return this;
    }

    /**
     * Quién lo aprobó, o null.
     */
    public String getApprovedBy() {
        return approvedBy;
    }

    public AttendanceKiosk setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    /**
     * Cuándo se dio de baja, o null.
     */
    public String getRevokedAt() {
        return revokedAt;
    }

    public AttendanceKiosk setRevokedAt(String revokedAt) {
        this.revokedAt = revokedAt;
        return this;
    }

    /**
     * La última vez que se usó, o null.
     */
    public String getLastSeenAt() {
        return lastSeenAt;
    }

    public AttendanceKiosk setLastSeenAt(String lastSeenAt) {
        this.lastSeenAt = lastSeenAt;
        return this;
    }
}
