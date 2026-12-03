// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * AnswerCancellationRequestParams: los campos de «Aceptar o rechazar una solicitud de cancelación».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AnswerCancellationRequestParams {
    /**
     * accept cancela el CFDI ante el SAT (deja de ser deducible y no se deshace); reject lo deja vigente.
     * <p>
     * Valores: accept, reject.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("answer")
    private String answer;

    /**
     * accept cancela el CFDI ante el SAT (deja de ser deducible y no se deshace); reject lo deja vigente.
     * <p>
     * Valores: accept, reject.
     * <p>
     * Obligatorio.
     */
    public String getAnswer() {
        return answer;
    }

    public AnswerCancellationRequestParams setAnswer(String answer) {
        this.answer = answer;
        return this;
    }
}
