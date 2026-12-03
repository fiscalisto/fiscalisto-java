// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * ApproveApprovalRequestParams: los campos de «Aprobar».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApproveApprovalRequestParams {
    /**
     * Las claves (key) de los avisos que confirma al timbrar una factura (posible duplicado, cliente en la lista 69-B…), las que trajo approval_needs_confirmation.
     */
    @JsonProperty("acknowledged")
    private List<String> acknowledged;

    /**
     * Las claves (key) de los avisos que confirma al timbrar una factura (posible duplicado, cliente en la lista 69-B…), las que trajo approval_needs_confirmation.
     */
    public List<String> getAcknowledged() {
        return acknowledged;
    }

    public ApproveApprovalRequestParams setAcknowledged(List<String> acknowledged) {
        this.acknowledged = acknowledged;
        return this;
    }
}
