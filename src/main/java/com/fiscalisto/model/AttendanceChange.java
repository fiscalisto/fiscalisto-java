// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.Map;

/**
 * AttendanceChange: Una entrada del historial de cambios de Asistencia: quién cambió qué, cuándo y por qué. Nadie la puede cambiar ni borrar.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceChange {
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
     * Siempre attendance_change.
     */
    @JsonProperty("object")
    private String object;

    /**
     * Cuándo se hizo el cambio (UTC).
     */
    @JsonProperty("at")
    private String at;

    /**
     * El empleado al que toca (emp_…), o null si es una regla de la empresa.
     */
    @JsonProperty("employee")
    private StringOr<Employee> employee;

    /**
     * Su nombre, o null.
     */
    @JsonProperty("name")
    private String name;

    /**
     * El día que toca, AAAA-MM-DD, o null.
     */
    @JsonProperty("date")
    private String date;

    /**
     * El tipo de cambio: marks, days (notas de día), overtime, requests (correcciones pedidas), weeks (semanas confirmadas), rules o kiosks.
     * <p>
     * Valores: marks, days, overtime, requests, weeks, rules, kiosks.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Qué cambió.
     * <p>
     * Valores: mark, day, overtime, settings, site, person, kiosk, week, request, shift.
     */
    @JsonProperty("entity")
    private String entity;

    /**
     * Qué se hizo (add, void, restore, set, clear, approve, reject, update…).
     */
    @JsonProperty("action")
    private String action;

    /**
     * El cambio en una frase, como en la app.
     */
    @JsonProperty("text")
    private String text;

    /**
     * Cómo estaba, o null.
     */
    @JsonProperty("before")
    private Map<String, Object> before;

    /**
     * Cómo quedó, o null.
     */
    @JsonProperty("after")
    private Map<String, Object> after;

    /**
     * Por qué, o null.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Quién lo hizo (su nombre, o API), o null.
     */
    @JsonProperty("by")
    private String by;

    /**
     * Desde dónde: app, api, employee (desde su enlace) o system (automático).
     * <p>
     * Valores: app, api, employee, system.
     */
    @JsonProperty("source")
    private String source;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public AttendanceChange setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendanceChange setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre attendance_change.
     */
    public String getObject() {
        return object;
    }

    public AttendanceChange setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Cuándo se hizo el cambio (UTC).
     */
    public String getAt() {
        return at;
    }

    public AttendanceChange setAt(String at) {
        this.at = at;
        return this;
    }

    /**
     * El empleado al que toca (emp_…), o null si es una regla de la empresa.
     */
    public StringOr<Employee> getEmployee() {
        return employee;
    }

    public AttendanceChange setEmployee(StringOr<Employee> employee) {
        this.employee = employee;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public AttendanceChange setEmployee(String id) {
        return setEmployee(StringOr.<Employee>id(id));
    }

    @JsonIgnore
    public AttendanceChange setEmployee(Employee employee) {
        return setEmployee(StringOr.of(employee));
    }

    /**
     * Su nombre, o null.
     */
    public String getName() {
        return name;
    }

    public AttendanceChange setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El día que toca, AAAA-MM-DD, o null.
     */
    public String getDate() {
        return date;
    }

    public AttendanceChange setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * El tipo de cambio: marks, days (notas de día), overtime, requests (correcciones pedidas), weeks (semanas confirmadas), rules o kiosks.
     * <p>
     * Valores: marks, days, overtime, requests, weeks, rules, kiosks.
     */
    public String getKind() {
        return kind;
    }

    public AttendanceChange setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Qué cambió.
     * <p>
     * Valores: mark, day, overtime, settings, site, person, kiosk, week, request, shift.
     */
    public String getEntity() {
        return entity;
    }

    public AttendanceChange setEntity(String entity) {
        this.entity = entity;
        return this;
    }

    /**
     * Qué se hizo (add, void, restore, set, clear, approve, reject, update…).
     */
    public String getAction() {
        return action;
    }

    public AttendanceChange setAction(String action) {
        this.action = action;
        return this;
    }

    /**
     * El cambio en una frase, como en la app.
     */
    public String getText() {
        return text;
    }

    public AttendanceChange setText(String text) {
        this.text = text;
        return this;
    }

    /**
     * Cómo estaba, o null.
     */
    public Map<String, Object> getBefore() {
        return before;
    }

    public AttendanceChange setBefore(Map<String, Object> before) {
        this.before = before;
        return this;
    }

    /**
     * Cómo quedó, o null.
     */
    public Map<String, Object> getAfter() {
        return after;
    }

    public AttendanceChange setAfter(Map<String, Object> after) {
        this.after = after;
        return this;
    }

    /**
     * Por qué, o null.
     */
    public String getReason() {
        return reason;
    }

    public AttendanceChange setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Quién lo hizo (su nombre, o API), o null.
     */
    public String getBy() {
        return by;
    }

    public AttendanceChange setBy(String by) {
        this.by = by;
        return this;
    }

    /**
     * Desde dónde: app, api, employee (desde su enlace) o system (automático).
     * <p>
     * Valores: app, api, employee, system.
     */
    public String getSource() {
        return source;
    }

    public AttendanceChange setSource(String source) {
        this.source = source;
        return this;
    }
}
