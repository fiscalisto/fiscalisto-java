// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * TaxDeadlines: El Calendario fiscal del emisor: sus obligaciones con fecha límite y si ya se presentaron.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TaxDeadlines {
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
     * Hoy, para el SAT (AAAA-MM-DD).
     */
    @JsonProperty("today")
    private String today;

    /**
     * Las obligaciones de hace 60 días a 120 días adelante.
     */
    @JsonProperty("deadlines")
    private List<TaxDeadlinesDeadline> deadlines;

    /**
     * Persona física: la pregunta de la regla 2.8.1.17 por año.
     */
    @JsonProperty("income_questions")
    private List<TaxDeadlinesIncomeQuestion> incomeQuestions;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public TaxDeadlines setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public TaxDeadlines setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public TaxDeadlines setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public TaxDeadlines setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public TaxDeadlines setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Hoy, para el SAT (AAAA-MM-DD).
     */
    public String getToday() {
        return today;
    }

    public TaxDeadlines setToday(String today) {
        this.today = today;
        return this;
    }

    /**
     * Las obligaciones de hace 60 días a 120 días adelante.
     */
    public List<TaxDeadlinesDeadline> getDeadlines() {
        return deadlines;
    }

    public TaxDeadlines setDeadlines(List<TaxDeadlinesDeadline> deadlines) {
        this.deadlines = deadlines;
        return this;
    }

    /**
     * Persona física: la pregunta de la regla 2.8.1.17 por año.
     */
    public List<TaxDeadlinesIncomeQuestion> getIncomeQuestions() {
        return incomeQuestions;
    }

    public TaxDeadlines setIncomeQuestions(List<TaxDeadlinesIncomeQuestion> incomeQuestions) {
        this.incomeQuestions = incomeQuestions;
        return this;
    }
}
