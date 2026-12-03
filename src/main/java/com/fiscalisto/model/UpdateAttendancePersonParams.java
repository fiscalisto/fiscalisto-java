// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * UpdateAttendancePersonParams: los campos de «Cambiar la asistencia de un empleado».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAttendancePersonParams {
    /**
     * Dónde marca (ast_…), o null: en cualquier lugar.
     */
    @JsonProperty("site")
    private String site;

    /**
     * Su horario propio; null: la jornada de la empresa.
     */
    @JsonProperty("schedule")
    private List<UpdateAttendancePersonParamsScheduleItem> schedule;

    /**
     * Su rol de turnos (reemplaza su semana), o null para quitarlo.
     */
    @JsonProperty("rotation")
    private UpdateAttendancePersonParamsRotation rotation;

    /**
     * true: puede marcar fuera de su lugar (home office), con su ubicación.
     */
    @JsonProperty("remote_allowed")
    private Boolean remoteAllowed;

    /**
     * Sus propias formas de checar (kiosk_qr, printed_qr, kiosk_pin); null: las de su lugar. Marcar fuera sigue a remote_allowed.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * Su propia foto al checar (off, optional, required); null: la de su lugar. Pedir foto necesita el aviso de privacidad aceptado.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Dónde marca (ast_…), o null: en cualquier lugar.
     */
    public String getSite() {
        return site;
    }

    public UpdateAttendancePersonParams setSite(String site) {
        this.site = site;
        return this;
    }

    /**
     * Su horario propio; null: la jornada de la empresa.
     */
    public List<UpdateAttendancePersonParamsScheduleItem> getSchedule() {
        return schedule;
    }

    public UpdateAttendancePersonParams setSchedule(List<UpdateAttendancePersonParamsScheduleItem> schedule) {
        this.schedule = schedule;
        return this;
    }

    /**
     * Su rol de turnos (reemplaza su semana), o null para quitarlo.
     */
    public UpdateAttendancePersonParamsRotation getRotation() {
        return rotation;
    }

    public UpdateAttendancePersonParams setRotation(UpdateAttendancePersonParamsRotation rotation) {
        this.rotation = rotation;
        return this;
    }

    /**
     * true: puede marcar fuera de su lugar (home office), con su ubicación.
     */
    public Boolean getRemoteAllowed() {
        return remoteAllowed;
    }

    public UpdateAttendancePersonParams setRemoteAllowed(Boolean remoteAllowed) {
        this.remoteAllowed = remoteAllowed;
        return this;
    }

    /**
     * Sus propias formas de checar (kiosk_qr, printed_qr, kiosk_pin); null: las de su lugar. Marcar fuera sigue a remote_allowed.
     */
    public List<String> getMethods() {
        return methods;
    }

    public UpdateAttendancePersonParams setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * Su propia foto al checar (off, optional, required); null: la de su lugar. Pedir foto necesita el aviso de privacidad aceptado.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public UpdateAttendancePersonParams setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }
}
