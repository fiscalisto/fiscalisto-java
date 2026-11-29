// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;

/**
 * PosGiftCard: Una tarjeta de regalo recargable (GC-…) o monedero electrónico.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PosGiftCard {
    /**
     * Identificador de la tarjeta de regalo.
     */
    @JsonProperty("id")
    private String id;

    /**
     * Tipo de objeto (`pos_gift_card`).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción, false en pruebas.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El emisor (iss_…) dueño de la tarjeta.
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Código canjeable (`GC-XXXXXX` o `SC-XXXXXX`).
     */
    @JsonProperty("code")
    private String code;

    /**
     * Tipo (`gift_card` o `store_credit`).
     * <p>
     * Valores: gift_card, store_credit.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Estado actual de la tarjeta.
     * <p>
     * Valores: active, redeemed, expired, cancelled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Nombre del titular.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * Correo del titular.
     */
    @JsonProperty("customer_email")
    private String customerEmail;

    /**
     * Teléfono del titular.
     */
    @JsonProperty("customer_phone")
    private String customerPhone;

    /**
     * Monto inicial al emitirla.
     */
    @JsonProperty("initial_amount")
    private BigDecimal initialAmount;

    /**
     * Saldo disponible actual en MXN.
     */
    @JsonProperty("balance")
    private BigDecimal balance;

    /**
     * Fecha de vigencia (si aplica).
     */
    @JsonProperty("expires_at")
    private String expiresAt;

    /**
     * Historial inmutable de emisiones, recargas y canjes.
     */
    @JsonProperty("transactions")
    private List<PosGiftCardTransaction> transactions;

    /**
     * Fecha de emisión de la tarjeta.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Identificador de la tarjeta de regalo.
     */
    public String getId() {
        return id;
    }

    public PosGiftCard setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Tipo de objeto (`pos_gift_card`).
     */
    public String getObject() {
        return object;
    }

    public PosGiftCard setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción, false en pruebas.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PosGiftCard setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El emisor (iss_…) dueño de la tarjeta.
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public PosGiftCard setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public PosGiftCard setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public PosGiftCard setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Código canjeable (`GC-XXXXXX` o `SC-XXXXXX`).
     */
    public String getCode() {
        return code;
    }

    public PosGiftCard setCode(String code) {
        this.code = code;
        return this;
    }

    /**
     * Tipo (`gift_card` o `store_credit`).
     * <p>
     * Valores: gift_card, store_credit.
     */
    public String getKind() {
        return kind;
    }

    public PosGiftCard setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Estado actual de la tarjeta.
     * <p>
     * Valores: active, redeemed, expired, cancelled.
     */
    public String getStatus() {
        return status;
    }

    public PosGiftCard setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Nombre del titular.
     */
    public String getCustomerName() {
        return customerName;
    }

    public PosGiftCard setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * Correo del titular.
     */
    public String getCustomerEmail() {
        return customerEmail;
    }

    public PosGiftCard setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
        return this;
    }

    /**
     * Teléfono del titular.
     */
    public String getCustomerPhone() {
        return customerPhone;
    }

    public PosGiftCard setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
        return this;
    }

    /**
     * Monto inicial al emitirla.
     */
    public BigDecimal getInitialAmount() {
        return initialAmount;
    }

    public PosGiftCard setInitialAmount(BigDecimal initialAmount) {
        this.initialAmount = initialAmount;
        return this;
    }

    @JsonIgnore
    public PosGiftCard setInitialAmount(double initialAmount) {
        return setInitialAmount(BigDecimal.valueOf(initialAmount));
    }

    /**
     * Saldo disponible actual en MXN.
     */
    public BigDecimal getBalance() {
        return balance;
    }

    public PosGiftCard setBalance(BigDecimal balance) {
        this.balance = balance;
        return this;
    }

    @JsonIgnore
    public PosGiftCard setBalance(double balance) {
        return setBalance(BigDecimal.valueOf(balance));
    }

    /**
     * Fecha de vigencia (si aplica).
     */
    public String getExpiresAt() {
        return expiresAt;
    }

    public PosGiftCard setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    /**
     * Historial inmutable de emisiones, recargas y canjes.
     */
    public List<PosGiftCardTransaction> getTransactions() {
        return transactions;
    }

    public PosGiftCard setTransactions(List<PosGiftCardTransaction> transactions) {
        this.transactions = transactions;
        return this;
    }

    /**
     * Fecha de emisión de la tarjeta.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public PosGiftCard setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
}
