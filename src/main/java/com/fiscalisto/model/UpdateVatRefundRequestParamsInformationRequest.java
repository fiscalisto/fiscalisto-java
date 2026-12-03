// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateVatRefundRequestParamsInformationRequest: UpdateVatRefundRequestParamsInformationRequest.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateVatRefundRequestParamsInformationRequest {
    /**
     * Cuándo se lo notificaron (el día que abrió el mensaje del Buzón Tributario).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("notified_on")
    private String notifiedOn;

    /**
     * Días hábiles para contestar: 20 el primero, 10 el segundo.
     */
    @JsonProperty("business_days")
    private Object businessDays;

    /**
     * Cuándo lo contestó; null mientras está pendiente.
     */
    @JsonProperty("answered_on")
    private String answeredOn;

    /**
     * Cuándo se lo notificaron (el día que abrió el mensaje del Buzón Tributario).
     * <p>
     * Obligatorio.
     */
    public String getNotifiedOn() {
        return notifiedOn;
    }

    public UpdateVatRefundRequestParamsInformationRequest setNotifiedOn(String notifiedOn) {
        this.notifiedOn = notifiedOn;
        return this;
    }

    /**
     * Días hábiles para contestar: 20 el primero, 10 el segundo.
     */
    public Object getBusinessDays() {
        return businessDays;
    }

    public UpdateVatRefundRequestParamsInformationRequest setBusinessDays(Object businessDays) {
        this.businessDays = businessDays;
        return this;
    }

    /**
     * Cuándo lo contestó; null mientras está pendiente.
     */
    public String getAnsweredOn() {
        return answeredOn;
    }

    public UpdateVatRefundRequestParamsInformationRequest setAnsweredOn(String answeredOn) {
        this.answeredOn = answeredOn;
        return this;
    }
}
