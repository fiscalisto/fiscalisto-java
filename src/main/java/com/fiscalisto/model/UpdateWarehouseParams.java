// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateWarehouseParams: los campos de «Actualizar un almacén».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateWarehouseParams {
    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Su clave corta; null para quitarla.
     */
    @JsonProperty("code")
    private String code;

    /**
     * warehouse o consignment.
     * <p>
     * Valores: warehouse, consignment.
     */
    @JsonProperty("type")
    private String type;

    /**
     * true para que sea el almacén de su sucursal.
     */
    @JsonProperty("default")
    private Boolean default_;

    /**
     * true para archivarlo (debe estar vacío; su historial queda), false para regresarlo.
     */
    @JsonProperty("archived")
    private Boolean archived;

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public UpdateWarehouseParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Su clave corta; null para quitarla.
     */
    public String getCode() {
        return code;
    }

    public UpdateWarehouseParams setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * warehouse o consignment.
     * <p>
     * Valores: warehouse, consignment.
     */
    public String getType() {
        return type;
    }

    public UpdateWarehouseParams setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * true para que sea el almacén de su sucursal.
     */
    public Boolean getDefault() {
        return default_;
    }

    public UpdateWarehouseParams setDefault(Boolean default_) {
        this.default_ = default_;
        return this;
    }

    /**
     * true para archivarlo (debe estar vacío; su historial queda), false para regresarlo.
     */
    public Boolean getArchived() {
        return archived;
    }

    public UpdateWarehouseParams setArchived(Boolean archived) {
        this.archived = archived;
        return this;
    }
}
