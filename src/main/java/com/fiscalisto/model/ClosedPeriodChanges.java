// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * ClosedPeriodChanges: Qué cambió en un mes cerrado desde que se cerró.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClosedPeriodChanges {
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
     * El mes (AAAA-MM).
     */
    @JsonProperty("month")
    private String month;

    /**
     * true si algo cambió desde que se cerró; false si no está cerrado, se cerró antes de guardar sus saldos o nada cambió.
     */
    @JsonProperty("changed")
    private Boolean changed;

    /**
     * Cuándo se cerró, o null.
     */
    @JsonProperty("closed_at")
    private String closedAt;

    /**
     * Las cuentas cuyos cargos, abonos o saldo cambiaron.
     */
    @JsonProperty("accounts")
    private List<ClosedPeriodChangesAccount> accounts;

    /**
     * Los CFDI del mes que probablemente lo cambiaron (hasta 50).
     */
    @JsonProperty("cfdi")
    private List<ClosedPeriodChangesCfdiItem> cfdi;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public ClosedPeriodChanges setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public ClosedPeriodChanges setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public ClosedPeriodChanges setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ClosedPeriodChanges setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public ClosedPeriodChanges setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * El mes (AAAA-MM).
     */
    public String getMonth() {
        return month;
    }

    public ClosedPeriodChanges setMonth(String month) {
        this.month = month;
        return this;
    }

    /**
     * true si algo cambió desde que se cerró; false si no está cerrado, se cerró antes de guardar sus saldos o nada cambió.
     */
    public Boolean getChanged() {
        return changed;
    }

    public ClosedPeriodChanges setChanged(Boolean changed) {
        this.changed = changed;
        return this;
    }

    /**
     * Cuándo se cerró, o null.
     */
    public String getClosedAt() {
        return closedAt;
    }

    public ClosedPeriodChanges setClosedAt(String closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    /**
     * Las cuentas cuyos cargos, abonos o saldo cambiaron.
     */
    public List<ClosedPeriodChangesAccount> getAccounts() {
        return accounts;
    }

    public ClosedPeriodChanges setAccounts(List<ClosedPeriodChangesAccount> accounts) {
        this.accounts = accounts;
        return this;
    }

    /**
     * Los CFDI del mes que probablemente lo cambiaron (hasta 50).
     */
    public List<ClosedPeriodChangesCfdiItem> getCfdi() {
        return cfdi;
    }

    public ClosedPeriodChanges setCfdi(List<ClosedPeriodChangesCfdiItem> cfdi) {
        this.cfdi = cfdi;
        return this;
    }
}
