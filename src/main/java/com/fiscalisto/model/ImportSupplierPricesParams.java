// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * ImportSupplierPricesParams: los campos de «Importar la lista de precios de un proveedor».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImportSupplierPricesParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * El proveedor (su RFC).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * true: lo que no se encuentre en su catálogo se crea como producto nuevo. Por omisión, se queda fuera (unmatched).
     */
    @JsonProperty("create_products")
    private Boolean createProducts;

    /**
     * Los renglones de su lista de precios.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("rows")
    private List<ImportSupplierPricesParamsRow> rows;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public ImportSupplierPricesParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * El proveedor (su RFC).
     * <p>
     * Obligatorio.
     */
    public String getSupplier() {
        return supplier;
    }

    public ImportSupplierPricesParams setSupplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * true: lo que no se encuentre en su catálogo se crea como producto nuevo. Por omisión, se queda fuera (unmatched).
     */
    public Boolean getCreateProducts() {
        return createProducts;
    }

    public ImportSupplierPricesParams setCreateProducts(Boolean createProducts) {
        this.createProducts = createProducts;
        return this;
    }

    /**
     * Los renglones de su lista de precios.
     * <p>
     * Obligatorio.
     */
    public List<ImportSupplierPricesParamsRow> getRows() {
        return rows;
    }

    public ImportSupplierPricesParams setRows(List<ImportSupplierPricesParamsRow> rows) {
        this.rows = rows;
        return this;
    }
}
