// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * AttendancePerson: Cómo marca asistencia un empleado: su lugar, su horario y su rol de turnos.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendancePerson {
    /**
     * Siempre attendance_person.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El empleado (emp_…).
     */
    @JsonProperty("employee")
    private StringOr<Employee> employee;

    /**
     * Dónde marca (ast_…), o null: en cualquier lugar.
     */
    @JsonProperty("site")
    private String site;

    /**
     * true si tiene horario propio; false: el de la empresa.
     */
    @JsonProperty("own_schedule")
    private Boolean ownSchedule;

    /**
     * Su horario de domingo a sábado; null es descanso.
     */
    @JsonProperty("schedule")
    private List<AttendancePersonScheduleItem> schedule;

    /**
     * Su rol de turnos (atr_…), o null.
     */
    @JsonProperty("rotation")
    private String rotation;

    /**
     * El día en que cae el primer día del rol, o null.
     */
    @JsonProperty("rotation_start")
    private String rotationStart;

    /**
     * true si puede marcar fuera de su lugar (home office).
     */
    @JsonProperty("remote_allowed")
    private Boolean remoteAllowed;

    /**
     * Sus propias formas de checar, o null: las de su lugar.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * Su propia foto al checar, o null: la de su lugar.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Las reglas que le aplican en su lugar.
     */
    @JsonProperty("rules")
    private AttendancePersonRules rules;

    /**
     * true si ya tiene su enlace para marcar.
     */
    @JsonProperty("has_link")
    private Boolean hasLink;

    /**
     * Siempre attendance_person.
     */
    public String getObject() {
        return object;
    }

    public AttendancePerson setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendancePerson setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El empleado (emp_…).
     */
    public StringOr<Employee> getEmployee() {
        return employee;
    }

    public AttendancePerson setEmployee(StringOr<Employee> employee) {
        this.employee = employee;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public AttendancePerson setEmployee(String id) {
        return setEmployee(StringOr.<Employee>id(id));
    }

    @JsonIgnore
    public AttendancePerson setEmployee(Employee employee) {
        return setEmployee(StringOr.of(employee));
    }

    /**
     * Dónde marca (ast_…), o null: en cualquier lugar.
     */
    public String getSite() {
        return site;
    }

    public AttendancePerson setSite(String site) {
        this.site = site;
        return this;
    }

    /**
     * true si tiene horario propio; false: el de la empresa.
     */
    public Boolean getOwnSchedule() {
        return ownSchedule;
    }

    public AttendancePerson setOwnSchedule(Boolean ownSchedule) {
        this.ownSchedule = ownSchedule;
        return this;
    }

    /**
     * Su horario de domingo a sábado; null es descanso.
     */
    public List<AttendancePersonScheduleItem> getSchedule() {
        return schedule;
    }

    public AttendancePerson setSchedule(List<AttendancePersonScheduleItem> schedule) {
        this.schedule = schedule;
        return this;
    }

    /**
     * Su rol de turnos (atr_…), o null.
     */
    public String getRotation() {
        return rotation;
    }

    public AttendancePerson setRotation(String rotation) {
        this.rotation = rotation;
        return this;
    }

    /**
     * El día en que cae el primer día del rol, o null.
     */
    public String getRotationStart() {
        return rotationStart;
    }

    public AttendancePerson setRotationStart(String rotationStart) {
        this.rotationStart = rotationStart;
        return this;
    }

    /**
     * true si puede marcar fuera de su lugar (home office).
     */
    public Boolean getRemoteAllowed() {
        return remoteAllowed;
    }

    public AttendancePerson setRemoteAllowed(Boolean remoteAllowed) {
        this.remoteAllowed = remoteAllowed;
        return this;
    }

    /**
     * Sus propias formas de checar, o null: las de su lugar.
     */
    public List<String> getMethods() {
        return methods;
    }

    public AttendancePerson setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * Su propia foto al checar, o null: la de su lugar.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public AttendancePerson setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }

    /**
     * Las reglas que le aplican en su lugar.
     */
    public AttendancePersonRules getRules() {
        return rules;
    }

    public AttendancePerson setRules(AttendancePersonRules rules) {
        this.rules = rules;
        return this;
    }

    /**
     * true si ya tiene su enlace para marcar.
     */
    public Boolean getHasLink() {
        return hasLink;
    }

    public AttendancePerson setHasLink(Boolean hasLink) {
        this.hasLink = hasLink;
        return this;
    }
}
