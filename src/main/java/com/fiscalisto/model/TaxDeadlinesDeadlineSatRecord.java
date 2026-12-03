// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * TaxDeadlinesDeadlineSatRecord: Lo que muestra el SAT de esa obligación, o null.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TaxDeadlinesDeadlineSatRecord {
    /**
     * declaration (una declaración) o electronic_accounting (un envío de balanza).
     * <p>
     * Valores: declaration, electronic_accounting.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * filed (la declaración aparece presentada), accepted, received o rejected (el estado del envío).
     * <p>
     * Valores: filed, accepted, received, rejected.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Su fecha (AAAA-MM-DD), o null.
     */
    @JsonProperty("date")
    private String date;

    /**
     * Número de operación o folio.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * Lo que dejó por pagar según su acuse, o null.
     */
    @JsonProperty("amount_due")
    private BigDecimal amountDue;

    /**
     * Los motivos de un rechazo, o null.
     */
    @JsonProperty("messages")
    private String messages;

    /**
     * declaration (una declaración) o electronic_accounting (un envío de balanza).
     * <p>
     * Valores: declaration, electronic_accounting.
     */
    public String getKind() {
        return kind;
    }

    public TaxDeadlinesDeadlineSatRecord setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * filed (la declaración aparece presentada), accepted, received o rejected (el estado del envío).
     * <p>
     * Valores: filed, accepted, received, rejected.
     */
    public String getStatus() {
        return status;
    }

    public TaxDeadlinesDeadlineSatRecord setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Su fecha (AAAA-MM-DD), o null.
     */
    public String getDate() {
        return date;
    }

    public TaxDeadlinesDeadlineSatRecord setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Número de operación o folio.
     */
    public String getFolio() {
        return folio;
    }

    public TaxDeadlinesDeadlineSatRecord setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * Lo que dejó por pagar según su acuse, o null.
     */
    public BigDecimal getAmountDue() {
        return amountDue;
    }

    public TaxDeadlinesDeadlineSatRecord setAmountDue(BigDecimal amountDue) {
        this.amountDue = amountDue;
        return this;
    }

    @JsonIgnore
    public TaxDeadlinesDeadlineSatRecord setAmountDue(double amountDue) {
        return setAmountDue(BigDecimal.valueOf(amountDue));
    }

    /**
     * Los motivos de un rechazo, o null.
     */
    public String getMessages() {
        return messages;
    }

    public TaxDeadlinesDeadlineSatRecord setMessages(String messages) {
        this.messages = messages;
        return this;
    }
}
