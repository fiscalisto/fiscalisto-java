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
     * Cómo se checa en la empresa: kiosk_qr, printed_qr, kiosk_pin, remote.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * La ubicación al marcar por teléfono: off, flag (con nota si está lejos) o block (se rechaza fuera del radio).
     * <p>
     * Valores: off, flag, block.
     */
    @JsonProperty("location_policy")
    private String locationPolicy;

    /**
     * Foto al checar: off, optional o required.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Días que se guarda cada foto (7 a 365).
     */
    @JsonProperty("photo_days")
    private Long photoDays;

    /**
     * Cuándo se aceptó el aviso de privacidad de las fotos, o null si aún no.
     */
    @JsonProperty("photo_privacy_accepted_at")
    private String photoPrivacyAcceptedAt;

    /**
     * true si el NIP, las marcas sin conexión y los códigos por adelantado solo funcionan en checadores aprobados.
     */
    @JsonProperty("approved_kiosks_only")
    private Boolean approvedKiosksOnly;

    /**
     * true si el checador muestra el logo de la empresa.
     */
    @JsonProperty("brand_logo")
    private Boolean brandLogo;

    /**
     * El color del checador, o null: el de Fiscalisto.
     * <p>
     * Valores: teal, blue, violet, amber, rose, slate.
     */
    @JsonProperty("brand_color")
    private String brandColor;

    /**
     * El mensaje de bienvenida del checador, o null.
     */
    @JsonProperty("welcome_message")
    private String welcomeMessage;

    /**
     * Tolerancia de horas extra: minutos después de la salida antes de contarlas; null: la de retardo.
     */
    @JsonProperty("overtime_tolerance_minutes")
    private Long overtimeToleranceMinutes;

    /**
     * Tolerancia de salida anticipada: minutos antes de la salida que no cuentan; null: la de retardo.
     */
    @JsonProperty("early_leave_tolerance_minutes")
    private Long earlyLeaveToleranceMinutes;

    /**
     * Redondeo de marcas: 0 (como se marcó), 5, 10 o 15 minutos.
     */
    @JsonProperty("round_minutes")
    private Long roundMinutes;

    /**
     * Hacia dónde se redondea: nearest (al más cercano), company (a favor de la empresa: entrada hacia arriba, salida hacia abajo) o employee (a favor del empleado). Los retardos y las salidas anticipadas se miden con la marca como se hizo; el redondeo solo mueve el tiempo trabajado. Aviso: a favor de la empresa puede quitarle al trabajador tiempo que sí trabajó; consúltelo con su abogado laboral.
     * <p>
     * Valores: nearest, company, employee.
     */
    @JsonProperty("round_mode")
    private String roundMode;

    /**
     * true: llegar antes de la entrada cuenta como horas extra; false: el día cuenta desde la hora de entrada.
     */
    @JsonProperty("early_arrival_overtime")
    private Boolean earlyArrivalOvertime;

    /**
     * Bloque mínimo de horas extra: 0 (cada minuto), 15, 30 o 60.
     */
    @JsonProperty("overtime_block_minutes")
    private Long overtimeBlockMinutes;

    /**
     * Retardos que suman una falta (2 a 10), o null: apagado.
     */
    @JsonProperty("lates_per_absence")
    private Long latesPerAbsence;

    /**
     * Dónde se cuentan esos retardos: period (el periodo de pago) o month (el mes).
     * <p>
     * Valores: period, month.
     */
    @JsonProperty("lates_scope")
    private String latesScope;

    /**
     * Horas para emparejar: cuánto espera una entrada a su salida (12 a 26; 26 para guardias de 24 horas).
     */
    @JsonProperty("pair_hours")
    private Long pairHours;

    /**
     * Pagar como horas extra lo que pase de la semana legal en guardias (24×24, 24×48). true (por omisión): horas extra dobles y triples; false: solo un aviso (guardia_excess_minutes).
     */
    @JsonProperty("guardia_overtime")
    private Boolean guardiaOvertime;

    /**
     * true: los empleados pueden pedir correcciones desde su enlace.
     */
    @JsonProperty("correction_requests")
    private Boolean correctionRequests;

    /**
     * Hasta cuántos días atrás pueden pedirlas (1 a 31).
     */
    @JsonProperty("correction_days")
    private Long correctionDays;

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

    /**
     * Cómo se checa en la empresa: kiosk_qr, printed_qr, kiosk_pin, remote.
     */
    public List<String> getMethods() {
        return methods;
    }

    public AttendanceSettings setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * La ubicación al marcar por teléfono: off, flag (con nota si está lejos) o block (se rechaza fuera del radio).
     * <p>
     * Valores: off, flag, block.
     */
    public String getLocationPolicy() {
        return locationPolicy;
    }

    public AttendanceSettings setLocationPolicy(String locationPolicy) {
        this.locationPolicy = locationPolicy;
        return this;
    }

    /**
     * Foto al checar: off, optional o required.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public AttendanceSettings setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }

    /**
     * Días que se guarda cada foto (7 a 365).
     */
    public Long getPhotoDays() {
        return photoDays;
    }

    public AttendanceSettings setPhotoDays(Long photoDays) {
        this.photoDays = photoDays;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setPhotoDays(long photoDays) {
        return setPhotoDays(Long.valueOf(photoDays));
    }

    /**
     * Cuándo se aceptó el aviso de privacidad de las fotos, o null si aún no.
     */
    public String getPhotoPrivacyAcceptedAt() {
        return photoPrivacyAcceptedAt;
    }

    public AttendanceSettings setPhotoPrivacyAcceptedAt(String photoPrivacyAcceptedAt) {
        this.photoPrivacyAcceptedAt = photoPrivacyAcceptedAt;
        return this;
    }

    /**
     * true si el NIP, las marcas sin conexión y los códigos por adelantado solo funcionan en checadores aprobados.
     */
    public Boolean getApprovedKiosksOnly() {
        return approvedKiosksOnly;
    }

    public AttendanceSettings setApprovedKiosksOnly(Boolean approvedKiosksOnly) {
        this.approvedKiosksOnly = approvedKiosksOnly;
        return this;
    }

    /**
     * true si el checador muestra el logo de la empresa.
     */
    public Boolean getBrandLogo() {
        return brandLogo;
    }

    public AttendanceSettings setBrandLogo(Boolean brandLogo) {
        this.brandLogo = brandLogo;
        return this;
    }

    /**
     * El color del checador, o null: el de Fiscalisto.
     * <p>
     * Valores: teal, blue, violet, amber, rose, slate.
     */
    public String getBrandColor() {
        return brandColor;
    }

    public AttendanceSettings setBrandColor(String brandColor) {
        this.brandColor = brandColor;
        return this;
    }

    /**
     * El mensaje de bienvenida del checador, o null.
     */
    public String getWelcomeMessage() {
        return welcomeMessage;
    }

    public AttendanceSettings setWelcomeMessage(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
        return this;
    }

    /**
     * Tolerancia de horas extra: minutos después de la salida antes de contarlas; null: la de retardo.
     */
    public Long getOvertimeToleranceMinutes() {
        return overtimeToleranceMinutes;
    }

    public AttendanceSettings setOvertimeToleranceMinutes(Long overtimeToleranceMinutes) {
        this.overtimeToleranceMinutes = overtimeToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setOvertimeToleranceMinutes(long overtimeToleranceMinutes) {
        return setOvertimeToleranceMinutes(Long.valueOf(overtimeToleranceMinutes));
    }

    /**
     * Tolerancia de salida anticipada: minutos antes de la salida que no cuentan; null: la de retardo.
     */
    public Long getEarlyLeaveToleranceMinutes() {
        return earlyLeaveToleranceMinutes;
    }

    public AttendanceSettings setEarlyLeaveToleranceMinutes(Long earlyLeaveToleranceMinutes) {
        this.earlyLeaveToleranceMinutes = earlyLeaveToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setEarlyLeaveToleranceMinutes(long earlyLeaveToleranceMinutes) {
        return setEarlyLeaveToleranceMinutes(Long.valueOf(earlyLeaveToleranceMinutes));
    }

    /**
     * Redondeo de marcas: 0 (como se marcó), 5, 10 o 15 minutos.
     */
    public Long getRoundMinutes() {
        return roundMinutes;
    }

    public AttendanceSettings setRoundMinutes(Long roundMinutes) {
        this.roundMinutes = roundMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setRoundMinutes(long roundMinutes) {
        return setRoundMinutes(Long.valueOf(roundMinutes));
    }

    /**
     * Hacia dónde se redondea: nearest (al más cercano), company (a favor de la empresa: entrada hacia arriba, salida hacia abajo) o employee (a favor del empleado). Los retardos y las salidas anticipadas se miden con la marca como se hizo; el redondeo solo mueve el tiempo trabajado. Aviso: a favor de la empresa puede quitarle al trabajador tiempo que sí trabajó; consúltelo con su abogado laboral.
     * <p>
     * Valores: nearest, company, employee.
     */
    public String getRoundMode() {
        return roundMode;
    }

    public AttendanceSettings setRoundMode(String roundMode) {
        this.roundMode = roundMode;
        return this;
    }

    /**
     * true: llegar antes de la entrada cuenta como horas extra; false: el día cuenta desde la hora de entrada.
     */
    public Boolean getEarlyArrivalOvertime() {
        return earlyArrivalOvertime;
    }

    public AttendanceSettings setEarlyArrivalOvertime(Boolean earlyArrivalOvertime) {
        this.earlyArrivalOvertime = earlyArrivalOvertime;
        return this;
    }

    /**
     * Bloque mínimo de horas extra: 0 (cada minuto), 15, 30 o 60.
     */
    public Long getOvertimeBlockMinutes() {
        return overtimeBlockMinutes;
    }

    public AttendanceSettings setOvertimeBlockMinutes(Long overtimeBlockMinutes) {
        this.overtimeBlockMinutes = overtimeBlockMinutes;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setOvertimeBlockMinutes(long overtimeBlockMinutes) {
        return setOvertimeBlockMinutes(Long.valueOf(overtimeBlockMinutes));
    }

    /**
     * Retardos que suman una falta (2 a 10), o null: apagado.
     */
    public Long getLatesPerAbsence() {
        return latesPerAbsence;
    }

    public AttendanceSettings setLatesPerAbsence(Long latesPerAbsence) {
        this.latesPerAbsence = latesPerAbsence;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setLatesPerAbsence(long latesPerAbsence) {
        return setLatesPerAbsence(Long.valueOf(latesPerAbsence));
    }

    /**
     * Dónde se cuentan esos retardos: period (el periodo de pago) o month (el mes).
     * <p>
     * Valores: period, month.
     */
    public String getLatesScope() {
        return latesScope;
    }

    public AttendanceSettings setLatesScope(String latesScope) {
        this.latesScope = latesScope;
        return this;
    }

    /**
     * Horas para emparejar: cuánto espera una entrada a su salida (12 a 26; 26 para guardias de 24 horas).
     */
    public Long getPairHours() {
        return pairHours;
    }

    public AttendanceSettings setPairHours(Long pairHours) {
        this.pairHours = pairHours;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setPairHours(long pairHours) {
        return setPairHours(Long.valueOf(pairHours));
    }

    /**
     * Pagar como horas extra lo que pase de la semana legal en guardias (24×24, 24×48). true (por omisión): horas extra dobles y triples; false: solo un aviso (guardia_excess_minutes).
     */
    public Boolean getGuardiaOvertime() {
        return guardiaOvertime;
    }

    public AttendanceSettings setGuardiaOvertime(Boolean guardiaOvertime) {
        this.guardiaOvertime = guardiaOvertime;
        return this;
    }

    /**
     * true: los empleados pueden pedir correcciones desde su enlace.
     */
    public Boolean getCorrectionRequests() {
        return correctionRequests;
    }

    public AttendanceSettings setCorrectionRequests(Boolean correctionRequests) {
        this.correctionRequests = correctionRequests;
        return this;
    }

    /**
     * Hasta cuántos días atrás pueden pedirlas (1 a 31).
     */
    public Long getCorrectionDays() {
        return correctionDays;
    }

    public AttendanceSettings setCorrectionDays(Long correctionDays) {
        this.correctionDays = correctionDays;
        return this;
    }

    @JsonIgnore
    public AttendanceSettings setCorrectionDays(long correctionDays) {
        return setCorrectionDays(Long.valueOf(correctionDays));
    }
}
