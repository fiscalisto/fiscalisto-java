// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SupplierPriceImport: Lo que hizo una lista de precios importada.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierPriceImport {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El proveedor (su RFC).
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * Cuántos precios cambiaron o se agregaron.
     */
    @JsonProperty("saved")
    private Long saved;

    /**
     * Cuántos productos nuevos se crearon (create_products).
     */
    @JsonProperty("created")
    private Long created;

    /**
     * Cuántos ya tenían ese precio.
     */
    @JsonProperty("unchanged")
    private Long unchanged;

    /**
     * Los renglones que se quedaron fuera.
     */
    @JsonProperty("unmatched")
    private List<SupplierPriceImportUnmatchedItem> unmatched;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public SupplierPriceImport setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El proveedor (su RFC).
     */
    public String getSupplier() {
        return supplier;
    }

    public SupplierPriceImport setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * Cuántos precios cambiaron o se agregaron.
     */
    public Long getSaved() {
        return saved;
    }

    public SupplierPriceImport setSaved(Long saved) {
        this.saved = saved;
        return this;
    }

    @JsonIgnore
    public SupplierPriceImport setSaved(long saved) {
        return setSaved(Long.valueOf(saved));
    }

    /**
     * Cuántos productos nuevos se crearon (create_products).
     */
    public Long getCreated() {
        return created;
    }

    public SupplierPriceImport setCreated(Long created) {
        this.created = created;
        return this;
    }

    @JsonIgnore
    public SupplierPriceImport setCreated(long created) {
        return setCreated(Long.valueOf(created));
    }

    /**
     * Cuántos ya tenían ese precio.
     */
    public Long getUnchanged() {
        return unchanged;
    }

    public SupplierPriceImport setUnchanged(Long unchanged) {
        this.unchanged = unchanged;
        return this;
    }

    @JsonIgnore
    public SupplierPriceImport setUnchanged(long unchanged) {
        return setUnchanged(Long.valueOf(unchanged));
    }

    /**
     * Los renglones que se quedaron fuera.
     */
    public List<SupplierPriceImportUnmatchedItem> getUnmatched() {
        return unmatched;
    }

    public SupplierPriceImport setUnmatched(List<SupplierPriceImportUnmatchedItem> unmatched) {
        this.unmatched = unmatched;
        return this;
    }
}
