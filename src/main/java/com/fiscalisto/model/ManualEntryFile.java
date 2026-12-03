// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * ManualEntryFile: Un archivo guardado con una póliza a mano: el estado de cuenta, un contrato, el cálculo de una provisión.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ManualEntryFile {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Su póliza (mje_…).
     */
    @JsonProperty("manual_entry")
    private String manualEntry;

    /**
     * Su nombre.
     */
    @JsonProperty("file_name")
    private String fileName;

    /**
     * Su tipo (application/pdf…).
     */
    @JsonProperty("content_type")
    private String contentType;

    /**
     * Su tamaño en bytes.
     */
    @JsonProperty("size")
    private Long size;

    /**
     * Quién lo subió (su nombre), o null si fue la API de un emisor.
     */
    @JsonProperty("uploaded_by")
    private String uploadedBy;

    /**
     * Cuándo se subió.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public ManualEntryFile setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public ManualEntryFile setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public ManualEntryFile setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public ManualEntryFile setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ManualEntryFile setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public ManualEntryFile setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Su póliza (mje_…).
     */
    public String getManualEntry() {
        return manualEntry;
    }

    public ManualEntryFile setManualEntry(String manualEntry) {
        this.manualEntry = manualEntry;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getFileName() {
        return fileName;
    }

    public ManualEntryFile setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * Su tipo (application/pdf…).
     */
    public String getContentType() {
        return contentType;
    }

    public ManualEntryFile setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }

    /**
     * Su tamaño en bytes.
     */
    public Long getSize() {
        return size;
    }

    public ManualEntryFile setSize(Long size) {
        this.size = size;
        return this;
    }

    @JsonIgnore
    public ManualEntryFile setSize(long size) {
        return setSize(Long.valueOf(size));
    }

    /**
     * Quién lo subió (su nombre), o null si fue la API de un emisor.
     */
    public String getUploadedBy() {
        return uploadedBy;
    }

    public ManualEntryFile setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
        return this;
    }

    /**
     * Cuándo se subió.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public ManualEntryFile setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
