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
     * Cómo se checa: kiosk_qr (el código del checador), printed_qr (el QR impreso), kiosk_pin (número y NIP en el checador), remote (desde su celular fuera del lugar, si la persona puede marcar fuera). Al menos una. Un lugar o una persona pueden tener las suyas.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * La ubicación al marcar por teléfono: off (no se pide), flag (se pide y la marca queda con nota si está lejos) o block (se rechaza fuera del radio del lugar).
     * <p>
     * Valores: off, flag, block.
     */
    @JsonProperty("location_policy")
    private String locationPolicy;

    /**
     * Foto al checar: off, optional (se pide, puede omitirse y la marca queda con nota) o required (sin foto se rechaza). Para pedirla, antes photo_privacy_ack: true.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Días que se guarda cada foto antes de borrarse (7 a 365). Por omisión 90.
     */
    @JsonProperty("photo_days")
    private Long photoDays;

    /**
     * true acepta el aviso de privacidad de las fotos (la foto de la cara es un dato personal, LFPDPPP): se necesita una vez antes de que photo_policy sea optional o required. Queda la fecha en photo_privacy_accepted_at.
     */
    @JsonProperty("photo_privacy_ack")
    private Boolean photoPrivacyAck;

    /**
     * true: el NIP, las marcas sin conexión y los códigos por adelantado solo funcionan en tabletas aprobadas como checador.
     */
    @JsonProperty("approved_kiosks_only")
    private Boolean approvedKiosksOnly;

    /**
     * true: el checador y el enlace de cada persona muestran el logo de la empresa.
     */
    @JsonProperty("brand_logo")
    private Boolean brandLogo;

    /**
     * El color del checador y del enlace: teal, blue, violet, amber, rose o slate; null el de Fiscalisto.
     * <p>
     * Valores: teal, blue, violet, amber, rose, slate.
     */
    @JsonProperty("brand_color")
    private String brandColor;

    /**
     * Un mensaje de bienvenida en el checador (hasta 140 caracteres), o null.
     */
    @JsonProperty("welcome_message")
    private String welcomeMessage;

    /**
     * Tolerancia de horas extra: minutos después de la salida antes de contar horas extra (0 a 60); null: la misma que tolerance_minutes.
     */
    @JsonProperty("overtime_tolerance_minutes")
    private Long overtimeToleranceMinutes;

    /**
     * Tolerancia de salida anticipada: minutos antes de la salida que no cuentan como salida anticipada (0 a 60); null: la misma que tolerance_minutes.
     */
    @JsonProperty("early_leave_tolerance_minutes")
    private Long earlyLeaveToleranceMinutes;

    /**
     * Redondeo de marcas: 0 (como se marcó), 5, 10 o 15 minutos. La marca no cambia; cuenta redondeada.
     */
    @JsonProperty("round_minutes")
    private Long roundMinutes;

    /**
     * Hacia dónde se redondea: nearest (al más cercano), company (a favor de la empresa: entrada hacia arriba, salida hacia abajo) o employee (a favor del empleado: entrada hacia abajo, salida hacia arriba). Los retardos y las salidas anticipadas se miden con la marca como se hizo; el redondeo solo mueve el tiempo trabajado. Aviso: redondear a favor de la empresa puede quitarle al trabajador tiempo que sí trabajó; consúltelo con su abogado laboral.
     * <p>
     * Valores: nearest, company, employee.
     */
    @JsonProperty("round_mode")
    private String roundMode;

    /**
     * true (por omisión): llegar antes de la entrada cuenta como horas extra; false: el día cuenta desde la hora de entrada.
     */
    @JsonProperty("early_arrival_overtime")
    private Boolean earlyArrivalOvertime;

    /**
     * Bloque mínimo de horas extra: 0 (cada minuto), 15, 30 o 60. Las horas extra cuentan solo en bloques completos.
     */
    @JsonProperty("overtime_block_minutes")
    private Long overtimeBlockMinutes;

    /**
     * Retardos que suman una falta (2 a 10), o null para apagarlo. La LFT no lo prevé por sí sola: debe estar en el reglamento interior de trabajo (art. 423).
     */
    @JsonProperty("lates_per_absence")
    private Long latesPerAbsence;

    /**
     * Dónde se cuentan esos retardos: period (el periodo de pago) o month (el mes de calendario).
     * <p>
     * Valores: period, month.
     */
    @JsonProperty("lates_scope")
    private String latesScope;

    /**
     * Horas para emparejar: cuánto espera una entrada a su salida (12 a 26; por omisión 16). Ponga 26 para guardias de 24 horas.
     */
    @JsonProperty("pair_hours")
    private Long pairHours;

    /**
     * Pagar como horas extra lo que pase de la semana legal en guardias (24×24, 24×48). false (por omisión): las horas de guardia cuentan en la semana y lo que pase de la jornada semanal sale como aviso (guardia_excess_minutes), sin pagarse como horas extra; true: se pagan como horas extra (dobles y luego triples, con los mismos topes). La ley no lo resuelve: consúltelo con su abogado laboral.
     */
    @JsonProperty("guardia_overtime")
    private Boolean guardiaOvertime;

    /**
     * true: cada empleado puede pedir desde su enlace una corrección (una marca que olvidó o que hizo mal), con su motivo; se aprueba o se rechaza con /v1/attendance/requests. Por omisión true en empresas nuevas (al agregar su primer lugar) y false en las que ya usaban Asistencia.
     */
    @JsonProperty("correction_requests")
    private Boolean correctionRequests;

    /**
     * Hasta cuántos días atrás puede pedirla (1 a 31). Por omisión 7.
     */
    @JsonProperty("correction_days")
    private Long correctionDays;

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

    /**
     * Cómo se checa: kiosk_qr (el código del checador), printed_qr (el QR impreso), kiosk_pin (número y NIP en el checador), remote (desde su celular fuera del lugar, si la persona puede marcar fuera). Al menos una. Un lugar o una persona pueden tener las suyas.
     */
    public List<String> getMethods() {
        return methods;
    }

    public UpdateAttendanceSettingsParams setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * La ubicación al marcar por teléfono: off (no se pide), flag (se pide y la marca queda con nota si está lejos) o block (se rechaza fuera del radio del lugar).
     * <p>
     * Valores: off, flag, block.
     */
    public String getLocationPolicy() {
        return locationPolicy;
    }

    public UpdateAttendanceSettingsParams setLocationPolicy(String locationPolicy) {
        this.locationPolicy = locationPolicy;
        return this;
    }

    /**
     * Foto al checar: off, optional (se pide, puede omitirse y la marca queda con nota) o required (sin foto se rechaza). Para pedirla, antes photo_privacy_ack: true.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public UpdateAttendanceSettingsParams setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }

    /**
     * Días que se guarda cada foto antes de borrarse (7 a 365). Por omisión 90.
     */
    public Long getPhotoDays() {
        return photoDays;
    }

    public UpdateAttendanceSettingsParams setPhotoDays(Long photoDays) {
        this.photoDays = photoDays;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setPhotoDays(long photoDays) {
        return setPhotoDays(Long.valueOf(photoDays));
    }

    /**
     * true acepta el aviso de privacidad de las fotos (la foto de la cara es un dato personal, LFPDPPP): se necesita una vez antes de que photo_policy sea optional o required. Queda la fecha en photo_privacy_accepted_at.
     */
    public Boolean getPhotoPrivacyAck() {
        return photoPrivacyAck;
    }

    public UpdateAttendanceSettingsParams setPhotoPrivacyAck(Boolean photoPrivacyAck) {
        this.photoPrivacyAck = photoPrivacyAck;
        return this;
    }

    /**
     * true: el NIP, las marcas sin conexión y los códigos por adelantado solo funcionan en tabletas aprobadas como checador.
     */
    public Boolean getApprovedKiosksOnly() {
        return approvedKiosksOnly;
    }

    public UpdateAttendanceSettingsParams setApprovedKiosksOnly(Boolean approvedKiosksOnly) {
        this.approvedKiosksOnly = approvedKiosksOnly;
        return this;
    }

    /**
     * true: el checador y el enlace de cada persona muestran el logo de la empresa.
     */
    public Boolean getBrandLogo() {
        return brandLogo;
    }

    public UpdateAttendanceSettingsParams setBrandLogo(Boolean brandLogo) {
        this.brandLogo = brandLogo;
        return this;
    }

    /**
     * El color del checador y del enlace: teal, blue, violet, amber, rose o slate; null el de Fiscalisto.
     * <p>
     * Valores: teal, blue, violet, amber, rose, slate.
     */
    public String getBrandColor() {
        return brandColor;
    }

    public UpdateAttendanceSettingsParams setBrandColor(String brandColor) {
        this.brandColor = brandColor;
        return this;
    }

    /**
     * Un mensaje de bienvenida en el checador (hasta 140 caracteres), o null.
     */
    public String getWelcomeMessage() {
        return welcomeMessage;
    }

    public UpdateAttendanceSettingsParams setWelcomeMessage(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
        return this;
    }

    /**
     * Tolerancia de horas extra: minutos después de la salida antes de contar horas extra (0 a 60); null: la misma que tolerance_minutes.
     */
    public Long getOvertimeToleranceMinutes() {
        return overtimeToleranceMinutes;
    }

    public UpdateAttendanceSettingsParams setOvertimeToleranceMinutes(Long overtimeToleranceMinutes) {
        this.overtimeToleranceMinutes = overtimeToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setOvertimeToleranceMinutes(long overtimeToleranceMinutes) {
        return setOvertimeToleranceMinutes(Long.valueOf(overtimeToleranceMinutes));
    }

    /**
     * Tolerancia de salida anticipada: minutos antes de la salida que no cuentan como salida anticipada (0 a 60); null: la misma que tolerance_minutes.
     */
    public Long getEarlyLeaveToleranceMinutes() {
        return earlyLeaveToleranceMinutes;
    }

    public UpdateAttendanceSettingsParams setEarlyLeaveToleranceMinutes(Long earlyLeaveToleranceMinutes) {
        this.earlyLeaveToleranceMinutes = earlyLeaveToleranceMinutes;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setEarlyLeaveToleranceMinutes(long earlyLeaveToleranceMinutes) {
        return setEarlyLeaveToleranceMinutes(Long.valueOf(earlyLeaveToleranceMinutes));
    }

    /**
     * Redondeo de marcas: 0 (como se marcó), 5, 10 o 15 minutos. La marca no cambia; cuenta redondeada.
     */
    public Long getRoundMinutes() {
        return roundMinutes;
    }

    public UpdateAttendanceSettingsParams setRoundMinutes(Long roundMinutes) {
        this.roundMinutes = roundMinutes;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setRoundMinutes(long roundMinutes) {
        return setRoundMinutes(Long.valueOf(roundMinutes));
    }

    /**
     * Hacia dónde se redondea: nearest (al más cercano), company (a favor de la empresa: entrada hacia arriba, salida hacia abajo) o employee (a favor del empleado: entrada hacia abajo, salida hacia arriba). Los retardos y las salidas anticipadas se miden con la marca como se hizo; el redondeo solo mueve el tiempo trabajado. Aviso: redondear a favor de la empresa puede quitarle al trabajador tiempo que sí trabajó; consúltelo con su abogado laboral.
     * <p>
     * Valores: nearest, company, employee.
     */
    public String getRoundMode() {
        return roundMode;
    }

    public UpdateAttendanceSettingsParams setRoundMode(String roundMode) {
        this.roundMode = roundMode;
        return this;
    }

    /**
     * true (por omisión): llegar antes de la entrada cuenta como horas extra; false: el día cuenta desde la hora de entrada.
     */
    public Boolean getEarlyArrivalOvertime() {
        return earlyArrivalOvertime;
    }

    public UpdateAttendanceSettingsParams setEarlyArrivalOvertime(Boolean earlyArrivalOvertime) {
        this.earlyArrivalOvertime = earlyArrivalOvertime;
        return this;
    }

    /**
     * Bloque mínimo de horas extra: 0 (cada minuto), 15, 30 o 60. Las horas extra cuentan solo en bloques completos.
     */
    public Long getOvertimeBlockMinutes() {
        return overtimeBlockMinutes;
    }

    public UpdateAttendanceSettingsParams setOvertimeBlockMinutes(Long overtimeBlockMinutes) {
        this.overtimeBlockMinutes = overtimeBlockMinutes;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setOvertimeBlockMinutes(long overtimeBlockMinutes) {
        return setOvertimeBlockMinutes(Long.valueOf(overtimeBlockMinutes));
    }

    /**
     * Retardos que suman una falta (2 a 10), o null para apagarlo. La LFT no lo prevé por sí sola: debe estar en el reglamento interior de trabajo (art. 423).
     */
    public Long getLatesPerAbsence() {
        return latesPerAbsence;
    }

    public UpdateAttendanceSettingsParams setLatesPerAbsence(Long latesPerAbsence) {
        this.latesPerAbsence = latesPerAbsence;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setLatesPerAbsence(long latesPerAbsence) {
        return setLatesPerAbsence(Long.valueOf(latesPerAbsence));
    }

    /**
     * Dónde se cuentan esos retardos: period (el periodo de pago) o month (el mes de calendario).
     * <p>
     * Valores: period, month.
     */
    public String getLatesScope() {
        return latesScope;
    }

    public UpdateAttendanceSettingsParams setLatesScope(String latesScope) {
        this.latesScope = latesScope;
        return this;
    }

    /**
     * Horas para emparejar: cuánto espera una entrada a su salida (12 a 26; por omisión 16). Ponga 26 para guardias de 24 horas.
     */
    public Long getPairHours() {
        return pairHours;
    }

    public UpdateAttendanceSettingsParams setPairHours(Long pairHours) {
        this.pairHours = pairHours;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setPairHours(long pairHours) {
        return setPairHours(Long.valueOf(pairHours));
    }

    /**
     * Pagar como horas extra lo que pase de la semana legal en guardias (24×24, 24×48). false (por omisión): las horas de guardia cuentan en la semana y lo que pase de la jornada semanal sale como aviso (guardia_excess_minutes), sin pagarse como horas extra; true: se pagan como horas extra (dobles y luego triples, con los mismos topes). La ley no lo resuelve: consúltelo con su abogado laboral.
     */
    public Boolean getGuardiaOvertime() {
        return guardiaOvertime;
    }

    public UpdateAttendanceSettingsParams setGuardiaOvertime(Boolean guardiaOvertime) {
        this.guardiaOvertime = guardiaOvertime;
        return this;
    }

    /**
     * true: cada empleado puede pedir desde su enlace una corrección (una marca que olvidó o que hizo mal), con su motivo; se aprueba o se rechaza con /v1/attendance/requests. Por omisión true en empresas nuevas (al agregar su primer lugar) y false en las que ya usaban Asistencia.
     */
    public Boolean getCorrectionRequests() {
        return correctionRequests;
    }

    public UpdateAttendanceSettingsParams setCorrectionRequests(Boolean correctionRequests) {
        this.correctionRequests = correctionRequests;
        return this;
    }

    /**
     * Hasta cuántos días atrás puede pedirla (1 a 31). Por omisión 7.
     */
    public Long getCorrectionDays() {
        return correctionDays;
    }

    public UpdateAttendanceSettingsParams setCorrectionDays(Long correctionDays) {
        this.correctionDays = correctionDays;
        return this;
    }

    @JsonIgnore
    public UpdateAttendanceSettingsParams setCorrectionDays(long correctionDays) {
        return setCorrectionDays(Long.valueOf(correctionDays));
    }
}
