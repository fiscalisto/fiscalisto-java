// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateCustomerCollectionParams: los campos de «Pausar o quitar los recordatorios de un cliente».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateCustomerCollectionParams {
    /**
     * auto: la cobranza automática le recuerda lo que debe; off: nunca se le recuerda (como «No recordarle» en su ficha).
     * <p>
     * Valores: auto, off.
     */
    @JsonProperty("reminders")
    private String reminders;

    /**
     * Sin recordatorios hasta este día, inclusive (AAAA-MM-DD, hoy o después); null quita la pausa.
     */
    @JsonProperty("paused_until")
    private String pausedUntil;

    /**
     * Su «Cobros en línea»: auto sigue las reglas del emisor; off solo transferencia (SPEI); always permite todos los procesadores activos; stripe o mercadopago solo ese. Cambiarlo pide empresa:cuentas en todos los RFC de la empresa.
     * <p>
     * Valores: auto, off, always, stripe, mercadopago.
     */
    @JsonProperty("online_payments")
    private String onlinePayments;

    /**
     * auto: la cobranza automática le recuerda lo que debe; off: nunca se le recuerda (como «No recordarle» en su ficha).
     * <p>
     * Valores: auto, off.
     */
    public String getReminders() {
        return reminders;
    }

    public UpdateCustomerCollectionParams setReminders(String reminders) {
        this.reminders = reminders;
        return this;
    }

    /**
     * Sin recordatorios hasta este día, inclusive (AAAA-MM-DD, hoy o después); null quita la pausa.
     */
    public String getPausedUntil() {
        return pausedUntil;
    }

    public UpdateCustomerCollectionParams setPausedUntil(String pausedUntil) {
        this.pausedUntil = pausedUntil;
        return this;
    }

    /**
     * Su «Cobros en línea»: auto sigue las reglas del emisor; off solo transferencia (SPEI); always permite todos los procesadores activos; stripe o mercadopago solo ese. Cambiarlo pide empresa:cuentas en todos los RFC de la empresa.
     * <p>
     * Valores: auto, off, always, stripe, mercadopago.
     */
    public String getOnlinePayments() {
        return onlinePayments;
    }

    public UpdateCustomerCollectionParams setOnlinePayments(String onlinePayments) {
        this.onlinePayments = onlinePayments;
        return this;
    }
}
