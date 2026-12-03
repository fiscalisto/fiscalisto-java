// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CollectionSettingsTemplatesBeforeDue: CollectionSettingsTemplatesBeforeDue.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionSettingsTemplatesBeforeDue {
    /**
     * El asunto del correo.
     */
    @JsonProperty("subject")
    private String subject;

    /**
     * El texto del correo.
     */
    @JsonProperty("body")
    private String body;

    /**
     * El asunto del correo.
     */
    public String getSubject() {
        return subject;
    }

    public CollectionSettingsTemplatesBeforeDue setSubject(String subject) {
        this.subject = subject;
        return this;
    }

    /**
     * El texto del correo.
     */
    public String getBody() {
        return body;
    }

    public CollectionSettingsTemplatesBeforeDue setBody(String body) {
        this.body = body;
        return this;
    }
}
