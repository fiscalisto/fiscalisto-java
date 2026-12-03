// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * Contrarecibo: El contrarecibo de una factura de proveedor aprobada: el comprobante de que la empresa la recibió y cuándo la pagará.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Contrarecibo {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * La factura de proveedor (spi_…).
     */
    @JsonProperty("supplier_invoice")
    private StringOr<SupplierInvoice> supplierInvoice;

    /**
     * El folio del contrarecibo.
     */
    @JsonProperty("folio")
    private Long folio;

    /**
     * El día en que se dio (AAAA-MM-DD), al aprobar la factura.
     */
    @JsonProperty("issued_on")
    private String issuedOn;

    /**
     * La empresa que la recibe: su RFC y su razón social.
     */
    @JsonProperty("company")
    private ContrareciboCompany company;

    /**
     * El proveedor: su RFC y su nombre.
     */
    @JsonProperty("supplier")
    private ContrareciboSupplier supplier;

    /**
     * El día en que vence su pago (AAAA-MM-DD), o null.
     */
    @JsonProperty("due_on")
    private String dueOn;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public Contrarecibo setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public Contrarecibo setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * La factura de proveedor (spi_…).
     */
    public StringOr<SupplierInvoice> getSupplierInvoice() {
        return supplierInvoice;
    }

    public Contrarecibo setSupplierInvoice(StringOr<SupplierInvoice> supplierInvoice) {
        this.supplierInvoice = supplierInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public Contrarecibo setSupplierInvoice(String id) {
        return setSupplierInvoice(StringOr.<SupplierInvoice>id(id));
    }

    @JsonIgnore
    public Contrarecibo setSupplierInvoice(SupplierInvoice supplierInvoice) {
        return setSupplierInvoice(StringOr.of(supplierInvoice));
    }

    /**
     * El folio del contrarecibo.
     */
    public Long getFolio() {
        return folio;
    }

    public Contrarecibo setFolio(Long folio) {
        this.folio = folio;
        return this;
    }

    @JsonIgnore
    public Contrarecibo setFolio(long folio) {
        return setFolio(Long.valueOf(folio));
    }

    /**
     * El día en que se dio (AAAA-MM-DD), al aprobar la factura.
     */
    public String getIssuedOn() {
        return issuedOn;
    }

    public Contrarecibo setIssuedOn(String issuedOn) {
        this.issuedOn = issuedOn;
        return this;
    }

    /**
     * La empresa que la recibe: su RFC y su razón social.
     */
    public ContrareciboCompany getCompany() {
        return company;
    }

    public Contrarecibo setCompany(ContrareciboCompany company) {
        this.company = company;
        return this;
    }

    /**
     * El proveedor: su RFC y su nombre.
     */
    public ContrareciboSupplier getSupplier() {
        return supplier;
    }

    public Contrarecibo setSupplier(ContrareciboSupplier supplier) {
        this.supplier = supplier;
        return this;
    }

    /**
     * El día en que vence su pago (AAAA-MM-DD), o null.
     */
    public String getDueOn() {
        return dueOn;
    }

    public Contrarecibo setDueOn(String dueOn) {
        this.dueOn = dueOn;
        return this;
    }
}
