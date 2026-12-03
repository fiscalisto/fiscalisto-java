// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * CreateOrdersFromRequisitionsParams: los campos de «Hacer órdenes de compra de requisiciones».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateOrdersFromRequisitionsParams {
    /**
     * Las requisiciones (prq_…) por atender, de un mismo emisor.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("requisitions")
    private List<String> requisitions;

    /**
     * Solo estas líneas, con lo que Compras cambie. Sin mandarlas, todas las que esperan.
     */
    @JsonProperty("lines")
    private List<CreateOrdersFromRequisitionsParamsLine> lines;

    /**
     * Las requisiciones (prq_…) por atender, de un mismo emisor.
     * <p>
     * Obligatorio.
     */
    public List<String> getRequisitions() {
        return requisitions;
    }

    public CreateOrdersFromRequisitionsParams setRequisitions(List<String> requisitions) {
        this.requisitions = requisitions;
        return this;
    }

    /**
     * Solo estas líneas, con lo que Compras cambie. Sin mandarlas, todas las que esperan.
     */
    public List<CreateOrdersFromRequisitionsParamsLine> getLines() {
        return lines;
    }

    public CreateOrdersFromRequisitionsParams setLines(List<CreateOrdersFromRequisitionsParamsLine> lines) {
        this.lines = lines;
        return this;
    }
}
