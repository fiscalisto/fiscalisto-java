// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * VatRefundRequestDeadlines: Los plazos que calcula Fiscalisto.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class VatRefundRequestDeadlines {
    /**
     * El día en que el SAT debe resolver (40 días hábiles, CFF art. 22), o null antes de presentarla o con un requerimiento pendiente.
     */
    @JsonProperty("sat_resolves_by")
    private String satResolvesBy;

    /**
     * Días hábiles hasta sat_resolves_by; negativo si el SAT va tarde.
     */
    @JsonProperty("business_days_to_resolve")
    private Long businessDaysToResolve;

    /**
     * El último día para contestar el requerimiento pendiente, o null.
     */
    @JsonProperty("information_request_due")
    private String informationRequestDue;

    /**
     * Días hábiles que el plazo se detuvo por requerimientos.
     */
    @JsonProperty("suspended_business_days")
    private Long suspendedBusinessDays;

    /**
     * true si el SAT no resolvió en plazo: debe intereses (CFF art. 22-A).
     */
    @JsonProperty("sat_late")
    private Boolean satLate;

    /**
     * Negada: el último día para el recurso de revocación, o null.
     */
    @JsonProperty("appeal_until")
    private String appealUntil;

    /**
     * El día en que el SAT debe resolver (40 días hábiles, CFF art. 22), o null antes de presentarla o con un requerimiento pendiente.
     */
    public String getSatResolvesBy() {
        return satResolvesBy;
    }

    public VatRefundRequestDeadlines setSatResolvesBy(String satResolvesBy) {
        this.satResolvesBy = satResolvesBy;
        return this;
    }

    /**
     * Días hábiles hasta sat_resolves_by; negativo si el SAT va tarde.
     */
    public Long getBusinessDaysToResolve() {
        return businessDaysToResolve;
    }

    public VatRefundRequestDeadlines setBusinessDaysToResolve(Long businessDaysToResolve) {
        this.businessDaysToResolve = businessDaysToResolve;
        return this;
    }

    @JsonIgnore
    public VatRefundRequestDeadlines setBusinessDaysToResolve(long businessDaysToResolve) {
        return setBusinessDaysToResolve(Long.valueOf(businessDaysToResolve));
    }

    /**
     * El último día para contestar el requerimiento pendiente, o null.
     */
    public String getInformationRequestDue() {
        return informationRequestDue;
    }

    public VatRefundRequestDeadlines setInformationRequestDue(String informationRequestDue) {
        this.informationRequestDue = informationRequestDue;
        return this;
    }

    /**
     * Días hábiles que el plazo se detuvo por requerimientos.
     */
    public Long getSuspendedBusinessDays() {
        return suspendedBusinessDays;
    }

    public VatRefundRequestDeadlines setSuspendedBusinessDays(Long suspendedBusinessDays) {
        this.suspendedBusinessDays = suspendedBusinessDays;
        return this;
    }

    @JsonIgnore
    public VatRefundRequestDeadlines setSuspendedBusinessDays(long suspendedBusinessDays) {
        return setSuspendedBusinessDays(Long.valueOf(suspendedBusinessDays));
    }

    /**
     * true si el SAT no resolvió en plazo: debe intereses (CFF art. 22-A).
     */
    public Boolean getSatLate() {
        return satLate;
    }

    public VatRefundRequestDeadlines setSatLate(Boolean satLate) {
        this.satLate = satLate;
        return this;
    }

    /**
     * Negada: el último día para el recurso de revocación, o null.
     */
    public String getAppealUntil() {
        return appealUntil;
    }

    public VatRefundRequestDeadlines setAppealUntil(String appealUntil) {
        this.appealUntil = appealUntil;
        return this;
    }
}
