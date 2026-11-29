// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateInvoiceParamsNotariosSellerParty: UpdateInvoiceParamsNotariosSellerParty.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsNotariosSellerParty {
    /**
     * Nombre.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Apellido paterno (ApellidoPaterno).
     */
    @JsonProperty("paternal_surname")
    private String paternalSurname;

    /**
     * Apellido materno (ApellidoMaterno).
     */
    @JsonProperty("maternal_surname")
    private String maternalSurname;

    /**
     * RFC (Rfc), 12 caracteres una persona moral y 13 una física.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * CURP, 18 caracteres.
     */
    @JsonProperty("curp")
    private String curp;

    /**
     * Porcentaje de participación en copropiedad o sociedad conyugal (Porcentaje).
     */
    @JsonProperty("percentage")
    private BigDecimal percentage;

    /**
     * Nombre.
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public UpdateInvoiceParamsNotariosSellerParty setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Apellido paterno (ApellidoPaterno).
     */
    public String getPaternalSurname() {
        return paternalSurname;
    }

    public UpdateInvoiceParamsNotariosSellerParty setPaternalSurname(String paternalSurname) {
        this.paternalSurname = paternalSurname;
        return this;
    }

    /**
     * Apellido materno (ApellidoMaterno).
     */
    public String getMaternalSurname() {
        return maternalSurname;
    }

    public UpdateInvoiceParamsNotariosSellerParty setMaternalSurname(String maternalSurname) {
        this.maternalSurname = maternalSurname;
        return this;
    }

    /**
     * RFC (Rfc), 12 caracteres una persona moral y 13 una física.
     * <p>
     * Obligatorio.
     */
    public String getTaxId() {
        return taxId;
    }

    public UpdateInvoiceParamsNotariosSellerParty setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * CURP, 18 caracteres.
     */
    public String getCurp() {
        return curp;
    }

    public UpdateInvoiceParamsNotariosSellerParty setCurp(String curp) {
        this.curp = curp;
        return this;
    }

    /**
     * Porcentaje de participación en copropiedad o sociedad conyugal (Porcentaje).
     */
    public BigDecimal getPercentage() {
        return percentage;
    }

    public UpdateInvoiceParamsNotariosSellerParty setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsNotariosSellerParty setPercentage(double percentage) {
        return setPercentage(BigDecimal.valueOf(percentage));
    }
}
