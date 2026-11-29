// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * UpdateInvoiceParamsObrasArte: Complemento Obras de Arte y Antigüedades 1.0.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsObrasArte {
    /**
     * Tipo de bien (TipoBien): 01 pintura, 02 grabado, 03 escultura, 04 otros.
     * <p>
     * Valores: 01, 02, 03, 04.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("asset_type")
    private String assetType;

    /**
     * Descripción cuando TipoBien es 04 otros (OtrosTipoBien).
     */
    @JsonProperty("other_asset_type")
    private String otherAssetType;

    /**
     * Título adquirido (TituloAdquirido): 01 compra, 02 herencia, 03 legado, 04 donación, 05 otros.
     * <p>
     * Valores: 01, 02, 03, 04, 05.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("title_acquired")
    private String titleAcquired;

    /**
     * Descripción cuando TituloAdquirido es 05 otros (OtrosTituloAdquirido).
     */
    @JsonProperty("other_title_acquired")
    private String otherTitleAcquired;

    /**
     * Suma de los importes antes de impuestos y descuentos (SubTotal).
     */
    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    /**
     * IVA trasladado en la enajenación de la obra de arte (IVA), importe en pesos.
     */
    @JsonProperty("iva")
    private BigDecimal iva;

    /**
     * Fecha de adquisición de la obra (FechaAdquisicion), AAAA-MM-DD.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("acquisition_date")
    private String acquisitionDate;

    /**
     * Características de la obra o pieza (CaracterísticasDeObraoPieza): 01 original a 07 sin fecha.
     * <p>
     * Valores: 01, 02, 03, 04, 05, 06, 07.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("characteristics")
    private String characteristics;

    /**
     * Tipo de bien (TipoBien): 01 pintura, 02 grabado, 03 escultura, 04 otros.
     * <p>
     * Valores: 01, 02, 03, 04.
     * <p>
     * Obligatorio.
     */
    public String getAssetType() {
        return assetType;
    }

    public UpdateInvoiceParamsObrasArte setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }

    /**
     * Descripción cuando TipoBien es 04 otros (OtrosTipoBien).
     */
    public String getOtherAssetType() {
        return otherAssetType;
    }

    public UpdateInvoiceParamsObrasArte setOtherAssetType(String otherAssetType) {
        this.otherAssetType = otherAssetType;
        return this;
    }

    /**
     * Título adquirido (TituloAdquirido): 01 compra, 02 herencia, 03 legado, 04 donación, 05 otros.
     * <p>
     * Valores: 01, 02, 03, 04, 05.
     * <p>
     * Obligatorio.
     */
    public String getTitleAcquired() {
        return titleAcquired;
    }

    public UpdateInvoiceParamsObrasArte setTitleAcquired(String titleAcquired) {
        this.titleAcquired = titleAcquired;
        return this;
    }

    /**
     * Descripción cuando TituloAdquirido es 05 otros (OtrosTituloAdquirido).
     */
    public String getOtherTitleAcquired() {
        return otherTitleAcquired;
    }

    public UpdateInvoiceParamsObrasArte setOtherTitleAcquired(String otherTitleAcquired) {
        this.otherTitleAcquired = otherTitleAcquired;
        return this;
    }

    /**
     * Suma de los importes antes de impuestos y descuentos (SubTotal).
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public UpdateInvoiceParamsObrasArte setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsObrasArte setSubtotal(double subtotal) {
        return setSubtotal(BigDecimal.valueOf(subtotal));
    }

    /**
     * IVA trasladado en la enajenación de la obra de arte (IVA), importe en pesos.
     */
    public BigDecimal getIva() {
        return iva;
    }

    public UpdateInvoiceParamsObrasArte setIva(BigDecimal iva) {
        this.iva = iva;
        return this;
    }

    @JsonIgnore
    public UpdateInvoiceParamsObrasArte setIva(double iva) {
        return setIva(BigDecimal.valueOf(iva));
    }

    /**
     * Fecha de adquisición de la obra (FechaAdquisicion), AAAA-MM-DD.
     * <p>
     * Obligatorio.
     */
    public String getAcquisitionDate() {
        return acquisitionDate;
    }

    public UpdateInvoiceParamsObrasArte setAcquisitionDate(String acquisitionDate) {
        this.acquisitionDate = acquisitionDate;
        return this;
    }

    /**
     * Características de la obra o pieza (CaracterísticasDeObraoPieza): 01 original a 07 sin fecha.
     * <p>
     * Valores: 01, 02, 03, 04, 05, 06, 07.
     * <p>
     * Obligatorio.
     */
    public String getCharacteristics() {
        return characteristics;
    }

    public UpdateInvoiceParamsObrasArte setCharacteristics(String characteristics) {
        this.characteristics = characteristics;
        return this;
    }
}
