// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * ListPurchaseOrdersParams: los campos de «Listar órdenes de compra».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListPurchaseOrdersParams {
    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    @JsonProperty("starting_after")
    private String startingAfter;

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * draft, sent, partially_received, received, closed o canceled.
     * <p>
     * Valores: draft, sent, partially_received, received, closed, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * pending (esperan aprobación), approved o rejected.
     * <p>
     * Valores: pending, approved, rejected.
     */
    @JsonProperty("approval")
    private String approval;

    /**
     * Solo las de este proveedor (su RFC).
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * Solo las que llegan a este almacén (whs_…).
     */
    @JsonProperty("warehouse")
    private String warehouse;

    /**
     * Creados desde, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[gte]")
    private String createdGte;

    /**
     * Creados después de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[gt]")
    private String createdGt;

    /**
     * Creados hasta, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[lte]")
    private String createdLte;

    /**
     * Creados antes de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    @JsonProperty("created[lt]")
    private String createdLt;

    /**
     * Solo los que tienen este valor en esta llave de su metadata: metadata[pedido]=A-1042. Hasta 10 llaves, todas deben coincidir.
     */
    @JsonProperty("metadata")
    private Map<String, String> metadata;

    /**
     * Cuántos por página, de 1 a 100. Por omisión 10.
     */
    public Long getLimit() {
        return limit;
    }

    public ListPurchaseOrdersParams setLimit(Long limit) {
        this.limit = limit;
        return this;
    }

    @JsonIgnore
    public ListPurchaseOrdersParams setLimit(long limit) {
        return setLimit(Long.valueOf(limit));
    }

    /**
     * El id del último de la página anterior, para la siguiente.
     */
    public String getStartingAfter() {
        return startingAfter;
    }

    public ListPurchaseOrdersParams setStartingAfter(String startingAfter) {
        this.startingAfter = startingAfter;
        return this;
    }

    /**
     * Solo los de este emisor (iss_…). Sin él, los de todos los emisores que la llave puede usar, emisor por emisor (cada objeto dice el suyo en issuer); con más de 25, mándelo.
     */
    public String getIssuer() {
        return issuer;
    }

    public ListPurchaseOrdersParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * draft, sent, partially_received, received, closed o canceled.
     * <p>
     * Valores: draft, sent, partially_received, received, closed, canceled.
     */
    public String getStatus() {
        return status;
    }

    public ListPurchaseOrdersParams setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * pending (esperan aprobación), approved o rejected.
     * <p>
     * Valores: pending, approved, rejected.
     */
    public String getApproval() {
        return approval;
    }

    public ListPurchaseOrdersParams setApproval(String approval) {
        this.approval = approval;
        return this;
    }

    /**
     * Solo las de este proveedor (su RFC).
     */
    public String getSupplier() {
        return supplier;
    }

    public ListPurchaseOrdersParams setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * Solo las que llegan a este almacén (whs_…).
     */
    public String getWarehouse() {
        return warehouse;
    }

    public ListPurchaseOrdersParams setWarehouse(String warehouse) {
        this.warehouse = warehouse;
        return this;
    }

    /**
     * Creados desde, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedGte() {
        return createdGte;
    }

    public ListPurchaseOrdersParams setCreatedGte(String createdGte) {
        this.createdGte = createdGte;
        return this;
    }

    /**
     * Creados después de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedGt() {
        return createdGt;
    }

    public ListPurchaseOrdersParams setCreatedGt(String createdGt) {
        this.createdGt = createdGt;
        return this;
    }

    /**
     * Creados hasta, incluido. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedLte() {
        return createdLte;
    }

    public ListPurchaseOrdersParams setCreatedLte(String createdLte) {
        this.createdLte = createdLte;
        return this;
    }

    /**
     * Creados antes de, sin incluirlo. Una fecha ISO 8601: un día (2026-10-01) es ese día en hora de la Ciudad de México; con hora (2026-10-01T09:00:00-06:00), ese segundo.
     */
    public String getCreatedLt() {
        return createdLt;
    }

    public ListPurchaseOrdersParams setCreatedLt(String createdLt) {
        this.createdLt = createdLt;
        return this;
    }

    /**
     * Solo los que tienen este valor en esta llave de su metadata: metadata[pedido]=A-1042. Hasta 10 llaves, todas deben coincidir.
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public ListPurchaseOrdersParams setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }
}
