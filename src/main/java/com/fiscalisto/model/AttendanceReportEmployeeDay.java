// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * AttendanceReportEmployeeDay: AttendanceReportEmployeeDay.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceReportEmployeeDay {
    /**
     * AAAA-MM-DD.
     */
    @JsonProperty("date")
    private String date;

    /**
     * worked (trabajó), incomplete (falta una marca), absent (falta), rest (descanso), holiday (día festivo), excused (justificado con una nota), upcoming (por venir), before (antes de empezar su registro).
     * <p>
     * Valores: worked, incomplete, absent, rest, holiday, excused, upcoming, before.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Su horario ese día, o null si descansa.
     */
    @JsonProperty("scheduled")
    private AttendanceReportEmployeeDayScheduled scheduled;

    /**
     * La jornada de ese día por ley, o null si descansa.
     * <p>
     * Valores: diurna, nocturna, mixta.
     */
    @JsonProperty("jornada")
    private String jornada;

    /**
     * Minutos trabajados ese día.
     */
    @JsonProperty("worked_minutes")
    private Long workedMinutes;

    /**
     * Minutos de retardo, pasada la tolerancia.
     */
    @JsonProperty("late_minutes")
    private Long lateMinutes;

    /**
     * Minutos de salida anticipada: antes de la hora de salida, pasada la tolerancia de salida anticipada. Se muestran; la nómina no los descuenta.
     */
    @JsonProperty("early_leave_minutes")
    private Long earlyLeaveMinutes;

    /**
     * Las marcas (atm_…) que cuentan a otra hora que la marcada, por el redondeo o porque llegar antes no cuenta como horas extra: marca → HH:MM que cuenta. La marca no cambia.
     */
    @JsonProperty("counted")
    private Map<String, String> counted;

    /**
     * Minutos de más ese día (horas extra).
     */
    @JsonProperty("overtime_minutes")
    private Long overtimeMinutes;

    /**
     * De esos, los que cuentan para la nómina: con overtime_policy approval, hasta lo autorizado ese día; con all, todos; con none, ninguno.
     */
    @JsonProperty("approved_overtime_minutes")
    private Long approvedOvertimeMinutes;

    /**
     * De esos, los que la empresa rechazó ese día: no cuentan para la nómina.
     */
    @JsonProperty("rejected_overtime_minutes")
    private Long rejectedOvertimeMinutes;

    /**
     * Minutos de su horario de ese día que pasan de la jornada ordinaria de la semana (ordinary_week_hours, LFT art. 59): son horas extra por ley aunque estén en su horario, y cuentan para la nómina.
     */
    @JsonProperty("week_excess_minutes")
    private Long weekExcessMinutes;

    /**
     * De una guardia (24×24, 24×48), los minutos que pasan de la jornada ordinaria de la semana. Un aviso: cuentan como horas extra (y en week_excess_minutes) solo con guardia_overtime.
     */
    @JsonProperty("guardia_excess_minutes")
    private Long guardiaExcessMinutes;

    /**
     * La nota del día que puso la empresa, o null.
     * <p>
     * Valores: vacaciones, incapacidad, permiso_con_goce, permiso_sin_goce, descanso, festivo, falta.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Con nota incapacidad, su tipo del IMSS (c_TipoIncapacidad): 01 riesgo de trabajo, 02 enfermedad general, 03 maternidad, 04 licencia por cuidados médicos de hijos con cáncer; o null.
     * <p>
     * Valores: 01, 02, 03, 04.
     */
    @JsonProperty("disability_type")
    private String disabilityType;

    /**
     * Con nota incapacidad, el folio del certificado del IMSS (2 letras y 6 números), o null.
     */
    @JsonProperty("disability_folio")
    private String disabilityFolio;

    /**
     * El nombre del día festivo, o null.
     */
    @JsonProperty("holiday")
    private String holiday;

    /**
     * descanso: trabajó su día de descanso de la semana (LFT art. 73); festivo: trabajó un día de descanso obligatorio (art. 75). Se pagan con salario doble y no son horas extra, salvo lo que pase de su jornada. null en un día normal.
     * <p>
     * Valores: descanso, festivo.
     */
    @JsonProperty("worked_on")
    private String workedOn;

    /**
     * AAAA-MM-DD.
     */
    public String getDate() {
        return date;
    }

    public AttendanceReportEmployeeDay setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * worked (trabajó), incomplete (falta una marca), absent (falta), rest (descanso), holiday (día festivo), excused (justificado con una nota), upcoming (por venir), before (antes de empezar su registro).
     * <p>
     * Valores: worked, incomplete, absent, rest, holiday, excused, upcoming, before.
     */
    public String getStatus() {
        return status;
    }

    public AttendanceReportEmployeeDay setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Su horario ese día, o null si descansa.
     */
    public AttendanceReportEmployeeDayScheduled getScheduled() {
        return scheduled;
    }

    public AttendanceReportEmployeeDay setScheduled(AttendanceReportEmployeeDayScheduled scheduled) {
        this.scheduled = scheduled;
        return this;
    }

    /**
     * La jornada de ese día por ley, o null si descansa.
     * <p>
     * Valores: diurna, nocturna, mixta.
     */
    public String getJornada() {
        return jornada;
    }

    public AttendanceReportEmployeeDay setJornada(String jornada) {
        this.jornada = jornada;
        return this;
    }

    /**
     * Minutos trabajados ese día.
     */
    public Long getWorkedMinutes() {
        return workedMinutes;
    }

    public AttendanceReportEmployeeDay setWorkedMinutes(Long workedMinutes) {
        this.workedMinutes = workedMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setWorkedMinutes(long workedMinutes) {
        return setWorkedMinutes(Long.valueOf(workedMinutes));
    }

    /**
     * Minutos de retardo, pasada la tolerancia.
     */
    public Long getLateMinutes() {
        return lateMinutes;
    }

    public AttendanceReportEmployeeDay setLateMinutes(Long lateMinutes) {
        this.lateMinutes = lateMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setLateMinutes(long lateMinutes) {
        return setLateMinutes(Long.valueOf(lateMinutes));
    }

    /**
     * Minutos de salida anticipada: antes de la hora de salida, pasada la tolerancia de salida anticipada. Se muestran; la nómina no los descuenta.
     */
    public Long getEarlyLeaveMinutes() {
        return earlyLeaveMinutes;
    }

    public AttendanceReportEmployeeDay setEarlyLeaveMinutes(Long earlyLeaveMinutes) {
        this.earlyLeaveMinutes = earlyLeaveMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setEarlyLeaveMinutes(long earlyLeaveMinutes) {
        return setEarlyLeaveMinutes(Long.valueOf(earlyLeaveMinutes));
    }

    /**
     * Las marcas (atm_…) que cuentan a otra hora que la marcada, por el redondeo o porque llegar antes no cuenta como horas extra: marca → HH:MM que cuenta. La marca no cambia.
     */
    public Map<String, String> getCounted() {
        return counted;
    }

    public AttendanceReportEmployeeDay setCounted(Map<String, String> counted) {
        this.counted = counted;
        return this;
    }

    /**
     * Minutos de más ese día (horas extra).
     */
    public Long getOvertimeMinutes() {
        return overtimeMinutes;
    }

    public AttendanceReportEmployeeDay setOvertimeMinutes(Long overtimeMinutes) {
        this.overtimeMinutes = overtimeMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setOvertimeMinutes(long overtimeMinutes) {
        return setOvertimeMinutes(Long.valueOf(overtimeMinutes));
    }

    /**
     * De esos, los que cuentan para la nómina: con overtime_policy approval, hasta lo autorizado ese día; con all, todos; con none, ninguno.
     */
    public Long getApprovedOvertimeMinutes() {
        return approvedOvertimeMinutes;
    }

    public AttendanceReportEmployeeDay setApprovedOvertimeMinutes(Long approvedOvertimeMinutes) {
        this.approvedOvertimeMinutes = approvedOvertimeMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setApprovedOvertimeMinutes(long approvedOvertimeMinutes) {
        return setApprovedOvertimeMinutes(Long.valueOf(approvedOvertimeMinutes));
    }

    /**
     * De esos, los que la empresa rechazó ese día: no cuentan para la nómina.
     */
    public Long getRejectedOvertimeMinutes() {
        return rejectedOvertimeMinutes;
    }

    public AttendanceReportEmployeeDay setRejectedOvertimeMinutes(Long rejectedOvertimeMinutes) {
        this.rejectedOvertimeMinutes = rejectedOvertimeMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setRejectedOvertimeMinutes(long rejectedOvertimeMinutes) {
        return setRejectedOvertimeMinutes(Long.valueOf(rejectedOvertimeMinutes));
    }

    /**
     * Minutos de su horario de ese día que pasan de la jornada ordinaria de la semana (ordinary_week_hours, LFT art. 59): son horas extra por ley aunque estén en su horario, y cuentan para la nómina.
     */
    public Long getWeekExcessMinutes() {
        return weekExcessMinutes;
    }

    public AttendanceReportEmployeeDay setWeekExcessMinutes(Long weekExcessMinutes) {
        this.weekExcessMinutes = weekExcessMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setWeekExcessMinutes(long weekExcessMinutes) {
        return setWeekExcessMinutes(Long.valueOf(weekExcessMinutes));
    }

    /**
     * De una guardia (24×24, 24×48), los minutos que pasan de la jornada ordinaria de la semana. Un aviso: cuentan como horas extra (y en week_excess_minutes) solo con guardia_overtime.
     */
    public Long getGuardiaExcessMinutes() {
        return guardiaExcessMinutes;
    }

    public AttendanceReportEmployeeDay setGuardiaExcessMinutes(Long guardiaExcessMinutes) {
        this.guardiaExcessMinutes = guardiaExcessMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceReportEmployeeDay setGuardiaExcessMinutes(long guardiaExcessMinutes) {
        return setGuardiaExcessMinutes(Long.valueOf(guardiaExcessMinutes));
    }

    /**
     * La nota del día que puso la empresa, o null.
     * <p>
     * Valores: vacaciones, incapacidad, permiso_con_goce, permiso_sin_goce, descanso, festivo, falta.
     */
    public String getNote() {
        return note;
    }

    public AttendanceReportEmployeeDay setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Con nota incapacidad, su tipo del IMSS (c_TipoIncapacidad): 01 riesgo de trabajo, 02 enfermedad general, 03 maternidad, 04 licencia por cuidados médicos de hijos con cáncer; o null.
     * <p>
     * Valores: 01, 02, 03, 04.
     */
    public String getDisabilityType() {
        return disabilityType;
    }

    public AttendanceReportEmployeeDay setDisabilityType(String disabilityType) {
        this.disabilityType = disabilityType;
        return this;
    }

    /**
     * Con nota incapacidad, el folio del certificado del IMSS (2 letras y 6 números), o null.
     */
    public String getDisabilityFolio() {
        return disabilityFolio;
    }

    public AttendanceReportEmployeeDay setDisabilityFolio(String disabilityFolio) {
        this.disabilityFolio = disabilityFolio;
        return this;
    }

    /**
     * El nombre del día festivo, o null.
     */
    public String getHoliday() {
        return holiday;
    }

    public AttendanceReportEmployeeDay setHoliday(String holiday) {
        this.holiday = holiday;
        return this;
    }

    /**
     * descanso: trabajó su día de descanso de la semana (LFT art. 73); festivo: trabajó un día de descanso obligatorio (art. 75). Se pagan con salario doble y no son horas extra, salvo lo que pase de su jornada. null en un día normal.
     * <p>
     * Valores: descanso, festivo.
     */
    public String getWorkedOn() {
        return workedOn;
    }

    public AttendanceReportEmployeeDay setWorkedOn(String workedOn) {
        this.workedOn = workedOn;
        return this;
    }
}
