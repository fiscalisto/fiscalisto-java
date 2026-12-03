// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CollectionReminderInvoice: CollectionReminderInvoice.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionReminderInvoice {
    /**
     * Folio fiscal que asigna el SAT (UUID del Timbre Fiscal Digital), en mayúsculas.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * La serie de la factura, si tiene.
     */
    @JsonProperty("series")
    private String series;

    /**
     * El folio de la factura, si tiene.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * Fecha de emisión (Fecha), hora de la Ciudad de México.
     */
    @JsonProperty("date")
    private String date;

    /**
     * Total en la moneda del comprobante (Total).
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Lo que falta por cobrar de esta factura.
     */
    @JsonProperty("amount_due")
    private BigDecimal amountDue;

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Cuándo vence, AAAA-MM-DD.
     */
    @JsonProperty("due_date")
    private String dueDate;

    /**
     * Folio fiscal que asigna el SAT (UUID del Timbre Fiscal Digital), en mayúsculas.
     */
    public String getUuid() {
        return uuid;
    }

    public CollectionReminderInvoice setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * La serie de la factura, si tiene.
     */
    public String getSeries() {
        return series;
    }

    public CollectionReminderInvoice setSeries(String series) {
        this.series = series;
        return this;
    }

    /**
     * El folio de la factura, si tiene.
     */
    public String getFolio() {
        return folio;
    }

    public CollectionReminderInvoice setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * Fecha de emisión (Fecha), hora de la Ciudad de México.
     */
    public String getDate() {
        return date;
    }

    public CollectionReminderInvoice setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Total en la moneda del comprobante (Total).
     */
    public BigDecimal getTotal() {
        return total;
    }

    public CollectionReminderInvoice setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public CollectionReminderInvoice setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Lo que falta por cobrar de esta factura.
     */
    public BigDecimal getAmountDue() {
        return amountDue;
    }

    public CollectionReminderInvoice setAmountDue(BigDecimal amountDue) {
        this.amountDue = amountDue;
        return this;
    }

    @JsonIgnore
    public CollectionReminderInvoice setAmountDue(double amountDue) {
        return setAmountDue(BigDecimal.valueOf(amountDue));
    }

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    public String getCurrency() {
        return currency;
    }

    public CollectionReminderInvoice setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Cuándo vence, AAAA-MM-DD.
     */
    public String getDueDate() {
        return dueDate;
    }

    public CollectionReminderInvoice setDueDate(String dueDate) {
        this.dueDate = dueDate;
        return this;
    }
}
