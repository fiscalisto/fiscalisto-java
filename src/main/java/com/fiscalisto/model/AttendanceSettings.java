// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;
import java.util.Map;

/**
 * AttendanceSettings: Las reglas de asistencia de la empresa (Asistencia › Horario y reglas).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceSettings {
    /**
     * Siempre attendance_settings.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Minutos de tolerancia antes de un retardo.
     */
    @JsonProperty("tolerance_minutes")
    private Long toleranceMinutes;

    /**
     * La jornada de la empresa, de domingo a sábado; null es descanso.
     */
    @JsonProperty("default_schedule")
    private List<AttendanceSettingsDefaultScheduleItem> defaultSchedule;

    /**
     * Días festivos propios: AAAA-MM-DD → nombre.
     */
    @JsonProperty("extra_holidays")
    private Map<String, String> extraHolidays;

    /**
     * true si cada persona confirma su semana.
     */
    @JsonProperty("week_confirm")
    private Boolean weekConfirm;

    /**
     * Cómo llegan las horas extra a la nómina.
     * <p>
     * Valores: approval, all, none.
     */
    @JsonProperty("overtime_policy")
    private String overtimePolicy;

    /**
     * Jornada semanal de la empresa en horas; null: la de la ley.
     */
    @JsonProperty("weekly_hours")
    private Long weeklyHours;

    /**
     * Desde cuándo un día da horas extra.
     * <p>
     * Valores: agreed, law.
     */
    @JsonProperty("daily_jornada")
    private String dailyJornada;

    /**
     * Horas que se acepta una marca sin conexión.
     */
    @JsonProperty("offline_hours")
    private Long offlineHours;

    /**
     * Siempre attendance_settings.
     */
    public String getObject() {
        return object;
    }

    public AttendanceSettings setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public AttendanceSettings setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public AttendanceSettings setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public AttendanceSettings setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public AttendanceSettings setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Minutos de tolerancia antes de un retardo.
     */
    public Long getToleranceMinutes() {
        return toleranceMinutes;
    }

    public AttendanceSettings setToleranceMinutes(Long toleranceMinutes) {
        this.toleranceMinutes = toleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setToleranceMinutes(long toleranceMinutes) {
        return setToleranceMinutes(Long.valueOf(toleranceMinutes));
    }

    /**
     * La jornada de la empresa, de domingo a sábado; null es descanso.
     */
    public List<AttendanceSettingsDefaultScheduleItem> getDefaultSchedule() {
        return defaultSchedule;
    }

    public AttendanceSettings setDefaultSchedule(List<AttendanceSettingsDefaultScheduleItem> defaultSchedule) {
        this.defaultSchedule = defaultSchedule;
        return this;
    }

    /**
     * Días festivos propios: AAAA-MM-DD → nombre.
     */
    public Map<String, String> getExtraHolidays() {
        return extraHolidays;
    }

    public AttendanceSettings setExtraHolidays(Map<String, String> extraHolidays) {
        this.extraHolidays = extraHolidays;
        return this;
    }

    /**
     * true si cada persona confirma su semana.
     */
    public Boolean getWeekConfirm() {
        return weekConfirm;
    }

    public AttendanceSettings setWeekConfirm(Boolean weekConfirm) {
        this.weekConfirm = weekConfirm;
        return this;
    }

    /**
     * Cómo llegan las horas extra a la nómina.
     * <p>
     * Valores: approval, all, none.
     */
    public String getOvertimePolicy() {
        return overtimePolicy;
    }

    public AttendanceSettings setOvertimePolicy(String overtimePolicy) {
        this.overtimePolicy = overtimePolicy;
        return this;
    }

    /**
     * Jornada semanal de la empresa en horas; null: la de la ley.
     */
    public Long getWeeklyHours() {
        return weeklyHours;
    }

    public AttendanceSettings setWeeklyHours(Long weeklyHours) {
        this.weeklyHours = weeklyHours;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setWeeklyHours(long weeklyHours) {
        return setWeeklyHours(Long.valueOf(weeklyHours));
    }

    /**
     * Desde cuándo un día da horas extra.
     * <p>
     * Valores: agreed, law.
     */
    public String getDailyJornada() {
        return dailyJornada;
    }

    public AttendanceSettings setDailyJornada(String dailyJornada) {
        this.dailyJornada = dailyJornada;
        return this;
    }

    /**
     * Horas que se acepta una marca sin conexión.
     */
    public Long getOfflineHours() {
        return offlineHours;
    }

    public AttendanceSettings setOfflineHours(Long offlineHours) {
        this.offlineHours = offlineHours;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setOfflineHours(long offlineHours) {
        return setOfflineHours(Long.valueOf(offlineHours));
    }
}
