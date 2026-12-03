// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * QueuedInvoice: Una factura «En cola»: se mandó a timbrar cuando el PAC no respondía y Fiscalisto la reintenta sola. Su id es el de la factura (GET /v1/invoices/{id}, status processing).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class QueuedInvoice {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Qué comprobante es: invoice, payment, credit_note, payroll… como lo guarda la app.
     */
    @JsonProperty("type")
    private String type;

    /**
     * Su serie, o null.
     */
    @JsonProperty("series")
    private String series;

    /**
     * Su folio, o null.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * El cliente: su RFC y su nombre.
     */
    @JsonProperty("customer")
    private QueuedInvoiceCustomer customer;

    /**
     * El total que se mandó a timbrar.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * waiting: espera al PAC y se reintenta sola; discarding: se pidió descartarla y falta que el PAC confirme que no la timbró.
     * <p>
     * Valores: waiting, discarding.
     */
    @JsonProperty("state")
    private String state;

    /**
     * Desde cuándo está en cola.
     */
    @JsonProperty("queued_at")
    private String queuedAt;

    /**
     * Cuándo se vuelve a intentar sola.
     */
    @JsonProperty("next_attempt_at")
    private String nextAttemptAt;

    /**
     * Cuántas veces se ha intentado.
     */
    @JsonProperty("attempts")
    private Long attempts;

    /**
     * Desde cuándo el PAC no responde a esta empresa, o null si ya responde.
     */
    @JsonProperty("pac_failing_since")
    private String pacFailingSince;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public QueuedInvoice setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public QueuedInvoice setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public QueuedInvoice setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public QueuedInvoice setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public QueuedInvoice setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public QueuedInvoice setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Qué comprobante es: invoice, payment, credit_note, payroll… como lo guarda la app.
     */
    public String getType() {
        return type;
    }

    public QueuedInvoice setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * Su serie, o null.
     */
    public String getSeries() {
        return series;
    }

    public QueuedInvoice setSeries(String series) {
        this.series = series;
        return this;
    }

    /**
     * Su folio, o null.
     */
    public String getFolio() {
        return folio;
    }

    public QueuedInvoice setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * El cliente: su RFC y su nombre.
     */
    public QueuedInvoiceCustomer getCustomer() {
        return customer;
    }

    public QueuedInvoice setCustomer(QueuedInvoiceCustomer customer) {
        this.customer = customer;
        return this;
    }

    /**
     * El total que se mandó a timbrar.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public QueuedInvoice setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public QueuedInvoice setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * waiting: espera al PAC y se reintenta sola; discarding: se pidió descartarla y falta que el PAC confirme que no la timbró.
     * <p>
     * Valores: waiting, discarding.
     */
    public String getState() {
        return state;
    }

    public QueuedInvoice setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * Desde cuándo está en cola.
     */
    public String getQueuedAt() {
        return queuedAt;
    }

    public QueuedInvoice setQueuedAt(String queuedAt) {
        this.queuedAt = queuedAt;
        return this;
    }

    /**
     * Cuándo se vuelve a intentar sola.
     */
    public String getNextAttemptAt() {
        return nextAttemptAt;
    }

    public QueuedInvoice setNextAttemptAt(String nextAttemptAt) {
        this.nextAttemptAt = nextAttemptAt;
        return this;
    }

    /**
     * Cuántas veces se ha intentado.
     */
    public Long getAttempts() {
        return attempts;
    }

    public QueuedInvoice setAttempts(Long attempts) {
        this.attempts = attempts;
        return this;
    }

    @JsonIgnore
    public QueuedInvoice setAttempts(long attempts) {
        return setAttempts(Long.valueOf(attempts));
    }

    /**
     * Desde cuándo el PAC no responde a esta empresa, o null si ya responde.
     */
    public String getPacFailingSince() {
        return pacFailingSince;
    }

    public QueuedInvoice setPacFailingSince(String pacFailingSince) {
        this.pacFailingSince = pacFailingSince;
        return this;
    }
}
