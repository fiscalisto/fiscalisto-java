// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * AttendanceReportEmployee: AttendanceReportEmployee.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceReportEmployee {
    /**
     * El empleado (emp_…).
     */
    @JsonProperty("employee")
    private StringOr<Employee> employee;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su número de empleado, o null.
     */
    @JsonProperty("number")
    private String number;

    /**
     * Donde marca, o null (cualquier lugar).
     */
    @JsonProperty("place")
    private String place;

    /**
     * Minutos trabajados en el periodo.
     */
    @JsonProperty("worked_minutes")
    private Long workedMinutes;

    /**
     * Minutos de su horario en el periodo.
     */
    @JsonProperty("scheduled_minutes")
    private Long scheduledMinutes;

    /**
     * Faltas: días de trabajo sin marcas ni nota.
     */
    @JsonProperty("absences")
    private Long absences;

    /**
     * Días con nota de incapacidad.
     */
    @JsonProperty("disability_days")
    private Long disabilityDays;

    /**
     * Esos días por tipo de incapacidad del IMSS (01 a 04); los que no tienen tipo no aparecen.
     */
    @JsonProperty("disability_by_type")
    private AttendanceReportEmployeeDisabilityByType disabilityByType;

    /**
     * Días con nota de vacaciones.
     */
    @JsonProperty("vacation_days")
    private Long vacationDays;

    /**
     * Cuántos días llegó tarde.
     */
    @JsonProperty("late_count")
    private Long lateCount;

    /**
     * Minutos de retardo en total.
     */
    @JsonProperty("late_minutes")
    private Long lateMinutes;

    /**
     * Faltas por retardos: las que suman sus retardos con «Retardos que suman una falta» (lates_per_absence). Aparte de absences; la nómina las sugiere marcadas como de retardos.
     */
    @JsonProperty("lates_absences")
    private Long latesAbsences;

    /**
     * Cuántos días salió antes de su hora (salida anticipada).
     */
    @JsonProperty("early_leave_count")
    private Long earlyLeaveCount;

    /**
     * Minutos de salida anticipada en total. Se muestran; la nómina no los descuenta.
     */
    @JsonProperty("early_leave_minutes")
    private Long earlyLeaveMinutes;

    /**
     * Días con una marca sin su pareja (sin salida).
     */
    @JsonProperty("incomplete_days")
    private Long incompleteDays;

    /**
     * Marcas con una nota para revisar (flags).
     */
    @JsonProperty("flagged_marks")
    private Long flaggedMarks;

    /**
     * Horas extra que se pagan dobles: hasta 9 por semana en 2026 y 2027, 10 en 2028, 11 en 2029 y 12 desde 2030 (LFT art. 66 y transitorio cuarto del decreto DOF 01-05-2026).
     */
    @JsonProperty("overtime_double_minutes")
    private Long overtimeDoubleMinutes;

    /**
     * Horas extra que se pagan triples: las que pasan de las dobles de la semana, hasta 4 por semana (LFT art. 68).
     */
    @JsonProperty("overtime_triple_minutes")
    private Long overtimeTripleMinutes;

    /**
     * Todos los minutos de más en el registro, autorizados o no.
     */
    @JsonProperty("overtime_minutes")
    private Long overtimeMinutes;

    /**
     * De las dobles y triples, los minutos de su horario que pasan de la jornada ordinaria de la semana (ordinary_week_hours, LFT art. 59): un horario de 48 horas en 2027 da 2 horas extra cada semana.
     */
    @JsonProperty("week_excess_minutes")
    private Long weekExcessMinutes;

    /**
     * Horas de guardia (24×24, 24×48) que pasan de la jornada ordinaria de la semana: un aviso, que se paga como horas extra solo con guardia_overtime.
     */
    @JsonProperty("guardia_excess_minutes")
    private Long guardiaExcessMinutes;

    /**
     * Minutos de más que nadie autorizó: quedan en el registro y no cuentan para la nómina.
     */
    @JsonProperty("unapproved_overtime_minutes")
    private Long unapprovedOvertimeMinutes;

    /**
     * Minutos de más que la empresa rechazó: quedan en el registro, no cuentan para la nómina y ya no están por autorizar.
     */
    @JsonProperty("rejected_overtime_minutes")
    private Long rejectedOvertimeMinutes;

    /**
     * Días de descanso en que trabajó, uno por semana como máximo (LFT art. 69): salario doble cada uno (art. 73).
     */
    @JsonProperty("rest_days_worked")
    private Long restDaysWorked;

    /**
     * Días festivos en que trabajó: salario doble cada uno (art. 75). Un festivo que cae en su descanso cuenta aquí, una vez.
     */
    @JsonProperty("holidays_worked")
    private Long holidaysWorked;

    /**
     * Domingos en que trabajó: su prima dominical (LFT art. 71).
     */
    @JsonProperty("sundays_worked")
    private Long sundaysWorked;

    /**
     * Semanas que el empleado confirmó en su enlace.
     */
    @JsonProperty("weeks_confirmed")
    private Long weeksConfirmed;

    /**
     * Las semanas con las que el empleado no está de acuerdo.
     */
    @JsonProperty("weeks_disputed")
    private List<AttendanceReportEmployeeWeeksDisputedItem> weeksDisputed;

    /**
     * Cada día del periodo, solo cuando se pide un employee; si no, null.
     */
    @JsonProperty("days")
    private List<AttendanceReportEmployeeDay> days;

    /**
     * Sus marcas, también las quitadas, solo cuando se pide un employee; si no, null.
     */
    @JsonProperty("marks")
    private List<AttendanceMark> marks;

    /**
     * El empleado (emp_…).
     */
    public StringOr<Employee> getEmployee() {
        return employee;
    }

    public AttendanceReportEmployee setEmployee(StringOr<Employee> employee) {
        this.employee = employee;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public AttendanceReportEmployee setEmployee(String id) {
        return setEmployee(StringOr.<Employee>id(id));
    }

    @JsonIgnore
    public AttendanceReportEmployee setEmployee(Employee employee) {
        return setEmployee(StringOr.of(employee));
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public AttendanceReportEmployee setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Su número de empleado, o null.
     */
    public String getNumber() {
        return number;
    }

    public AttendanceReportEmployee setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * Donde marca, o null (cualquier lugar).
     */
    public String getPlace() {
        return place;
    }

    public AttendanceReportEmployee setPlace(String place) {
        this.place = place;
        return this;
    }

    /**
     * Minutos trabajados en el periodo.
     */
    public Long getWorkedMinutes() {
        return workedMinutes;
    }

    public AttendanceReportEmployee setWorkedMinutes(Long workedMinutes) {
        this.workedMinutes = workedMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setWorkedMinutes(long workedMinutes) {
        return setWorkedMinutes(Long.valueOf(workedMinutes));
    }

    /**
     * Minutos de su horario en el periodo.
     */
    public Long getScheduledMinutes() {
        return scheduledMinutes;
    }

    public AttendanceReportEmployee setScheduledMinutes(Long scheduledMinutes) {
        this.scheduledMinutes = scheduledMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setScheduledMinutes(long scheduledMinutes) {
        return setScheduledMinutes(Long.valueOf(scheduledMinutes));
    }

    /**
     * Faltas: días de trabajo sin marcas ni nota.
     */
    public Long getAbsences() {
        return absences;
    }

    public AttendanceReportEmployee setAbsences(Long absences) {
        this.absences = absences;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setAbsences(long absences) {
        return setAbsences(Long.valueOf(absences));
    }

    /**
     * Días con nota de incapacidad.
     */
    public Long getDisabilityDays() {
        return disabilityDays;
    }

    public AttendanceReportEmployee setDisabilityDays(Long disabilityDays) {
        this.disabilityDays = disabilityDays;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setDisabilityDays(long disabilityDays) {
        return setDisabilityDays(Long.valueOf(disabilityDays));
    }

    /**
     * Esos días por tipo de incapacidad del IMSS (01 a 04); los que no tienen tipo no aparecen.
     */
    public AttendanceReportEmployeeDisabilityByType getDisabilityByType() {
        return disabilityByType;
    }

    public AttendanceReportEmployee setDisabilityByType(AttendanceReportEmployeeDisabilityByType disabilityByType) {
        this.disabilityByType = disabilityByType;
        return this;
    }

    /**
     * Días con nota de vacaciones.
     */
    public Long getVacationDays() {
        return vacationDays;
    }

    public AttendanceReportEmployee setVacationDays(Long vacationDays) {
        this.vacationDays = vacationDays;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setVacationDays(long vacationDays) {
        return setVacationDays(Long.valueOf(vacationDays));
    }

    /**
     * Cuántos días llegó tarde.
     */
    public Long getLateCount() {
        return lateCount;
    }

    public AttendanceReportEmployee setLateCount(Long lateCount) {
        this.lateCount = lateCount;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setLateCount(long lateCount) {
        return setLateCount(Long.valueOf(lateCount));
    }

    /**
     * Minutos de retardo en total.
     */
    public Long getLateMinutes() {
        return lateMinutes;
    }

    public AttendanceReportEmployee setLateMinutes(Long lateMinutes) {
        this.lateMinutes = lateMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setLateMinutes(long lateMinutes) {
        return setLateMinutes(Long.valueOf(lateMinutes));
    }

    /**
     * Faltas por retardos: las que suman sus retardos con «Retardos que suman una falta» (lates_per_absence). Aparte de absences; la nómina las sugiere marcadas como de retardos.
     */
    public Long getLatesAbsences() {
        return latesAbsences;
    }

    public AttendanceReportEmployee setLatesAbsences(Long latesAbsences) {
        this.latesAbsences = latesAbsences;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setLatesAbsences(long latesAbsences) {
        return setLatesAbsences(Long.valueOf(latesAbsences));
    }

    /**
     * Cuántos días salió antes de su hora (salida anticipada).
     */
    public Long getEarlyLeaveCount() {
        return earlyLeaveCount;
    }

    public AttendanceReportEmployee setEarlyLeaveCount(Long earlyLeaveCount) {
        this.earlyLeaveCount = earlyLeaveCount;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setEarlyLeaveCount(long earlyLeaveCount) {
        return setEarlyLeaveCount(Long.valueOf(earlyLeaveCount));
    }

    /**
     * Minutos de salida anticipada en total. Se muestran; la nómina no los descuenta.
     */
    public Long getEarlyLeaveMinutes() {
        return earlyLeaveMinutes;
    }

    public AttendanceReportEmployee setEarlyLeaveMinutes(Long earlyLeaveMinutes) {
        this.earlyLeaveMinutes = earlyLeaveMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setEarlyLeaveMinutes(long earlyLeaveMinutes) {
        return setEarlyLeaveMinutes(Long.valueOf(earlyLeaveMinutes));
    }

    /**
     * Días con una marca sin su pareja (sin salida).
     */
    public Long getIncompleteDays() {
        return incompleteDays;
    }

    public AttendanceReportEmployee setIncompleteDays(Long incompleteDays) {
        this.incompleteDays = incompleteDays;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setIncompleteDays(long incompleteDays) {
        return setIncompleteDays(Long.valueOf(incompleteDays));
    }

    /**
     * Marcas con una nota para revisar (flags).
     */
    public Long getFlaggedMarks() {
        return flaggedMarks;
    }

    public AttendanceReportEmployee setFlaggedMarks(Long flaggedMarks) {
        this.flaggedMarks = flaggedMarks;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setFlaggedMarks(long flaggedMarks) {
        return setFlaggedMarks(Long.valueOf(flaggedMarks));
    }

    /**
     * Horas extra que se pagan dobles: hasta 9 por semana en 2026 y 2027, 10 en 2028, 11 en 2029 y 12 desde 2030 (LFT art. 66 y transitorio cuarto del decreto DOF 01-05-2026).
     */
    public Long getOvertimeDoubleMinutes() {
        return overtimeDoubleMinutes;
    }

    public AttendanceReportEmployee setOvertimeDoubleMinutes(Long overtimeDoubleMinutes) {
        this.overtimeDoubleMinutes = overtimeDoubleMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setOvertimeDoubleMinutes(long overtimeDoubleMinutes) {
        return setOvertimeDoubleMinutes(Long.valueOf(overtimeDoubleMinutes));
    }

    /**
     * Horas extra que se pagan triples: las que pasan de las dobles de la semana, hasta 4 por semana (LFT art. 68).
     */
    public Long getOvertimeTripleMinutes() {
        return overtimeTripleMinutes;
    }

    public AttendanceReportEmployee setOvertimeTripleMinutes(Long overtimeTripleMinutes) {
        this.overtimeTripleMinutes = overtimeTripleMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setOvertimeTripleMinutes(long overtimeTripleMinutes) {
        return setOvertimeTripleMinutes(Long.valueOf(overtimeTripleMinutes));
    }

    /**
     * Todos los minutos de más en el registro, autorizados o no.
     */
    public Long getOvertimeMinutes() {
        return overtimeMinutes;
    }

    public AttendanceReportEmployee setOvertimeMinutes(Long overtimeMinutes) {
        this.overtimeMinutes = overtimeMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setOvertimeMinutes(long overtimeMinutes) {
        return setOvertimeMinutes(Long.valueOf(overtimeMinutes));
    }

    /**
     * De las dobles y triples, los minutos de su horario que pasan de la jornada ordinaria de la semana (ordinary_week_hours, LFT art. 59): un horario de 48 horas en 2027 da 2 horas extra cada semana.
     */
    public Long getWeekExcessMinutes() {
        return weekExcessMinutes;
    }

    public AttendanceReportEmployee setWeekExcessMinutes(Long weekExcessMinutes) {
        this.weekExcessMinutes = weekExcessMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setWeekExcessMinutes(long weekExcessMinutes) {
        return setWeekExcessMinutes(Long.valueOf(weekExcessMinutes));
    }

    /**
     * Horas de guardia (24×24, 24×48) que pasan de la jornada ordinaria de la semana: un aviso, que se paga como horas extra solo con guardia_overtime.
     */
    public Long getGuardiaExcessMinutes() {
        return guardiaExcessMinutes;
    }

    public AttendanceReportEmployee setGuardiaExcessMinutes(Long guardiaExcessMinutes) {
        this.guardiaExcessMinutes = guardiaExcessMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setGuardiaExcessMinutes(long guardiaExcessMinutes) {
        return setGuardiaExcessMinutes(Long.valueOf(guardiaExcessMinutes));
    }

    /**
     * Minutos de más que nadie autorizó: quedan en el registro y no cuentan para la nómina.
     */
    public Long getUnapprovedOvertimeMinutes() {
        return unapprovedOvertimeMinutes;
    }

    public AttendanceReportEmployee setUnapprovedOvertimeMinutes(Long unapprovedOvertimeMinutes) {
        this.unapprovedOvertimeMinutes = unapprovedOvertimeMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setUnapprovedOvertimeMinutes(long unapprovedOvertimeMinutes) {
        return setUnapprovedOvertimeMinutes(Long.valueOf(unapprovedOvertimeMinutes));
    }

    /**
     * Minutos de más que la empresa rechazó: quedan en el registro, no cuentan para la nómina y ya no están por autorizar.
     */
    public Long getRejectedOvertimeMinutes() {
        return rejectedOvertimeMinutes;
    }

    public AttendanceReportEmployee setRejectedOvertimeMinutes(Long rejectedOvertimeMinutes) {
        this.rejectedOvertimeMinutes = rejectedOvertimeMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setRejectedOvertimeMinutes(long rejectedOvertimeMinutes) {
        return setRejectedOvertimeMinutes(Long.valueOf(rejectedOvertimeMinutes));
    }

    /**
     * Días de descanso en que trabajó, uno por semana como máximo (LFT art. 69): salario doble cada uno (art. 73).
     */
    public Long getRestDaysWorked() {
        return restDaysWorked;
    }

    public AttendanceReportEmployee setRestDaysWorked(Long restDaysWorked) {
        this.restDaysWorked = restDaysWorked;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setRestDaysWorked(long restDaysWorked) {
        return setRestDaysWorked(Long.valueOf(restDaysWorked));
    }

    /**
     * Días festivos en que trabajó: salario doble cada uno (art. 75). Un festivo que cae en su descanso cuenta aquí, una vez.
     */
    public Long getHolidaysWorked() {
        return holidaysWorked;
    }

    public AttendanceReportEmployee setHolidaysWorked(Long holidaysWorked) {
        this.holidaysWorked = holidaysWorked;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setHolidaysWorked(long holidaysWorked) {
        return setHolidaysWorked(Long.valueOf(holidaysWorked));
    }

    /**
     * Domingos en que trabajó: su prima dominical (LFT art. 71).
     */
    public Long getSundaysWorked() {
        return sundaysWorked;
    }

    public AttendanceReportEmployee setSundaysWorked(Long sundaysWorked) {
        this.sundaysWorked = sundaysWorked;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setSundaysWorked(long sundaysWorked) {
        return setSundaysWorked(Long.valueOf(sundaysWorked));
    }

    /**
     * Semanas que el empleado confirmó en su enlace.
     */
    public Long getWeeksConfirmed() {
        return weeksConfirmed;
    }

    public AttendanceReportEmployee setWeeksConfirmed(Long weeksConfirmed) {
        this.weeksConfirmed = weeksConfirmed;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployee setWeeksConfirmed(long weeksConfirmed) {
        return setWeeksConfirmed(Long.valueOf(weeksConfirmed));
    }

    /**
     * Las semanas con las que el empleado no está de acuerdo.
     */
    public List<AttendanceReportEmployeeWeeksDisputedItem> getWeeksDisputed() {
        return weeksDisputed;
    }

    public AttendanceReportEmployee setWeeksDisputed(List<AttendanceReportEmployeeWeeksDisputedItem> weeksDisputed) {
        this.weeksDisputed = weeksDisputed;
        return this;
    }

    /**
     * Cada día del periodo, solo cuando se pide un employee; si no, null.
     */
    public List<AttendanceReportEmployeeDay> getDays() {
        return days;
    }

    public AttendanceReportEmployee setDays(List<AttendanceReportEmployeeDay> days) {
        this.days = days;
        return this;
    }

    /**
     * Sus marcas, también las quitadas, solo cuando se pide un employee; si no, null.
     */
    public List<AttendanceMark> getMarks() {
        return marks;
    }

    public AttendanceReportEmployee setMarks(List<AttendanceMark> marks) {
        this.marks = marks;
        return this;
    }
}
