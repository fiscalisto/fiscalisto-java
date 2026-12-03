// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ConnectIdseParams: los campos de «Conectar o actualizar el IDSE de un emisor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectIdseParams {
    /**
     * Con qué e.firma inicia sesión en el IDSE: own usa la e.firma guardada del emisor (POST /v1/issuers/{id}/efirma con keep_for_downloads: true); representative usa la e.firma de una persona física (representante legal) mandada en representative.
     * <p>
     * Valores: own, representative.
     */
    @JsonProperty("signer")
    private String signer;

    /**
     * Certificado (.cer), llave privada (.key) en base64 y contraseña de la e.firma del representante legal (persona física, RFC de 13 caracteres). Requerido la primera vez que signer es representative; opcional al actualizar banderas si ya está guardada.
     */
    @JsonProperty("representative")
    private ConnectIdseParamsRepresentative representative;

    /**
     * true permite enviar movimientos directamente al IDSE con POST /v1/idse_submissions; false deja la conexión solo de lectura (lotes, constancias y emisiones).
     */
    @JsonProperty("send_enabled")
    private Boolean sendEnabled;

    /**
     * true habilita la revisión automática en segundo plano en empresas con el módulo Nómina. En emisores de API, los envíos pagados siempre se concilian automáticamente al procesarse su lote y las revisiones bajo demanda se piden con POST /v1/issuers/{id}/idse/sync.
     */
    @JsonProperty("sync_enabled")
    private Boolean syncEnabled;

    /**
     * true prueba la conexión con el IDSE inmediatamente después de guardarla y devuelve los registros patronales encontrados.
     */
    @JsonProperty("test")
    private Boolean test;

    /**
     * Con qué e.firma inicia sesión en el IDSE: own usa la e.firma guardada del emisor (POST /v1/issuers/{id}/efirma con keep_for_downloads: true); representative usa la e.firma de una persona física (representante legal) mandada en representative.
     * <p>
     * Valores: own, representative.
     */
    public String getSigner() {
        return signer;
    }

    public ConnectIdseParams setSigner(String signer) {
        this.signer = signer;
        return this;
    }

    /**
     * Certificado (.cer), llave privada (.key) en base64 y contraseña de la e.firma del representante legal (persona física, RFC de 13 caracteres). Requerido la primera vez que signer es representative; opcional al actualizar banderas si ya está guardada.
     */
    public ConnectIdseParamsRepresentative getRepresentative() {
        return representative;
    }

    public ConnectIdseParams setRepresentative(ConnectIdseParamsRepresentative representative) {
        this.representative = representative;
        return this;
    }

    /**
     * true permite enviar movimientos directamente al IDSE con POST /v1/idse_submissions; false deja la conexión solo de lectura (lotes, constancias y emisiones).
     */
    public Boolean getSendEnabled() {
        return sendEnabled;
    }

    public ConnectIdseParams setSendEnabled(Boolean sendEnabled) {
        this.sendEnabled = sendEnabled;
        return this;
    }

    /**
     * true habilita la revisión automática en segundo plano en empresas con el módulo Nómina. En emisores de API, los envíos pagados siempre se concilian automáticamente al procesarse su lote y las revisiones bajo demanda se piden con POST /v1/issuers/{id}/idse/sync.
     */
    public Boolean getSyncEnabled() {
        return syncEnabled;
    }

    public ConnectIdseParams setSyncEnabled(Boolean syncEnabled) {
        this.syncEnabled = syncEnabled;
        return this;
    }

    /**
     * true prueba la conexión con el IDSE inmediatamente después de guardarla y devuelve los registros patronales encontrados.
     */
    public Boolean getTest() {
        return test;
    }

    public ConnectIdseParams setTest(Boolean test) {
        this.test = test;
        return this;
    }
}
