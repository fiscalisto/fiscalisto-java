// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * UpdateAttendanceSettingsParams: los campos de «Cambiar las reglas de asistencia».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAttendanceSettingsParams {
    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Minutos de tolerancia antes de contar un retardo (0 a 60).
     */
    @JsonProperty("tolerance_minutes")
    private Long toleranceMinutes;

    /**
     * La jornada de la empresa, de quien no tiene horario propio ni rol de turnos.
     */
    @JsonProperty("default_schedule")
    private List<UpdateAttendanceSettingsParamsDefaultScheduleItem> defaultSchedule;

    /**
     * Días festivos propios además de los de ley (AAAA-MM-DD → nombre), hasta 60. Reemplaza la lista.
     */
    @JsonProperty("extra_holidays")
    private Map<String, String> extraHolidays;

    /**
     * true: cada persona confirma su semana en su enlace.
     */
    @JsonProperty("week_confirm")
    private Boolean weekConfirm;

    /**
     * Cómo llegan las horas extra a la nómina: approval (hasta lo que se autoriza cada día), all (todas) o none (solo quedan en el registro).
     * <p>
     * Valores: approval, all, none.
     */
    @JsonProperty("overtime_policy")
    private String overtimePolicy;

    /**
     * Jornada semanal de la empresa en horas, si es menor que la de la ley; null sigue la ley.
     */
    @JsonProperty("weekly_hours")
    private Long weeklyHours;

    /**
     * agreed: la del horario de cada quien; law: a lo más la de la ley según el turno (8 h diurna, 7 h nocturna, 7 h 30 min mixta).
     * <p>
     * Valores: agreed, law.
     */
    @JsonProperty("daily_jornada")
    private String dailyJornada;

    /**
     * Horas que se acepta una marca guardada sin conexión en el teléfono (0: ninguna).
     */
    @JsonProperty("offline_hours")
    private Long offlineHours;

    /**
     * El emisor (iss_…). Puede omitirse si la llave o la cuenta tienen uno solo.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateAttendanceSettingsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Minutos de tolerancia antes de contar un retardo (0 a 60).
     */
    public Long getToleranceMinutes() {
        return toleranceMinutes;
    }

    public UpdateAttendanceSettingsParams setToleranceMinutes(Long toleranceMinutes) {
        this.toleranceMinutes = toleranceMinutes;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setToleranceMinutes(long toleranceMinutes) {
        return setToleranceMinutes(Long.valueOf(toleranceMinutes));
    }

    /**
     * La jornada de la empresa, de quien no tiene horario propio ni rol de turnos.
     */
    public List<UpdateAttendanceSettingsParamsDefaultScheduleItem> getDefaultSchedule() {
        return defaultSchedule;
    }

    public UpdateAttendanceSettingsParams setDefaultSchedule(List<UpdateAttendanceSettingsParamsDefaultScheduleItem> defaultSchedule) {
        this.defaultSchedule = defaultSchedule;
        return this;
    }

    /**
     * Días festivos propios además de los de ley (AAAA-MM-DD → nombre), hasta 60. Reemplaza la lista.
     */
    public Map<String, String> getExtraHolidays() {
        return extraHolidays;
    }

    public UpdateAttendanceSettingsParams setExtraHolidays(Map<String, String> extraHolidays) {
        this.extraHolidays = extraHolidays;
        return this;
    }

    /**
     * true: cada persona confirma su semana en su enlace.
     */
    public Boolean getWeekConfirm() {
        return weekConfirm;
    }

    public UpdateAttendanceSettingsParams setWeekConfirm(Boolean weekConfirm) {
        this.weekConfirm = weekConfirm;
        return this;
    }

    /**
     * Cómo llegan las horas extra a la nómina: approval (hasta lo que se autoriza cada día), all (todas) o none (solo quedan en el registro).
     * <p>
     * Valores: approval, all, none.
     */
    public String getOvertimePolicy() {
        return overtimePolicy;
    }

    public UpdateAttendanceSettingsParams setOvertimePolicy(String overtimePolicy) {
        this.overtimePolicy = overtimePolicy;
        return this;
    }

    /**
     * Jornada semanal de la empresa en horas, si es menor que la de la ley; null sigue la ley.
     */
    public Long getWeeklyHours() {
        return weeklyHours;
    }

    public UpdateAttendanceSettingsParams setWeeklyHours(Long weeklyHours) {
        this.weeklyHours = weeklyHours;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setWeeklyHours(long weeklyHours) {
        return setWeeklyHours(Long.valueOf(weeklyHours));
    }

    /**
     * agreed: la del horario de cada quien; law: a lo más la de la ley según el turno (8 h diurna, 7 h nocturna, 7 h 30 min mixta).
     * <p>
     * Valores: agreed, law.
     */
    public String getDailyJornada() {
        return dailyJornada;
    }

    public UpdateAttendanceSettingsParams setDailyJornada(String dailyJornada) {
        this.dailyJornada = dailyJornada;
        return this;
    }

    /**
     * Horas que se acepta una marca guardada sin conexión en el teléfono (0: ninguna).
     */
    public Long getOfflineHours() {
        return offlineHours;
    }

    public UpdateAttendanceSettingsParams setOfflineHours(Long offlineHours) {
        this.offlineHours = offlineHours;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setOfflineHours(long offlineHours) {
        return setOfflineHours(Long.valueOf(offlineHours));
    }
}
