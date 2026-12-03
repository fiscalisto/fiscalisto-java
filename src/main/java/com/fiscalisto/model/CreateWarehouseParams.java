// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CreateWarehouseParams: los campos de «Crear un almacén».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateWarehouseParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Su nombre: «Bodega norte».
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Una clave corta para listas y etiquetas («BN»).
     */
    @JsonProperty("code")
    private String code;

    /**
     * La sucursal (brn_…) a la que pertenece. Por omisión, la Matriz.
     */
    @JsonProperty("branch")
    private String branch;

    /**
     * warehouse (por omisión) o consignment: mercancía en casa de un cliente que sigue siendo suya.
     * <p>
     * Valores: warehouse, consignment.
     */
    @JsonProperty("type")
    private String type;

    /**
     * true para que sea el almacén de su sucursal: de él salen sus ventas y a él llegan sus compras.
     */
    @JsonProperty("default")
    private Boolean default_;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateWarehouseParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Su nombre: «Bodega norte».
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public CreateWarehouseParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Una clave corta para listas y etiquetas («BN»).
     */
    public String getCode() {
        return code;
    }

    public CreateWarehouseParams setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * La sucursal (brn_…) a la que pertenece. Por omisión, la Matriz.
     */
    public String getBranch() {
        return branch;
    }

    public CreateWarehouseParams setBranch(String branch) {
        this.branch = branch;
        return this;
    }

    /**
     * warehouse (por omisión) o consignment: mercancía en casa de un cliente que sigue siendo suya.
     * <p>
     * Valores: warehouse, consignment.
     */
    public String getType() {
        return type;
    }

    public CreateWarehouseParams setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * true para que sea el almacén de su sucursal: de él salen sus ventas y a él llegan sus compras.
     */
    public Boolean getDefault() {
        return default_;
    }

    public CreateWarehouseParams setDefault(Boolean default_) {
        this.default_ = default_;
        return this;
    }
}
