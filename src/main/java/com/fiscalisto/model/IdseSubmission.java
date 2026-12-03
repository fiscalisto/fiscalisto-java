// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * IdseSubmission: Un archivo DISPMAG firmado y enviado directamente al IDSE del IMSS.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseSubmission {
    /**
     * Identificador del envío (ids_…).
     */
    @JsonProperty("id")
    private String id;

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
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Registro patronal de 11 caracteres con el que se envió el archivo.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Clave IMSS del archivo: 08 altas/reingresos, 07 modificaciones, 02 bajas.
     * <p>
     * Valores: 08, 07, 02.
     */
    @JsonProperty("kind_code")
    private String kindCode;

    /**
     * Tipo de movimientos incluidos en este envío.
     * <p>
     * Valores: alta_reingreso, modificacion_salario, baja.
     */
    @JsonProperty("movement_kind")
    private String movementKind;

    /**
     * Nombre del archivo DISPMAG subido al IDSE.
     */
    @JsonProperty("file_name")
    private String fileName;

    /**
     * Huella SHA-256 del archivo DISPMAG en Windows-1252.
     */
    @JsonProperty("content_sha256")
    private String contentSha256;

    /**
     * Cantidad de movimientos en el envío.
     */
    @JsonProperty("movements_count")
    private Long movementsCount;

    /**
     * Los movimientos (imv_…) incluidos en el envío.
     */
    @JsonProperty("movement_ids")
    private List<StringOr<ImssMovement>> movementIds;

    /**
     * Estado del envío: sending, sent, unconfirmed o failed.
     * <p>
     * Valores: sending, sent, unconfirmed, failed.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Número de lote asignado por el IMSS.
     */
    @JsonProperty("lote")
    private String lote;

    /**
     * El objeto lote (idl_…) una vez registrado por la revisión.
     */
    @JsonProperty("lote_id")
    private String loteId;

    /**
     * Motivo si el envío falló o quedó sin confirmar.
     */
    @JsonProperty("error")
    private String error;

    /**
     * RFC de la e.firma que firmó el envío.
     */
    @JsonProperty("signer_rfc")
    private String signerRfc;

    /**
     * Número de serie del certificado que firmó el envío.
     */
    @JsonProperty("certificate_serial")
    private String certificateSerial;

    /**
     * Cuándo inició el envío.
     */
    @JsonProperty("started_at")
    private String startedAt;

    /**
     * Cuándo terminó el envío.
     */
    @JsonProperty("finished_at")
    private String finishedAt;

    /**
     * Identificador del envío (ids_…).
     */
    public String getId() {
        return id;
    }

    public IdseSubmission setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseSubmission setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public IdseSubmission setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IdseSubmission setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseSubmission setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IdseSubmission setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Registro patronal de 11 caracteres con el que se envió el archivo.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public IdseSubmission setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Clave IMSS del archivo: 08 altas/reingresos, 07 modificaciones, 02 bajas.
     * <p>
     * Valores: 08, 07, 02.
     */
    public String getKindCode() {
        return kindCode;
    }

    public IdseSubmission setKindCode(String kindCode) {
        this.kindCode = kindCode;
        return this;
    }

    /**
     * Tipo de movimientos incluidos en este envío.
     * <p>
     * Valores: alta_reingreso, modificacion_salario, baja.
     */
    public String getMovementKind() {
        return movementKind;
    }

    public IdseSubmission setMovementKind(String movementKind) {
        this.movementKind = movementKind;
        return this;
    }

    /**
     * Nombre del archivo DISPMAG subido al IDSE.
     */
    public String getFileName() {
        return fileName;
    }

    public IdseSubmission setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * Huella SHA-256 del archivo DISPMAG en Windows-1252.
     */
    public String getContentSha256() {
        return contentSha256;
    }

    public IdseSubmission setContentSha256(String contentSha256) {
        this.contentSha256 = contentSha256;
        return this;
    }

    /**
     * Cantidad de movimientos en el envío.
     */
    public Long getMovementsCount() {
        return movementsCount;
    }

    public IdseSubmission setMovementsCount(Long movementsCount) {
        this.movementsCount = movementsCount;
        return this;
    }

    @JsonIgnore
    public IdseSubmission setMovementsCount(long movementsCount) {
        return setMovementsCount(Long.valueOf(movementsCount));
    }

    /**
     * Los movimientos (imv_…) incluidos en el envío.
     */
    public List<StringOr<ImssMovement>> getMovementIds() {
        return movementIds;
    }

    public IdseSubmission setMovementIds(List<StringOr<ImssMovement>> movementIds) {
        this.movementIds = movementIds;
        return this;
    }

    /**
     * Estado del envío: sending, sent, unconfirmed o failed.
     * <p>
     * Valores: sending, sent, unconfirmed, failed.
     */
    public String getStatus() {
        return status;
    }

    public IdseSubmission setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Número de lote asignado por el IMSS.
     */
    public String getLote() {
        return lote;
    }

    public IdseSubmission setLote(String lote) {
        this.lote = lote;
        return this;
    }

    /**
     * El objeto lote (idl_…) una vez registrado por la revisión.
     */
    public String getLoteId() {
        return loteId;
    }

    public IdseSubmission setLoteId(String loteId) {
        this.loteId = loteId;
        return this;
    }

    /**
     * Motivo si el envío falló o quedó sin confirmar.
     */
    public String getError() {
        return error;
    }

    public IdseSubmission setError(String error) {
        this.error = error;
        return this;
    }

    /**
     * RFC de la e.firma que firmó el envío.
     */
    public String getSignerRfc() {
        return signerRfc;
    }

    public IdseSubmission setSignerRfc(String signerRfc) {
        this.signerRfc = signerRfc;
        return this;
    }

    /**
     * Número de serie del certificado que firmó el envío.
     */
    public String getCertificateSerial() {
        return certificateSerial;
    }

    public IdseSubmission setCertificateSerial(String certificateSerial) {
        this.certificateSerial = certificateSerial;
        return this;
    }

    /**
     * Cuándo inició el envío.
     */
    public String getStartedAt() {
        return startedAt;
    }

    public IdseSubmission setStartedAt(String startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    /**
     * Cuándo terminó el envío.
     */
    public String getFinishedAt() {
        return finishedAt;
    }

    public IdseSubmission setFinishedAt(String finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }
}
