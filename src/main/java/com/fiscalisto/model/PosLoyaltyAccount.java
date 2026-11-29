// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * PosLoyaltyAccount: Cuenta de puntos de lealtad de un cliente frecuente en Punto de venta.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosLoyaltyAccount {
    /**
     * Identificador de la cuenta de lealtad.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_loyalty_account`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño del programa.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Código de cliente frecuente (`LY-XXXXXX`).
     */
    @JsonProperty("code")
    private String code;

    /**
     * Nombre del cliente.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * Correo del cliente.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * Teléfono del cliente.
     */
    @JsonProperty("customer_phone")
    private String customerPhone;

    /**
     * RFC del cliente.
     */
    @JsonProperty("customer_tax_id")
    private String customerTaxId;

    /**
     * Saldo actual de puntos disponibles.
     */
    @JsonProperty("points_balance")
    private Long pointsBalance;

    /**
     * Total histórico de puntos acumulados.
     */
    @JsonProperty("lifetime_earned")
    private Long lifetimeEarned;

    /**
     * Total histórico de puntos canjeados.
     */
    @JsonProperty("lifetime_redeemed")
    private Long lifetimeRedeemed;

    /**
     * Número de compras acumuladas.
     */
    @JsonProperty("visits")
    private Long visits;

    /**
     * Fecha de la última compra con puntos.
     */
    @JsonProperty("last_visit_at")
    private String lastVisitAt;

    /**
     * Estado de la cuenta.
     * <p>
     * Valores: active, suspended.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Fecha de inscripción al programa.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Identificador de la cuenta de lealtad.
     */
    public String getId() {
        return id;
    }

    public PosLoyaltyAccount setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_loyalty_account`).
     */
    public String getObject() {
        return object;
    }

    public PosLoyaltyAccount setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosLoyaltyAccount setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño del programa.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosLoyaltyAccount setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosLoyaltyAccount setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosLoyaltyAccount setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Código de cliente frecuente (`LY-XXXXXX`).
     */
    public String getCode() {
        return code;
    }

    public PosLoyaltyAccount setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Nombre del cliente.
     */
    public String getCustomerName() {
        return customerName;
    }

    public PosLoyaltyAccount setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * Correo del cliente.
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    public PosLoyaltyAccount setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        return this;
    }

    /**
     * Teléfono del cliente.
     */
    public String getCustomerPhone() {
        return customerPhone;
    }

    public PosLoyaltyAccount setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
        return this;
    }

    /**
     * RFC del cliente.
     */
    public String getCustomerTaxId() {
        return customerTaxId;
    }

    public PosLoyaltyAccount setCustomerTaxId(String customerTaxId) {
        this.customerTaxId = customerTaxId;
        return this;
    }

    /**
     * Saldo actual de puntos disponibles.
     */
    public Long getPointsBalance() {
        return pointsBalance;
    }

    public PosLoyaltyAccount setPointsBalance(Long pointsBalance) {
        this.pointsBalance = pointsBalance;
        return this;
    }

    @JsonIgnore
    public PosLoyaltyAccount setPointsBalance(long pointsBalance) {
        return setPointsBalance(Long.valueOf(pointsBalance));
    }

    /**
     * Total histórico de puntos acumulados.
     */
    public Long getLifetimeEarned() {
        return lifetimeEarned;
    }

    public PosLoyaltyAccount setLifetimeEarned(Long lifetimeEarned) {
        this.lifetimeEarned = lifetimeEarned;
        return this;
    }

    @JsonIgnore
    public PosLoyaltyAccount setLifetimeEarned(long lifetimeEarned) {
        return setLifetimeEarned(Long.valueOf(lifetimeEarned));
    }

    /**
     * Total histórico de puntos canjeados.
     */
    public Long getLifetimeRedeemed() {
        return lifetimeRedeemed;
    }

    public PosLoyaltyAccount setLifetimeRedeemed(Long lifetimeRedeemed) {
        this.lifetimeRedeemed = lifetimeRedeemed;
        return this;
    }

    @JsonIgnore
    public PosLoyaltyAccount setLifetimeRedeemed(long lifetimeRedeemed) {
        return setLifetimeRedeemed(Long.valueOf(lifetimeRedeemed));
    }

    /**
     * Número de compras acumuladas.
     */
    public Long getVisits() {
        return visits;
    }

    public PosLoyaltyAccount setVisits(Long visits) {
        this.visits = visits;
        return this;
    }

    @JsonIgnore
    public PosLoyaltyAccount setVisits(long visits) {
        return setVisits(Long.valueOf(visits));
    }

    /**
     * Fecha de la última compra con puntos.
     */
    public String getLastVisitAt() {
        return lastVisitAt;
    }

    public PosLoyaltyAccount setLastVisitAt(String lastVisitAt) {
        this.lastVisitAt = lastVisitAt;
        return this;
    }

    /**
     * Estado de la cuenta.
     * <p>
     * Valores: active, suspended.
     */
    public String getStatus() {
        return status;
    }

    public PosLoyaltyAccount setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Fecha de inscripción al programa.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PosLoyaltyAccount setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
