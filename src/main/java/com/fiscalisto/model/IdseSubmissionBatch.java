// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * IdseSubmissionBatch: Los envíos creados al presentar movimientos en el IDSE (uno por tipo de movimiento).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseSubmissionBatch {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * Dirección https de su servidor que recibe los avisos.
     */
    @JsonProperty("url")
    private String url;

    /**
     * true si hay más: pida la siguiente con starting_after igual al id del último.
     */
    @JsonProperty("has_more")
    private Boolean hasMore;

    /**
     * Timbres consumidos por los movimientos efectivamente enviados (0 en pruebas).
     */
    @JsonProperty("timbres_charged")
    private Long timbresCharged;

    /**
     * Los objetos de esta página.
     */
    @JsonProperty("data")
    private List<IdseSubmission> data;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseSubmissionBatch setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Dirección https de su servidor que recibe los avisos.
     */
    public String getUrl() {
        return url;
    }

    public IdseSubmissionBatch setUrl(String url) {
        this.url = url;
        return this;
    }

    /**
     * true si hay más: pida la siguiente con starting_after igual al id del último.
     */
    public Boolean getHasMore() {
        return hasMore;
    }

    public IdseSubmissionBatch setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }

    /**
     * Timbres consumidos por los movimientos efectivamente enviados (0 en pruebas).
     */
    public Long getTimbresCharged() {
        return timbresCharged;
    }

    public IdseSubmissionBatch setTimbresCharged(Long timbresCharged) {
        this.timbresCharged = timbresCharged;
        return this;
    }

    @JsonIgnore
    public IdseSubmissionBatch setTimbresCharged(long timbresCharged) {
        return setTimbresCharged(Long.valueOf(timbresCharged));
    }

    /**
     * Los objetos de esta página.
     */
    public List<IdseSubmission> getData() {
        return data;
    }

    public IdseSubmissionBatch setData(List<IdseSubmission> data) {
        this.data = data;
        return this;
    }
}
