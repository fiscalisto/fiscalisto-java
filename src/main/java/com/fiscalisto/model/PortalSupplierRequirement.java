// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PortalSupplierRequirement: Lo que un proveedor del portal subió para un requisito de su alta, y su revisión.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PortalSupplierRequirement {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El requisito que se le pide al proveedor.
     */
    @JsonProperty("requirement")
    private SupplierPortalRequirement requirement;

    /**
     * missing, pending (espera revisión), rejected, approved, expiring o expired.
     * <p>
     * Valores: missing, pending, rejected, approved, expiring, expired.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Un campo: lo que contestó.
     */
    @JsonProperty("value")
    private String value;

    /**
     * Un documento: su archivo.
     */
    @JsonProperty("file_name")
    private String fileName;

    /**
     * Lo que Fiscalisto vio mal al leerlo.
     */
    @JsonProperty("problem")
    private String problem;

    /**
     * Su fecha de emisión.
     */
    @JsonProperty("issued_on")
    private String issuedOn;

    /**
     * Cuándo vence.
     */
    @JsonProperty("expires_on")
    private String expiresOn;

    /**
     * El motivo del rechazo.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Cuándo lo subió.
     */
    @JsonProperty("submitted_at")
    private String submittedAt;

    /**
     * Cuándo se revisó.
     */
    @JsonProperty("reviewed_at")
    private String reviewedAt;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PortalSupplierRequirement setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El requisito que se le pide al proveedor.
     */
    public SupplierPortalRequirement getRequirement() {
        return requirement;
    }

    public PortalSupplierRequirement setRequirement(SupplierPortalRequirement requirement) {
        this.requirement = requirement;
        return this;
    }

    /**
     * missing, pending (espera revisión), rejected, approved, expiring o expired.
     * <p>
     * Valores: missing, pending, rejected, approved, expiring, expired.
     */
    public String getStatus() {
        return status;
    }

    public PortalSupplierRequirement setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Un campo: lo que contestó.
     */
    public String getValue() {
        return value;
    }

    public PortalSupplierRequirement setValue(String value) {
        this.value = value;
        return this;
    }

    /**
     * Un documento: su archivo.
     */
    public String getFileName() {
        return fileName;
    }

    public PortalSupplierRequirement setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * Lo que Fiscalisto vio mal al leerlo.
     */
    public String getProblem() {
        return problem;
    }

    public PortalSupplierRequirement setProblem(String problem) {
        this.problem = problem;
        return this;
    }

    /**
     * Su fecha de emisión.
     */
    public String getIssuedOn() {
        return issuedOn;
    }

    public PortalSupplierRequirement setIssuedOn(String issuedOn) {
        this.issuedOn = issuedOn;
        return this;
    }

    /**
     * Cuándo vence.
     */
    public String getExpiresOn() {
        return expiresOn;
    }

    public PortalSupplierRequirement setExpiresOn(String expiresOn) {
        this.expiresOn = expiresOn;
        return this;
    }

    /**
     * El motivo del rechazo.
     */
    public String getNote() {
        return note;
    }

    public PortalSupplierRequirement setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Cuándo lo subió.
     */
    public String getSubmittedAt() {
        return submittedAt;
    }

    public PortalSupplierRequirement setSubmittedAt(String submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }

    /**
     * Cuándo se revisó.
     */
    public String getReviewedAt() {
        return reviewedAt;
    }

    public PortalSupplierRequirement setReviewedAt(String reviewedAt) {
        this.reviewedAt = reviewedAt;
        return this;
    }
}
