// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateCollectionSettingsParamsTemplatesDueToday: UpdateCollectionSettingsParamsTemplatesDueToday.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateCollectionSettingsParamsTemplatesDueToday {
    /**
     * El asunto del correo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("subject")
    private String subject;

    /**
     * El texto del correo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("body")
    private String body;

    /**
     * El asunto del correo.
     * <p>
     * Obligatorio.
     */
    public String getSubject() {
        return subject;
    }

    public UpdateCollectionSettingsParamsTemplatesDueToday setSubject(String subject) {
        this.subject = subject;
        return this;
    }

    /**
     * El texto del correo.
     * <p>
     * Obligatorio.
     */
    public String getBody() {
        return body;
    }

    public UpdateCollectionSettingsParamsTemplatesDueToday setBody(String body) {
        this.body = body;
        return this;
    }
}
