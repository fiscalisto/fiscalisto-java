// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * IdseEmisionRegistrationFile: IdseEmisionRegistrationFile.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionRegistrationFile {
    /**
     * Tipo de archivo (ema_pdf, eba_pdf, ema_xls, eba_xls).
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Tipo de archivo (ema_pdf, eba_pdf, ema_xls, eba_xls).
     */
    public String getKind() {
        return kind;
    }

    public IdseEmisionRegistrationFile setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Nombre.
     */
    public String getName() {
        return name;
    }

    public IdseEmisionRegistrationFile setName(String name) {
        this.name = name;
        return this;
    }
}
