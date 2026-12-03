// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * IdseLote: Un lote registrado en el IDSE del IMSS con su resultado y constancias.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseLote {
    /**
     * Identificador del lote (idl_…).
     */
    @JsonProperty("id")
    private String id;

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
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Registro patronal del lote.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Número de lote asignado por el IMSS.
     */
    @JsonProperty("lote")
    private String lote;

    /**
     * fiscalisto si se envió desde Fiscalisto; portal si se subió directo en el IDSE.
     * <p>
     * Valores: fiscalisto, portal.
     */
    @JsonProperty("source")
    private String source;

    /**
     * El envío (ids_…) que originó este lote, o null si vino del portal.
     */
    @JsonProperty("submission")
    private String submission;

    /**
     * sent mientras el IMSS lo procesa; processed cuando ya tiene resultado.
     * <p>
     * Valores: sent, processed.
     */
    @JsonProperty("state")
    private String state;

    /**
     * Fecha y hora en que el IMSS recibió el lote (hora Ciudad de México).
     */
    @JsonProperty("received_at")
    private String receivedAt;

    /**
     * Cuándo aplicó Fiscalisto el resultado a los movimientos.
     */
    @JsonProperty("applied_at")
    private String appliedAt;

    /**
     * Total de movimientos en el lote.
     */
    @JsonProperty("total")
    private Long total;

    /**
     * Movimientos aceptados por el IMSS.
     */
    @JsonProperty("accepted")
    private Long accepted;

    /**
     * Movimientos rechazados por el IMSS.
     */
    @JsonProperty("rejected")
    private Long rejected;

    /**
     * true si la constancia PDF está lista en GET /v1/idse_lotes/{id}/pdf.
     */
    @JsonProperty("constancia_pdf")
    private Boolean constanciaPdf;

    /**
     * true si la constancia CSV está lista en GET /v1/idse_lotes/{id}/csv.
     */
    @JsonProperty("constancia_csv")
    private Boolean constanciaCsv;

    /**
     * Resultado renglón por renglón cuando state es processed.
     */
    @JsonProperty("rows")
    private List<IdseLoteRow> rows;

    /**
     * Identificador del lote (idl_…).
     */
    public String getId() {
        return id;
    }

    public IdseLote setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IdseLote setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public IdseLote setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IdseLote setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseLote setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IdseLote setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Registro patronal del lote.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public IdseLote setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Número de lote asignado por el IMSS.
     */
    public String getLote() {
        return lote;
    }

    public IdseLote setLote(String lote) {
        this.lote = lote;
        return this;
    }

    /**
     * fiscalisto si se envió desde Fiscalisto; portal si se subió directo en el IDSE.
     * <p>
     * Valores: fiscalisto, portal.
     */
    public String getSource() {
        return source;
    }

    public IdseLote setSource(String source) {
        this.source = source;
        return this;
    }

    /**
     * El envío (ids_…) que originó este lote, o null si vino del portal.
     */
    public String getSubmission() {
        return submission;
    }

    public IdseLote setSubmission(String submission) {
        this.submission = submission;
        return this;
    }

    /**
     * sent mientras el IMSS lo procesa; processed cuando ya tiene resultado.
     * <p>
     * Valores: sent, processed.
     */
    public String getState() {
        return state;
    }

    public IdseLote setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * Fecha y hora en que el IMSS recibió el lote (hora Ciudad de México).
     */
    public String getReceivedAt() {
        return receivedAt;
    }

    public IdseLote setReceivedAt(String receivedAt) {
        this.receivedAt = receivedAt;
        return this;
    }

    /**
     * Cuándo aplicó Fiscalisto el resultado a los movimientos.
     */
    public String getAppliedAt() {
        return appliedAt;
    }

    public IdseLote setAppliedAt(String appliedAt) {
        this.appliedAt = appliedAt;
        return this;
    }

    /**
     * Total de movimientos en el lote.
     */
    public Long getTotal() {
        return total;
    }

    public IdseLote setTotal(Long total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public IdseLote setTotal(long total) {
        return setTotal(Long.valueOf(total));
    }

    /**
     * Movimientos aceptados por el IMSS.
     */
    public Long getAccepted() {
        return accepted;
    }

    public IdseLote setAccepted(Long accepted) {
        this.accepted = accepted;
        return this;
    }

    @JsonIgnore
    public IdseLote setAccepted(long accepted) {
        return setAccepted(Long.valueOf(accepted));
    }

    /**
     * Movimientos rechazados por el IMSS.
     */
    public Long getRejected() {
        return rejected;
    }

    public IdseLote setRejected(Long rejected) {
        this.rejected = rejected;
        return this;
    }

    @JsonIgnore
    public IdseLote setRejected(long rejected) {
        return setRejected(Long.valueOf(rejected));
    }

    /**
     * true si la constancia PDF está lista en GET /v1/idse_lotes/{id}/pdf.
     */
    public Boolean getConstanciaPdf() {
        return constanciaPdf;
    }

    public IdseLote setConstanciaPdf(Boolean constanciaPdf) {
        this.constanciaPdf = constanciaPdf;
        return this;
    }

    /**
     * true si la constancia CSV está lista en GET /v1/idse_lotes/{id}/csv.
     */
    public Boolean getConstanciaCsv() {
        return constanciaCsv;
    }

    public IdseLote setConstanciaCsv(Boolean constanciaCsv) {
        this.constanciaCsv = constanciaCsv;
        return this;
    }

    /**
     * Resultado renglón por renglón cuando state es processed.
     */
    public List<IdseLoteRow> getRows() {
        return rows;
    }

    public IdseLote setRows(List<IdseLoteRow> rows) {
        this.rows = rows;
        return this;
    }
}
