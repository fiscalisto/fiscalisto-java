// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * AttendanceRefusal: Una marca que el Reloj checador rechazó por sus reglas (Reloj checador › Marcas rechazadas): no cuenta, queda para revisar.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceRefusal {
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
     * Siempre attendance_refusal.
     */
    @JsonProperty("object")
    private String object;

    /**
     * Quién quiso marcar (emp_…), o null si no se supo.
     */
    @JsonProperty("employee")
    private StringOr<Employee> employee;

    /**
     * Su nombre, o null.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Cuándo quiso marcar (UTC).
     */
    @JsonProperty("at")
    private String at;

    /**
     * El día, AAAA-MM-DD en la hora del lugar.
     */
    @JsonProperty("date")
    private String date;

    /**
     * La hora en el lugar, HH:MM.
     */
    @JsonProperty("time")
    private String time;

    /**
     * El lugar (ast_…), o null.
     */
    @JsonProperty("site")
    private String site;

    /**
     * El nombre del lugar, o null.
     */
    @JsonProperty("place")
    private String place;

    /**
     * El checador aprobado (akc_…), o null.
     */
    @JsonProperty("kiosk")
    private String kiosk;

    /**
     * Cómo quiso marcar.
     * <p>
     * Valores: kiosk_qr, kiosk_pin, printed_qr, remote, manual, api.
     */
    @JsonProperty("method")
    private String method;

    /**
     * Por qué se rechazó: method (esa forma de checar no está permitida), far (fuera del radio), no_location (sin ubicación), photo (sin foto) o kiosk (checador no aprobado).
     * <p>
     * Valores: method, far, no_location, photo, kiosk.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Lo que vio la persona.
     */
    @JsonProperty("message")
    private String message;

    /**
     * A cuántos metros del lugar estaba, o null.
     */
    @JsonProperty("distance_m")
    private BigDecimal distanceM;

    /**
     * La precisión de su ubicación en metros, o null.
     */
    @JsonProperty("accuracy_m")
    private BigDecimal accuracyM;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public AttendanceRefusal setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendanceRefusal setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre attendance_refusal.
     */
    public String getObject() {
        return object;
    }

    public AttendanceRefusal setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Quién quiso marcar (emp_…), o null si no se supo.
     */
    public StringOr<Employee> getEmployee() {
        return employee;
    }

    public AttendanceRefusal setEmployee(StringOr<Employee> employee) {
        this.employee = employee;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public AttendanceRefusal setEmployee(String id) {
        return setEmployee(StringOr.<Employee>id(id));
    }

    @JsonIgnore
    public AttendanceRefusal setEmployee(Employee employee) {
        return setEmployee(StringOr.of(employee));
    }

    /**
     * Su nombre, o null.
     */
    public String getName() {
        return name;
    }

    public AttendanceRefusal setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Cuándo quiso marcar (UTC).
     */
    public String getAt() {
        return at;
    }

    public AttendanceRefusal setAt(String at) {
        this.at = at;
        return this;
    }

    /**
     * El día, AAAA-MM-DD en la hora del lugar.
     */
    public String getDate() {
        return date;
    }

    public AttendanceRefusal setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * La hora en el lugar, HH:MM.
     */
    public String getTime() {
        return time;
    }

    public AttendanceRefusal setTime(String time) {
        this.time = time;
        return this;
    }

    /**
     * El lugar (ast_…), o null.
     */
    public String getSite() {
        return site;
    }

    public AttendanceRefusal setSite(String site) {
        this.site = site;
        return this;
    }

    /**
     * El nombre del lugar, o null.
     */
    public String getPlace() {
        return place;
    }

    public AttendanceRefusal setPlace(String place) {
        this.place = place;
        return this;
    }

    /**
     * El checador aprobado (akc_…), o null.
     */
    public String getKiosk() {
        return kiosk;
    }

    public AttendanceRefusal setKiosk(String kiosk) {
        this.kiosk = kiosk;
        return this;
    }

    /**
     * Cómo quiso marcar.
     * <p>
     * Valores: kiosk_qr, kiosk_pin, printed_qr, remote, manual, api.
     */
    public String getMethod() {
        return method;
    }

    public AttendanceRefusal setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Por qué se rechazó: method (esa forma de checar no está permitida), far (fuera del radio), no_location (sin ubicación), photo (sin foto) o kiosk (checador no aprobado).
     * <p>
     * Valores: method, far, no_location, photo, kiosk.
     */
    public String getReason() {
        return reason;
    }

    public AttendanceRefusal setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Lo que vio la persona.
     */
    public String getMessage() {
        return message;
    }

    public AttendanceRefusal setMessage(String message) {
        this.message = message;
        return this;
    }

    /**
     * A cuántos metros del lugar estaba, o null.
     */
    public BigDecimal getDistanceM() {
        return distanceM;
    }

    public AttendanceRefusal setDistanceM(BigDecimal distanceM) {
        this.distanceM = distanceM;
        return this;
    }

    @JsonIgnore
    public AttendanceRefusal setDistanceM(double distanceM) {
        return setDistanceM(BigDecimal.valueOf(distanceM));
    }

    /**
     * La precisión de su ubicación en metros, o null.
     */
    public BigDecimal getAccuracyM() {
        return accuracyM;
    }

    public AttendanceRefusal setAccuracyM(BigDecimal accuracyM) {
        this.accuracyM = accuracyM;
        return this;
    }

    @JsonIgnore
    public AttendanceRefusal setAccuracyM(double accuracyM) {
        return setAccuracyM(BigDecimal.valueOf(accuracyM));
    }
}
