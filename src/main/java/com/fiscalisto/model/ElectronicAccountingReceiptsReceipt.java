// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ElectronicAccountingReceiptsReceipt: ElectronicAccountingReceiptsReceipt.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ElectronicAccountingReceiptsReceipt {
    /**
     * El mes (1 a 12; 13 la balanza ajustada al cierre).
     */
    @JsonProperty("month")
    private Long month;

    /**
     * trial_balance (balanza), chart_of_accounts (catálogo) u other.
     * <p>
     * Valores: trial_balance, chart_of_accounts, other.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * El tipo de archivo, como lo dice el SAT.
     */
    @JsonProperty("file_type")
    private String fileType;

    /**
     * Normal o complementaria, como lo dice el SAT.
     */
    @JsonProperty("submission_type")
    private String submissionType;

    /**
     * El motivo de un envío de pólizas o auxiliares, o null.
     */
    @JsonProperty("reason")
    private String reason;

    /**
     * Su folio.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * Cuándo lo recibió el SAT, o null.
     */
    @JsonProperty("received_at")
    private String receivedAt;

    /**
     * Su estado en el SAT (Aceptado, Rechazado…).
     */
    @JsonProperty("status")
    private String status;

    /**
     * Los motivos de un rechazo, o null.
     */
    @JsonProperty("messages")
    private String messages;

    /**
     * El mes (1 a 12; 13 la balanza ajustada al cierre).
     */
    public Long getMonth() {
        return month;
    }

    public ElectronicAccountingReceiptsReceipt setMonth(Long month) {
        this.month = month;
        return this;
    }

    @JsonIgnore
    public ElectronicAccountingReceiptsReceipt setMonth(long month) {
        return setMonth(Long.valueOf(month));
    }

    /**
     * trial_balance (balanza), chart_of_accounts (catálogo) u other.
     * <p>
     * Valores: trial_balance, chart_of_accounts, other.
     */
    public String getKind() {
        return kind;
    }

    public ElectronicAccountingReceiptsReceipt setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * El tipo de archivo, como lo dice el SAT.
     */
    public String getFileType() {
        return fileType;
    }

    public ElectronicAccountingReceiptsReceipt setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }

    /**
     * Normal o complementaria, como lo dice el SAT.
     */
    public String getSubmissionType() {
        return submissionType;
    }

    public ElectronicAccountingReceiptsReceipt setSubmissionType(String submissionType) {
        this.submissionType = submissionType;
        return this;
    }

    /**
     * El motivo de un envío de pólizas o auxiliares, o null.
     */
    public String getReason() {
        return reason;
    }

    public ElectronicAccountingReceiptsReceipt setReason(String reason) {
        this.reason = reason;
        return this;
    }

    /**
     * Su folio.
     */
    public String getFolio() {
        return folio;
    }

    public ElectronicAccountingReceiptsReceipt setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * Cuándo lo recibió el SAT, o null.
     */
    public String getReceivedAt() {
        return receivedAt;
    }

    public ElectronicAccountingReceiptsReceipt setReceivedAt(String receivedAt) {
        this.receivedAt = receivedAt;
        return this;
    }

    /**
     * Su estado en el SAT (Aceptado, Rechazado…).
     */
    public String getStatus() {
        return status;
    }

    public ElectronicAccountingReceiptsReceipt setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Los motivos de un rechazo, o null.
     */
    public String getMessages() {
        return messages;
    }

    public ElectronicAccountingReceiptsReceipt setMessages(String messages) {
        this.messages = messages;
        return this;
    }
}
