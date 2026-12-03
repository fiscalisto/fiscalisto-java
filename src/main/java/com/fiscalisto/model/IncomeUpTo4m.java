// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * IncomeUpTo4m: Si los ingresos de un año de una persona física llegaron a $4,000,000 (regla 2.8.1.17).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IncomeUpTo4m {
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
     * El año de los ingresos.
     */
    @JsonProperty("income_year")
    private Long incomeYear;

    /**
     * El ejercicio que decide.
     */
    @JsonProperty("decides_year")
    private Long decidesYear;

    /**
     * La respuesta, o null (borrada).
     */
    @JsonProperty("up_to_4m")
    private Boolean upTo4m;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public IncomeUpTo4m setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public IncomeUpTo4m setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public IncomeUpTo4m setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IncomeUpTo4m setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public IncomeUpTo4m setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El año de los ingresos.
     */
    public Long getIncomeYear() {
        return incomeYear;
    }

    public IncomeUpTo4m setIncomeYear(Long incomeYear) {
        this.incomeYear = incomeYear;
        return this;
    }

    @JsonIgnore
    public IncomeUpTo4m setIncomeYear(long incomeYear) {
        return setIncomeYear(Long.valueOf(incomeYear));
    }

    /**
     * El ejercicio que decide.
     */
    public Long getDecidesYear() {
        return decidesYear;
    }

    public IncomeUpTo4m setDecidesYear(Long decidesYear) {
        this.decidesYear = decidesYear;
        return this;
    }

    @JsonIgnore
    public IncomeUpTo4m setDecidesYear(long decidesYear) {
        return setDecidesYear(Long.valueOf(decidesYear));
    }

    /**
     * La respuesta, o null (borrada).
     */
    public Boolean getUpTo4m() {
        return upTo4m;
    }

    public IncomeUpTo4m setUpTo4m(Boolean upTo4m) {
        this.upTo4m = upTo4m;
        return this;
    }
}
