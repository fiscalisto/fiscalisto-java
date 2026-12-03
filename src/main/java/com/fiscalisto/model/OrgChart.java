// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * OrgChart: El organigrama de la empresa: sus áreas y quién le reporta a quién.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrgChart {
    /**
     * Siempre org_chart.
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) de la empresa.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Las áreas, en el orden de la app.
     */
    @JsonProperty("areas")
    private List<OrgChartArea> areas;

    /**
     * Las personas con jefe, área o puesto.
     */
    @JsonProperty("people")
    private List<OrgChartPeopleItem> people;

    /**
     * Siempre org_chart.
     */
    public String getObject() {
        return object;
    }

    public OrgChart setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public OrgChart setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) de la empresa.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public OrgChart setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public OrgChart setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public OrgChart setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Las áreas, en el orden de la app.
     */
    public List<OrgChartArea> getAreas() {
        return areas;
    }

    public OrgChart setAreas(List<OrgChartArea> areas) {
        this.areas = areas;
        return this;
    }

    /**
     * Las personas con jefe, área o puesto.
     */
    public List<OrgChartPeopleItem> getPeople() {
        return people;
    }

    public OrgChart setPeople(List<OrgChartPeopleItem> people) {
        this.people = people;
        return this;
    }
}
