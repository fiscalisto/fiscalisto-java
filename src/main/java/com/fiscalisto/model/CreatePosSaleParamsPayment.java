// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * CreatePosSaleParamsPayment: CreatePosSaleParamsPayment.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePosSaleParamsPayment {
    /**
     * Forma de pago: 01 efectivo, 03 transferencia, 04 tarjeta de crédito, 08 vales, 28 tarjeta de débito, `store_credit` saldo a favor (con store_credit_code) o `credit` fiado.
     * <p>
     * Valores: 28, 01, 03, 04, 08, store_credit, credit.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("method")
    private String method;

    /**
     * Lo que paga con esta forma. En efectivo puede pasar del total: la diferencia es el cambio.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * Referencia del cobro (transferencia, terminal).
     */
    @JsonProperty("reference")
    private String reference;

    /**
     * Con `store_credit`: el código del saldo a favor (SC-…).
     */
    @JsonProperty("store_credit_code")
    private String storeCreditCode;

    /**
     * Con tarjeta: sus últimos 4 dígitos.
     */
    @JsonProperty("card_last4")
    private String cardLast4;

    /**
     * Con tarjeta: el número de autorización.
     */
    @JsonProperty("auth_code")
    private String authCode;

    /**
     * Forma de pago: 01 efectivo, 03 transferencia, 04 tarjeta de crédito, 08 vales, 28 tarjeta de débito, `store_credit` saldo a favor (con store_credit_code) o `credit` fiado.
     * <p>
     * Valores: 28, 01, 03, 04, 08, store_credit, credit.
     * <p>
     * Obligatorio.
     */
    public String getMethod() {
        return method;
    }

    public CreatePosSaleParamsPayment setMethod(String method) {
        this.method = method;
        return this;
    }

    /**
     * Lo que paga con esta forma. En efectivo puede pasar del total: la diferencia es el cambio.
     * <p>
     * Obligatorio.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public CreatePosSaleParamsPayment setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public CreatePosSaleParamsPayment setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * Referencia del cobro (transferencia, terminal).
     */
    public String getReference() {
        return reference;
    }

    public CreatePosSaleParamsPayment setReference(String reference) {
        this.reference = reference;
        return this;
    }

    /**
     * Con `store_credit`: el código del saldo a favor (SC-…).
     */
    public String getStoreCreditCode() {
        return storeCreditCode;
    }

    public CreatePosSaleParamsPayment setStoreCreditCode(String storeCreditCode) {
        this.storeCreditCode = storeCreditCode;
        return this;
    }

    /**
     * Con tarjeta: sus últimos 4 dígitos.
     */
    public String getCardLast4() {
        return cardLast4;
    }

    public CreatePosSaleParamsPayment setCardLast4(String cardLast4) {
        this.cardLast4 = cardLast4;
        return this;
    }

    /**
     * Con tarjeta: el número de autorización.
     */
    public String getAuthCode() {
        return authCode;
    }

    public CreatePosSaleParamsPayment setAuthCode(String authCode) {
        this.authCode = authCode;
        return this;
    }
}
