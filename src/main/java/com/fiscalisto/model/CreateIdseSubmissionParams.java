// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * CreateIdseSubmissionParams: los campos de «Enviar movimientos directamente al IDSE».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateIdseSubmissionParams {
    /**
     * El emisor (iss_…) cuyos movimientos se envían. Opcional si la cuenta tiene un solo emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Los movimientos pendientes (imv_…) a presentar en el IDSE, hasta 500 por solicitud. Si se omite, se envían todos los movimientos pendientes listos del emisor.
     */
    @JsonProperty("movements")
    private List<String> movements;

    /**
     * La guía de 5 dígitos de su subdelegación del IMSS. Si se omite, usa la configurada para el emisor.
     */
    @JsonProperty("guide")
    private String guide;

    /**
     * Cuando el emisor tiene varios registros patronales: mapa { registro_patronal: guia_5_digitos }. Tiene prioridad sobre la guía guardada y sobre guide.
     */
    @JsonProperty("guides")
    private Map<String, String> guides;

    /**
     * Opcional cuando se omite movements: envía solo los movimientos pendientes listos de ese registro patronal.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * El emisor (iss_…) cuyos movimientos se envían. Opcional si la cuenta tiene un solo emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateIdseSubmissionParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Los movimientos pendientes (imv_…) a presentar en el IDSE, hasta 500 por solicitud. Si se omite, se envían todos los movimientos pendientes listos del emisor.
     */
    public List<String> getMovements() {
        return movements;
    }

    public CreateIdseSubmissionParams setMovements(List<String> movements) {
        this.movements = movements;
        return this;
    }

    /**
     * La guía de 5 dígitos de su subdelegación del IMSS. Si se omite, usa la configurada para el emisor.
     */
    public String getGuide() {
        return guide;
    }

    public CreateIdseSubmissionParams setGuide(String guide) {
        this.guide = guide;
        return this;
    }

    /**
     * Cuando el emisor tiene varios registros patronales: mapa { registro_patronal: guia_5_digitos }. Tiene prioridad sobre la guía guardada y sobre guide.
     */
    public Map<String, String> getGuides() {
        return guides;
    }

    public CreateIdseSubmissionParams setGuides(Map<String, String> guides) {
        this.guides = guides;
        return this;
    }

    /**
     * Opcional cuando se omite movements: envía solo los movimientos pendientes listos de ese registro patronal.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public CreateIdseSubmissionParams setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }
}
