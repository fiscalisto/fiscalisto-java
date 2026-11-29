// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * PosRegister: Una caja registradora configurada en Punto de venta.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosRegister {
    /**
     * Identificador único de la caja.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_register`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño de la caja.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Nombre visible de la caja.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Giro preconfigurado (retail, restaurant, etc.).
     */
    @JsonProperty("preset")
    private String preset;

    /**
     * Modo de corte (`open`, `blind_reveal`, `blind_strict`).
     */
    @JsonProperty("close_mode")
    private String closeMode;

    /**
     * Si envía comandas a la pantalla de cocina (KDS).
     */
    @JsonProperty("kds_enabled")
    private Boolean kdsEnabled;

    /**
     * Si acumula y canjea puntos de lealtad.
     */
    @JsonProperty("loyalty_enabled")
    private Boolean loyaltyEnabled;

    /**
     * Si la caja está activa para abrir turnos.
     */
    @JsonProperty("active")
    private Boolean active;

    /**
     * Fecha de creación de la caja.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Identificador único de la caja.
     */
    public String getId() {
        return id;
    }

    public PosRegister setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_register`).
     */
    public String getObject() {
        return object;
    }

    public PosRegister setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosRegister setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño de la caja.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosRegister setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosRegister setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosRegister setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Nombre visible de la caja.
     */
    public String getName() {
        return name;
    }

    public PosRegister setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Giro preconfigurado (retail, restaurant, etc.).
     */
    public String getPreset() {
        return preset;
    }

    public PosRegister setPreset(String preset) {
        this.preset = preset;
        return this;
    }

    /**
     * Modo de corte (`open`, `blind_reveal`, `blind_strict`).
     */
    public String getCloseMode() {
        return closeMode;
    }

    public PosRegister setCloseMode(String closeMode) {
        this.closeMode = closeMode;
        return this;
    }

    /**
     * Si envía comandas a la pantalla de cocina (KDS).
     */
    public Boolean getKdsEnabled() {
        return kdsEnabled;
    }

    public PosRegister setKdsEnabled(Boolean kdsEnabled) {
        this.kdsEnabled = kdsEnabled;
        return this;
    }

    /**
     * Si acumula y canjea puntos de lealtad.
     */
    public Boolean getLoyaltyEnabled() {
        return loyaltyEnabled;
    }

    public PosRegister setLoyaltyEnabled(Boolean loyaltyEnabled) {
        this.loyaltyEnabled = loyaltyEnabled;
        return this;
    }

    /**
     * Si la caja está activa para abrir turnos.
     */
    public Boolean getActive() {
        return active;
    }

    public PosRegister setActive(Boolean active) {
        this.active = active;
        return this;
    }

    /**
     * Fecha de creación de la caja.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PosRegister setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
