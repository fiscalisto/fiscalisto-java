// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * SupplierPriceRequest: Precios nuevos que un proveedor propone en el Portal de proveedores.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierPriceRequest {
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
     * El proveedor (su RFC).
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * pending espera, approved, partial (aprobada en parte), rejected o withdrawn (el proveedor la retiró).
     * <p>
     * Valores: pending, approved, partial, rejected, withdrawn.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Desde cuándo valen los precios aprobados (AAAA-MM-DD).
     */
    @JsonProperty("starts_on")
    private String startsOn;

    /**
     * Por qué, en palabras del proveedor.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que se le respondió.
     */
    @JsonProperty("decision_note")
    private String decisionNote;

    /**
     * Cada producto con su precio de antes y el propuesto.
     */
    @JsonProperty("lines")
    private List<SupplierPriceRequestLine> lines;

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo se decidió.
     */
    @JsonProperty("decided_at")
    private String decidedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public SupplierPriceRequest setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public SupplierPriceRequest setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public SupplierPriceRequest setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public SupplierPriceRequest setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierPriceRequest setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public SupplierPriceRequest setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El proveedor (su RFC).
     */
    public String getSupplier() {
        return supplier;
    }

    public SupplierPriceRequest setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * pending espera, approved, partial (aprobada en parte), rejected o withdrawn (el proveedor la retiró).
     * <p>
     * Valores: pending, approved, partial, rejected, withdrawn.
     */
    public String getStatus() {
        return status;
    }

    public SupplierPriceRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Desde cuándo valen los precios aprobados (AAAA-MM-DD).
     */
    public String getStartsOn() {
        return startsOn;
    }

    public SupplierPriceRequest setStartsOn(String startsOn) {
        this.startsOn = startsOn;
        return this;
    }

    /**
     * Por qué, en palabras del proveedor.
     */
    public String getNote() {
        return note;
    }

    public SupplierPriceRequest setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo que se le respondió.
     */
    public String getDecisionNote() {
        return decisionNote;
    }

    public SupplierPriceRequest setDecisionNote(String decisionNote) {
        this.decisionNote = decisionNote;
        return this;
    }

    /**
     * Cada producto con su precio de antes y el propuesto.
     */
    public List<SupplierPriceRequestLine> getLines() {
        return lines;
    }

    public SupplierPriceRequest setLines(List<SupplierPriceRequestLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public SupplierPriceRequest setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo se decidió.
     */
    public String getDecidedAt() {
        return decidedAt;
    }

    public SupplierPriceRequest setDecidedAt(String decidedAt) {
        this.decidedAt = decidedAt;
        return this;
    }
}
