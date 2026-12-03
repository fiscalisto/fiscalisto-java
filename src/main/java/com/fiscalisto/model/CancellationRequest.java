// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * CancellationRequest: La solicitud de un proveedor para cancelar un CFDI que el emisor recibió, como sale en la app para «Responder». Aceptarla cancela el CFDI ante el SAT; rechazarla lo deja vigente.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CancellationRequest {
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
     * El emisor (iss_…), el receptor del CFDI.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * La factura recibida (sat_…), la misma que id: GET /v1/sat_invoices/{id}.
     */
    @JsonProperty("sat_invoice")
    private StringOr<SatInvoice> satInvoice;

    /**
     * El folio fiscal del CFDI.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * El proveedor que pidió cancelarla.
     */
    @JsonProperty("issued_by")
    private CancellationRequestIssuedBy issuedBy;

    /**
     * La serie del CFDI, o null.
     */
    @JsonProperty("series")
    private String series;

    /**
     * El folio del CFDI, o null.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * La fecha del CFDI.
     */
    @JsonProperty("date")
    private String date;

    /**
     * El total del CFDI.
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * La moneda del CFDI.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * pending: espera su respuesta; accepted: se canceló (la aceptó usted o el SAT); rejected: la rechazó y el CFDI sigue vigente; expired: venció el plazo.
     * <p>
     * Valores: pending, accepted, rejected, expired.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Cuándo vio Fiscalisto la solicitud por primera vez (el SAT no dice cuándo se hizo), o null.
     */
    @JsonProperty("requested_at")
    private String requestedAt;

    /**
     * El último día para responder (AAAA-MM-DD), 3 días hábiles después de requested_at: sin respuesta, el SAT la da por aceptada. null si ya no está pendiente.
     */
    @JsonProperty("answer_by")
    private String answerBy;

    /**
     * La respuesta que se está mandando en el portal del SAT en este momento (un CFDI que timbró otro PAC tarda uno o dos minutos), o null.
     * <p>
     * Valores: accept, reject.
     */
    @JsonProperty("answering")
    private String answering;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public CancellationRequest setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public CancellationRequest setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public CancellationRequest setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…), el receptor del CFDI.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public CancellationRequest setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CancellationRequest setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public CancellationRequest setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * La factura recibida (sat_…), la misma que id: GET /v1/sat_invoices/{id}.
     */
    public StringOr<SatInvoice> getSatInvoice() {
        return satInvoice;
    }

    public CancellationRequest setSatInvoice(StringOr<SatInvoice> satInvoice) {
        this.satInvoice = satInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CancellationRequest setSatInvoice(String id) {
        return setSatInvoice(StringOr.<SatInvoice>id(id));
    }

    @JsonIgnore
    public CancellationRequest setSatInvoice(SatInvoice satInvoice) {
        return setSatInvoice(StringOr.of(satInvoice));
    }

    /**
     * El folio fiscal del CFDI.
     */
    public String getUuid() {
        return uuid;
    }

    public CancellationRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * El proveedor que pidió cancelarla.
     */
    public CancellationRequestIssuedBy getIssuedBy() {
        return issuedBy;
    }

    public CancellationRequest setIssuedBy(CancellationRequestIssuedBy issuedBy) {
        this.issuedBy = issuedBy;
        return this;
    }

    /**
     * La serie del CFDI, o null.
     */
    public String getSeries() {
        return series;
    }

    public CancellationRequest setSeries(String series) {
        this.series = series;
        return this;
    }

    /**
     * El folio del CFDI, o null.
     */
    public String getFolio() {
        return folio;
    }

    public CancellationRequest setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * La fecha del CFDI.
     */
    public String getDate() {
        return date;
    }

    public CancellationRequest setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * El total del CFDI.
     */
    public BigDecimal getTotal() {
        return total;
    }

    public CancellationRequest setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public CancellationRequest setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * La moneda del CFDI.
     */
    public String getCurrency() {
        return currency;
    }

    public CancellationRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * pending: espera su respuesta; accepted: se canceló (la aceptó usted o el SAT); rejected: la rechazó y el CFDI sigue vigente; expired: venció el plazo.
     * <p>
     * Valores: pending, accepted, rejected, expired.
     */
    public String getStatus() {
        return status;
    }

    public CancellationRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Cuándo vio Fiscalisto la solicitud por primera vez (el SAT no dice cuándo se hizo), o null.
     */
    public String getRequestedAt() {
        return requestedAt;
    }

    public CancellationRequest setRequestedAt(String requestedAt) {
        this.requestedAt = requestedAt;
        return this;
    }

    /**
     * El último día para responder (AAAA-MM-DD), 3 días hábiles después de requested_at: sin respuesta, el SAT la da por aceptada. null si ya no está pendiente.
     */
    public String getAnswerBy() {
        return answerBy;
    }

    public CancellationRequest setAnswerBy(String answerBy) {
        this.answerBy = answerBy;
        return this;
    }

    /**
     * La respuesta que se está mandando en el portal del SAT en este momento (un CFDI que timbró otro PAC tarda uno o dos minutos), o null.
     * <p>
     * Valores: accept, reject.
     */
    public String getAnswering() {
        return answering;
    }

    public CancellationRequest setAnswering(String answering) {
        this.answering = answering;
        return this;
    }
}
