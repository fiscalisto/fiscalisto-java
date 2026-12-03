// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ConnectIdseParamsRepresentative: Certificado (.cer), llave privada (.key) en base64 y contraseña de la e.firma del representante legal (persona física, RFC de 13 caracteres). Requerido la primera vez que signer es representative; opcional al actualizar banderas si ya está guardada.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectIdseParamsRepresentative {
    /**
     * El archivo .cer en base64 (puede traer el prefijo data:).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("cer")
    private String cer;

    /**
     * El archivo .key en base64 (puede traer el prefijo data:).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("key")
    private String key;

    /**
     * La contraseña de la llave privada (.key). Se usa para abrirla y no se guarda en texto.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("password")
    private String password;

    /**
     * El archivo .cer en base64 (puede traer el prefijo data:).
     * <p>
     * Obligatorio.
     */
    public String getCer() {
        return cer;
    }

    public ConnectIdseParamsRepresentative setCer(String cer) {
        this.cer = cer;
        return this;
    }

    /**
     * El archivo .key en base64 (puede traer el prefijo data:).
     * <p>
     * Obligatorio.
     */
    public String getKey() {
        return key;
    }

    public ConnectIdseParamsRepresentative setKey(String key) {
        this.key = key;
        return this;
    }

    /**
     * La contraseña de la llave privada (.key). Se usa para abrirla y no se guarda en texto.
     * <p>
     * Obligatorio.
     */
    public String getPassword() {
        return password;
    }

    public ConnectIdseParamsRepresentative setPassword(String password) {
        this.password = password;
        return this;
    }
}
