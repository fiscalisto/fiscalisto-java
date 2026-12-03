// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * IdseConnection: La conexión directa con el IDSE del IMSS de un emisor.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseConnection {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño de la conexión.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true si este emisor tiene una conexión configurada con el IDSE.
     */
    @JsonProperty("connected")
    private Boolean connected;

    /**
     * e.firma usada para iniciar sesión: own o representative.
     * <p>
     * Valores: own, representative.
     */
    @JsonProperty("signer")
    private String signer;

    /**
     * RFC de la e.firma con la que se firma ante el IDSE.
     */
    @JsonProperty("signer_rfc")
    private String signerRfc;

    /**
     * Vigencia del certificado de la e.firma (ISO 8601).
     */
    @JsonProperty("certificate_valid_to")
    private String certificateValidTo;

    /**
     * Registros patronales devueltos por el IDSE al probar la conexión.
     */
    @JsonProperty("employer_registrations")
    private List<String> employerRegistrations;

    /**
     * Estado de la conexión: untested, ok o error.
     * <p>
     * Valores: untested, ok, error.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Si permite enviar movimientos directos al IDSE.
     */
    @JsonProperty("send_enabled")
    private Boolean sendEnabled;

    /**
     * Si revisa lotes, constancias y emisiones automáticamente.
     */
    @JsonProperty("sync_enabled")
    private Boolean syncEnabled;

    /**
     * Última prueba de conexión.
     */
    @JsonProperty("checked_at")
    private String checkedAt;

    /**
     * Última revisión exitosa del IDSE.
     */
    @JsonProperty("synced_at")
    private String syncedAt;

    /**
     * Próxima revisión programada.
     */
    @JsonProperty("next_sync_at")
    private String nextSyncAt;

    /**
     * Fallos seguidos al revisar el IDSE (se reinicia al éxito).
     */
    @JsonProperty("sync_failures")
    private Long syncFailures;

    /**
     * Último error al iniciar sesión o revisar el IDSE.
     */
    @JsonProperty("last_error")
    private IdseConnectionLastError lastError;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseConnection setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public IdseConnection setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño de la conexión.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IdseConnection setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseConnection setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IdseConnection setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true si este emisor tiene una conexión configurada con el IDSE.
     */
    public Boolean getConnected() {
        return connected;
    }

    public IdseConnection setConnected(Boolean connected) {
        this.connected = connected;
        return this;
    }

    /**
     * e.firma usada para iniciar sesión: own o representative.
     * <p>
     * Valores: own, representative.
     */
    public String getSigner() {
        return signer;
    }

    public IdseConnection setSigner(String signer) {
        this.signer = signer;
        return this;
    }

    /**
     * RFC de la e.firma con la que se firma ante el IDSE.
     */
    public String getSignerRfc() {
        return signerRfc;
    }

    public IdseConnection setSignerRfc(String signerRfc) {
        this.signerRfc = signerRfc;
        return this;
    }

    /**
     * Vigencia del certificado de la e.firma (ISO 8601).
     */
    public String getCertificateValidTo() {
        return certificateValidTo;
    }

    public IdseConnection setCertificateValidTo(String certificateValidTo) {
        this.certificateValidTo = certificateValidTo;
        return this;
    }

    /**
     * Registros patronales devueltos por el IDSE al probar la conexión.
     */
    public List<String> getEmployerRegistrations() {
        return employerRegistrations;
    }

    public IdseConnection setEmployerRegistrations(List<String> employerRegistrations) {
        this.employerRegistrations = employerRegistrations;
        return this;
    }

    /**
     * Estado de la conexión: untested, ok o error.
     * <p>
     * Valores: untested, ok, error.
     */
    public String getStatus() {
        return status;
    }

    public IdseConnection setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Si permite enviar movimientos directos al IDSE.
     */
    public Boolean getSendEnabled() {
        return sendEnabled;
    }

    public IdseConnection setSendEnabled(Boolean sendEnabled) {
        this.sendEnabled = sendEnabled;
        return this;
    }

    /**
     * Si revisa lotes, constancias y emisiones automáticamente.
     */
    public Boolean getSyncEnabled() {
        return syncEnabled;
    }

    public IdseConnection setSyncEnabled(Boolean syncEnabled) {
        this.syncEnabled = syncEnabled;
        return this;
    }

    /**
     * Última prueba de conexión.
     */
    public String getCheckedAt() {
        return checkedAt;
    }

    public IdseConnection setCheckedAt(String checkedAt) {
        this.checkedAt = checkedAt;
        return this;
    }

    /**
     * Última revisión exitosa del IDSE.
     */
    public String getSyncedAt() {
        return syncedAt;
    }

    public IdseConnection setSyncedAt(String syncedAt) {
        this.syncedAt = syncedAt;
        return this;
    }

    /**
     * Próxima revisión programada.
     */
    public String getNextSyncAt() {
        return nextSyncAt;
    }

    public IdseConnection setNextSyncAt(String nextSyncAt) {
        this.nextSyncAt = nextSyncAt;
        return this;
    }

    /**
     * Fallos seguidos al revisar el IDSE (se reinicia al éxito).
     */
    public Long getSyncFailures() {
        return syncFailures;
    }

    public IdseConnection setSyncFailures(Long syncFailures) {
        this.syncFailures = syncFailures;
        return this;
    }

    @JsonIgnore
    public IdseConnection setSyncFailures(long syncFailures) {
        return setSyncFailures(Long.valueOf(syncFailures));
    }

    /**
     * Último error al iniciar sesión o revisar el IDSE.
     */
    public IdseConnectionLastError getLastError() {
        return lastError;
    }

    public IdseConnection setLastError(IdseConnectionLastError lastError) {
        this.lastError = lastError;
        return this;
    }
}
