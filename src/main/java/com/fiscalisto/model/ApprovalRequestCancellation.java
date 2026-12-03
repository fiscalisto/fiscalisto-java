// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ApprovalRequestCancellation: ApprovalRequestCancellation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovalRequestCancellation {
    /**
     * El motivo de cancelación del SAT (01 a 04).
     */
    @JsonProperty("motive")
    private String motive;

    /**
     * El folio fiscal de la factura que la sustituye (motivo 01), o null.
     */
    @JsonProperty("substitution")
    private String substitution;

    /**
     * El motivo de cancelación del SAT (01 a 04).
     */
    public String getMotive() {
        return motive;
    }

    public ApprovalRequestCancellation setMotive(String motive) {
        this.motive = motive;
        return this;
    }

    /**
     * El folio fiscal de la factura que la sustituye (motivo 01), o null.
     */
    public String getSubstitution() {
        return substitution;
    }

    public ApprovalRequestCancellation setSubstitution(String substitution) {
        this.substitution = substitution;
        return this;
    }
}
