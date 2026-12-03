// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * AttendanceRequest: Una corrección que un empleado pidió desde su enlace (Asistencia › Registro › Correcciones pedidas): espera a que se apruebe o se rechace.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceRequest {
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
     * Siempre attendance_request.
     */
    @JsonProperty("object")
    private String object;

    /**
     * Quién la pidió (emp_…).
     */
    @JsonProperty("employee")
    private StringOr<Employee> employee;

    /**
     * Su nombre, o null.
     */
    @JsonProperty("name")
    private String name;

    /**
     * El día de la marca, AAAA-MM-DD.
     */
    @JsonProperty("date")
    private String date;

    /**
     * in: entrada; out: salida.
     * <p>
     * Valores: in, out.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * La hora pedida (UTC).
     */
    @JsonProperty("at")
    private String at;

    /**
     * La hora pedida en el lugar, HH:MM.
     */
    @JsonProperty("time")
    private String time;

    /**
     * forgot (olvidó marcar), wrong (marcó mal: cambia mark) o elsewhere (trabajó en otro lugar).
     * <p>
     * Valores: forgot, wrong, elsewhere.
     */
    @JsonProperty("type")
    private String type;

    /**
     * La marca que está mal (atm_…), con type wrong.
     */
    @JsonProperty("mark")
    private String mark;

    /**
     * Por qué la pide, en sus palabras.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * pending (espera respuesta), approved o rejected.
     * <p>
     * Valores: pending, approved, rejected.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Cuándo la pidió.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo se resolvió, o null.
     */
    @JsonProperty("resolved_at")
    private String resolvedAt;

    /**
     * Quién la resolvió, o null.
     */
    @JsonProperty("resolved_by")
    private String resolvedBy;

    /**
     * El comentario al resolverla (el empleado lo ve), o null.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * La marca que se hizo al aprobarla (atm_…), o null.
     */
    @JsonProperty("result_mark")
    private String resultMark;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public AttendanceRequest setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendanceRequest setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre attendance_request.
     */
    public String getObject() {
        return object;
    }

    public AttendanceRequest setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Quién la pidió (emp_…).
     */
    public StringOr<Employee> getEmployee() {
        return employee;
    }

    public AttendanceRequest setEmployee(StringOr<Employee> employee) {
        this.employee = employee;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public AttendanceRequest setEmployee(String id) {
        return setEmployee(StringOr.<Employee>id(id));
    }

    @JsonIgnore
    public AttendanceRequest setEmployee(Employee employee) {
        return setEmployee(StringOr.of(employee));
    }

    /**
     * Su nombre, o null.
     */
    public String getName() {
        return name;
    }

    public AttendanceRequest setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El día de la marca, AAAA-MM-DD.
     */
    public String getDate() {
        return date;
    }

    public AttendanceRequest setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * in: entrada; out: salida.
     * <p>
     * Valores: in, out.
     */
    public String getKind() {
        return kind;
    }

    public AttendanceRequest setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * La hora pedida (UTC).
     */
    public String getAt() {
        return at;
    }

    public AttendanceRequest setAt(String at) {
        this.at = at;
        return this;
    }

    /**
     * La hora pedida en el lugar, HH:MM.
     */
    public String getTime() {
        return time;
    }

    public AttendanceRequest setTime(String time) {
        this.time = time;
        return this;
    }

    /**
     * forgot (olvidó marcar), wrong (marcó mal: cambia mark) o elsewhere (trabajó en otro lugar).
     * <p>
     * Valores: forgot, wrong, elsewhere.
     */
    public String getType() {
        return type;
    }

    public AttendanceRequest setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * La marca que está mal (atm_…), con type wrong.
     */
    public String getMark() {
        return mark;
    }

    public AttendanceRequest setMark(String mark) {
        this.mark = mark;
        return this;
    }

    /**
     * Por qué la pide, en sus palabras.
     */
    public String getReason() {
        return reason;
    }

    public AttendanceRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * pending (espera respuesta), approved o rejected.
     * <p>
     * Valores: pending, approved, rejected.
     */
    public String getStatus() {
        return status;
    }

    public AttendanceRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Cuándo la pidió.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public AttendanceRequest setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo se resolvió, o null.
     */
    public String getResolvedAt() {
        return resolvedAt;
    }

    public AttendanceRequest setResolvedAt(String resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    /**
     * Quién la resolvió, o null.
     */
    public String getResolvedBy() {
        return resolvedBy;
    }

    public AttendanceRequest setResolvedBy(String resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    /**
     * El comentario al resolverla (el empleado lo ve), o null.
     */
    public String getComment() {
        return comment;
    }

    public AttendanceRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }

    /**
     * La marca que se hizo al aprobarla (atm_…), o null.
     */
    public String getResultMark() {
        return resultMark;
    }

    public AttendanceRequest setResultMark(String resultMark) {
        this.resultMark = resultMark;
        return this;
    }
}
