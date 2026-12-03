// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * VatRefundRequestInformationRequest: VatRefundRequestInformationRequest.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class VatRefundRequestInformationRequest {
    /**
     * Cuándo se notificó.
     */
    @JsonProperty("notified_on")
    private String notifiedOn;

    /**
     * Días hábiles para contestarlo (20 o 10).
     */
    @JsonProperty("business_days")
    private Long businessDays;

    /**
     * Cuándo se contestó, o null si está pendiente.
     */
    @JsonProperty("answered_on")
    private String answeredOn;

    /**
     * Cuándo se notificó.
     */
    public String getNotifiedOn() {
        return notifiedOn;
    }

    public VatRefundRequestInformationRequest setNotifiedOn(String notifiedOn) {
        this.notifiedOn = notifiedOn;
        return this;
    }

    /**
     * Días hábiles para contestarlo (20 o 10).
     */
    public Long getBusinessDays() {
        return businessDays;
    }

    public VatRefundRequestInformationRequest setBusinessDays(Long businessDays) {
        this.businessDays = businessDays;
        return this;
    }

    @JsonIgnore
    public VatRefundRequestInformationRequest setBusinessDays(long businessDays) {
        return setBusinessDays(Long.valueOf(businessDays));
    }

    /**
     * Cuándo se contestó, o null si está pendiente.
     */
    public String getAnsweredOn() {
        return answeredOn;
    }

    public VatRefundRequestInformationRequest setAnsweredOn(String answeredOn) {
        this.answeredOn = answeredOn;
        return this;
    }
}
