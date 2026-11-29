// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateInvoiceParamsPagoEnEspecie: Complemento Pago en Especie 1.0 (donación de obras de artistas plásticos).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateInvoiceParamsPagoEnEspecie {
    /**
     * Clave de inscripción al Padrón de Artistas Plásticos (CvePIC).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("cve_pic")
    private String cvePic;

    /**
     * Folio de solicitud de donación (FolioSolDon), formato PE-00-00000.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("folio_sol_don")
    private String folioSolDon;

    /**
     * Nombre de la pieza de arte (PzaArtNombre).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("art_piece_name")
    private String artPieceName;

    /**
     * Técnica de producción de la pieza (PzaArtTecn).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("art_piece_technique")
    private String artPieceTechnique;

    /**
     * Año de producción de la pieza (PzaArtAProd), 4 dígitos.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("art_piece_year")
    private String artPieceYear;

    /**
     * Dimensiones de la pieza (PzaArtDim).
     * <p>
     * Obligatorio.
     */
    @JsonProperty("art_piece_dimensions")
    private String artPieceDimensions;

    /**
     * Clave de inscripción al Padrón de Artistas Plásticos (CvePIC).
     * <p>
     * Obligatorio.
     */
    public String getCvePic() {
        return cvePic;
    }

    public UpdateInvoiceParamsPagoEnEspecie setCvePic(String cvePic) {
        this.cvePic = cvePic;
        return this;
    }

    /**
     * Folio de solicitud de donación (FolioSolDon), formato PE-00-00000.
     * <p>
     * Obligatorio.
     */
    public String getFolioSolDon() {
        return folioSolDon;
    }

    public UpdateInvoiceParamsPagoEnEspecie setFolioSolDon(String folioSolDon) {
        this.folioSolDon = folioSolDon;
        return this;
    }

    /**
     * Nombre de la pieza de arte (PzaArtNombre).
     * <p>
     * Obligatorio.
     */
    public String getArtPieceName() {
        return artPieceName;
    }

    public UpdateInvoiceParamsPagoEnEspecie setArtPieceName(String artPieceName) {
        this.artPieceName = artPieceName;
        return this;
    }

    /**
     * Técnica de producción de la pieza (PzaArtTecn).
     * <p>
     * Obligatorio.
     */
    public String getArtPieceTechnique() {
        return artPieceTechnique;
    }

    public UpdateInvoiceParamsPagoEnEspecie setArtPieceTechnique(String artPieceTechnique) {
        this.artPieceTechnique = artPieceTechnique;
        return this;
    }

    /**
     * Año de producción de la pieza (PzaArtAProd), 4 dígitos.
     * <p>
     * Obligatorio.
     */
    public String getArtPieceYear() {
        return artPieceYear;
    }

    public UpdateInvoiceParamsPagoEnEspecie setArtPieceYear(String artPieceYear) {
        this.artPieceYear = artPieceYear;
        return this;
    }

    /**
     * Dimensiones de la pieza (PzaArtDim).
     * <p>
     * Obligatorio.
     */
    public String getArtPieceDimensions() {
        return artPieceDimensions;
    }

    public UpdateInvoiceParamsPagoEnEspecie setArtPieceDimensions(String artPieceDimensions) {
        this.artPieceDimensions = artPieceDimensions;
        return this;
    }
}
