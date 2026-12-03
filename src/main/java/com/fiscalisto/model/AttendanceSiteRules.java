// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * AttendanceSiteRules: Las reglas que aplican ahí: las suyas, si no las de la empresa.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AttendanceSiteRules {
    /**
     * Las formas de checar que aplican.
     */
    @JsonProperty("methods")
    private List<String> methods;

    /**
     * La regla de ubicación que aplica.
     * <p>
     * Valores: off, flag, block.
     */
    @JsonProperty("location_policy")
    private String locationPolicy;

    /**
     * La foto al checar que aplica.
     * <p>
     * Valores: off, optional, required.
     */
    @JsonProperty("photo_policy")
    private String photoPolicy;

    /**
     * Horas que se acepta una marca sin conexión.
     */
    @JsonProperty("offline_hours")
    private Long offlineHours;

    /**
     * Las formas de checar que aplican.
     */
    public List<String> getMethods() {
        return methods;
    }

    public AttendanceSiteRules setMethods(List<String> methods) {
        this.methods = methods;
        return this;
    }

    /**
     * La regla de ubicación que aplica.
     * <p>
     * Valores: off, flag, block.
     */
    public String getLocationPolicy() {
        return locationPolicy;
    }

    public AttendanceSiteRules setLocationPolicy(String locationPolicy) {
        this.locationPolicy = locationPolicy;
        return this;
    }

    /**
     * La foto al checar que aplica.
     * <p>
     * Valores: off, optional, required.
     */
    public String getPhotoPolicy() {
        return photoPolicy;
    }

    public AttendanceSiteRules setPhotoPolicy(String photoPolicy) {
        this.photoPolicy = photoPolicy;
        return this;
    }

    /**
     * Horas que se acepta una marca sin conexión.
     */
    public Long getOfflineHours() {
        return offlineHours;
    }

    public AttendanceSiteRules setOfflineHours(Long offlineHours) {
        this.offlineHours = offlineHours;
        return this;
    }

    @JsonIgnore
    public AttendanceSiteRules setOfflineHours(long offlineHours) {
        return setOfflineHours(Long.valueOf(offlineHours));
    }
}
