// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * IdseConnectionLastError: IdseConnectionLastError.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseConnectionLastError {
    /**
     * Tipo de error del IDSE.
     * <p>
     * Valores: firewall, login, fiel, network, idse, session.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Código devuelto por el IDSE.
     */
    @JsonProperty("code")
    private String code;

    /**
     * Detalle legible del último error.
     */
    @JsonProperty("message")
    private String message;

    /**
     * Tipo de error del IDSE.
     * <p>
     * Valores: firewall, login, fiel, network, idse, session.
     */
    public String getKind() {
        return kind;
    }

    public IdseConnectionLastError setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Código devuelto por el IDSE.
     */
    public String getCode() {
        return code;
    }

    public IdseConnectionLastError setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Detalle legible del último error.
     */
    public String getMessage() {
        return message;
    }

    public IdseConnectionLastError setMessage(String message) {
        this.message = message;
        return this;
    }
}
