// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UploadManualEntryFileParams: los campos de «Guardar un archivo con una póliza a mano».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UploadManualEntryFileParams {
    /**
     * Su nombre con extensión (estado-de-cuenta.pdf): PDF, imagen, Word, Excel, CSV, XML o ZIP.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("file_name")
    private String fileName;

    /**
     * El archivo en base64. El cuerpo de la solicitud llega a 10 MB: hasta unos 7 MB de archivo.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("file")
    private String file;

    /**
     * Su nombre con extensión (estado-de-cuenta.pdf): PDF, imagen, Word, Excel, CSV, XML o ZIP.
     * <p>
     * Obligatorio.
     */
    public String getFileName() {
        return fileName;
    }

    public UploadManualEntryFileParams setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * El archivo en base64. El cuerpo de la solicitud llega a 10 MB: hasta unos 7 MB de archivo.
     * <p>
     * Obligatorio.
     */
    public String getFile() {
        return file;
    }

    public UploadManualEntryFileParams setFile(String file) {
        this.file = file;
        return this;
    }
}
