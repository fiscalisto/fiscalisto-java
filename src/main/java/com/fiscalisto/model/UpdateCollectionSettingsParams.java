// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * UpdateCollectionSettingsParams: los campos de «Cambiar la cobranza automática».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateCollectionSettingsParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * Encendida, manda los recordatorios cada mañana a los clientes con saldo (en pruebas, solo a las personas de su cuenta).
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * Días de crédito de la empresa: una PPD vence estos días después de su fecha (un cliente o su grupo pueden tener los suyos, credit_days).
     */
    @JsonProperty("credit_days")
    private Long creditDays;

    /**
     * Los avisos, en días desde el vencimiento: negativo antes (-3), 0 el día, positivo después (7). De -60 a 365, hasta 10.
     */
    @JsonProperty("steps")
    private List<Long> steps;

    /**
     * Después del último aviso, repetirlo cada estos días; null: no repetir.
     */
    @JsonProperty("repeat_days")
    private Long repeatDays;

    /**
     * Cuántas veces como máximo se repite el último aviso.
     */
    @JsonProperty("repeat_times")
    private Long repeatTimes;

    /**
     * No se le escribe a quien debe menos de esto (pesos).
     */
    @JsonProperty("min_balance")
    private BigDecimal minBalance;

    /**
     * Solo de lunes a viernes: lo del fin de semana sale el lunes.
     */
    @JsonProperty("business_days_only")
    private Boolean businessDaysOnly;

    /**
     * Recordar también las PUE marcadas por cobrar (vencen al fin de su mes).
     */
    @JsonProperty("include_pue")
    private Boolean includePue;

    /**
     * Las PUE nuevas empiezan por cobrar («Me paga este mes») en lugar de pagadas.
     */
    @JsonProperty("pue_unpaid_by_default")
    private Boolean pueUnpaidByDefault;

    /**
     * Adjuntar su estado de cuenta en PDF.
     */
    @JsonProperty("attach_statement")
    private Boolean attachStatement;

    /**
     * Poner el enlace a su portal, donde ve y paga lo que debe.
     */
    @JsonProperty("portal_link")
    private Boolean portalLink;

    /**
     * Agradecerle cuando paga lo que se le recordó.
     */
    @JsonProperty("thank_you")
    private Boolean thankYou;

    /**
     * Solo WhatsApp: no sale ningún correo; los recordatorios esperan a mandarse a mano por WhatsApp (POST /v1/collection_reminders/whatsapp).
     */
    @JsonProperty("whatsapp_only")
    private Boolean whatsappOnly;

    /**
     * Al menos estos días entre dos correos al mismo cliente.
     */
    @JsonProperty("min_days_between")
    private Long minDaysBetween;

    /**
     * Solo facturas desde este día (AAAA-MM-DD); null: todas.
     */
    @JsonProperty("since")
    private String since;

    /**
     * Copia de cada recordatorio a estos correos (hasta 5).
     */
    @JsonProperty("cc")
    private List<String> cc;

    /**
     * A dónde llegan las respuestas; null: al correo de la empresa (el de su emisor o sucursal).
     */
    @JsonProperty("reply_to")
    private String replyTo;

    /**
     * Su propio asunto y texto de cada mensaje; null vuelve al de Fiscalisto. Como en la app, puede usar {cliente}, {empresa}, {saldo}, {vencimiento}, {dias} y {enlace}, y el texto lleva {facturas}, la lista de lo que debe.
     */
    @JsonProperty("templates")
    private UpdateCollectionSettingsParamsTemplates templates;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public UpdateCollectionSettingsParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * Encendida, manda los recordatorios cada mañana a los clientes con saldo (en pruebas, solo a las personas de su cuenta).
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public UpdateCollectionSettingsParams setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * Días de crédito de la empresa: una PPD vence estos días después de su fecha (un cliente o su grupo pueden tener los suyos, credit_days).
     */
    public Long getCreditDays() {
        return creditDays;
    }

    public UpdateCollectionSettingsParams setCreditDays(Long creditDays) {
        this.creditDays = creditDays;
        return this;
    }

    @JsonIgnore
    public UpdateCollectionSettingsParams setCreditDays(long creditDays) {
        return setCreditDays(Long.valueOf(creditDays));
    }

    /**
     * Los avisos, en días desde el vencimiento: negativo antes (-3), 0 el día, positivo después (7). De -60 a 365, hasta 10.
     */
    public List<Long> getSteps() {
        return steps;
    }

    public UpdateCollectionSettingsParams setSteps(List<Long> steps) {
        this.steps = steps;
        return this;
    }

    /**
     * Después del último aviso, repetirlo cada estos días; null: no repetir.
     */
    public Long getRepeatDays() {
        return repeatDays;
    }

    public UpdateCollectionSettingsParams setRepeatDays(Long repeatDays) {
        this.repeatDays = repeatDays;
        return this;
    }

    @JsonIgnore
    public UpdateCollectionSettingsParams setRepeatDays(long repeatDays) {
        return setRepeatDays(Long.valueOf(repeatDays));
    }

    /**
     * Cuántas veces como máximo se repite el último aviso.
     */
    public Long getRepeatTimes() {
        return repeatTimes;
    }

    public UpdateCollectionSettingsParams setRepeatTimes(Long repeatTimes) {
        this.repeatTimes = repeatTimes;
        return this;
    }

    @JsonIgnore
    public UpdateCollectionSettingsParams setRepeatTimes(long repeatTimes) {
        return setRepeatTimes(Long.valueOf(repeatTimes));
    }

    /**
     * No se le escribe a quien debe menos de esto (pesos).
     */
    public BigDecimal getMinBalance() {
        return minBalance;
    }

    public UpdateCollectionSettingsParams setMinBalance(BigDecimal minBalance) {
        this.minBalance = minBalance;
        return this;
    }

    @JsonIgnore
    public UpdateCollectionSettingsParams setMinBalance(double minBalance) {
        return setMinBalance(BigDecimal.valueOf(minBalance));
    }

    /**
     * Solo de lunes a viernes: lo del fin de semana sale el lunes.
     */
    public Boolean getBusinessDaysOnly() {
        return businessDaysOnly;
    }

    public UpdateCollectionSettingsParams setBusinessDaysOnly(Boolean businessDaysOnly) {
        this.businessDaysOnly = businessDaysOnly;
        return this;
    }

    /**
     * Recordar también las PUE marcadas por cobrar (vencen al fin de su mes).
     */
    public Boolean getIncludePue() {
        return includePue;
    }

    public UpdateCollectionSettingsParams setIncludePue(Boolean includePue) {
        this.includePue = includePue;
        return this;
    }

    /**
     * Las PUE nuevas empiezan por cobrar («Me paga este mes») en lugar de pagadas.
     */
    public Boolean getPueUnpaidByDefault() {
        return pueUnpaidByDefault;
    }

    public UpdateCollectionSettingsParams setPueUnpaidByDefault(Boolean pueUnpaidByDefault) {
        this.pueUnpaidByDefault = pueUnpaidByDefault;
        return this;
    }

    /**
     * Adjuntar su estado de cuenta en PDF.
     */
    public Boolean getAttachStatement() {
        return attachStatement;
    }

    public UpdateCollectionSettingsParams setAttachStatement(Boolean attachStatement) {
        this.attachStatement = attachStatement;
        return this;
    }

    /**
     * Poner el enlace a su portal, donde ve y paga lo que debe.
     */
    public Boolean getPortalLink() {
        return portalLink;
    }

    public UpdateCollectionSettingsParams setPortalLink(Boolean portalLink) {
        this.portalLink = portalLink;
        return this;
    }

    /**
     * Agradecerle cuando paga lo que se le recordó.
     */
    public Boolean getThankYou() {
        return thankYou;
    }

    public UpdateCollectionSettingsParams setThankYou(Boolean thankYou) {
        this.thankYou = thankYou;
        return this;
    }

    /**
     * Solo WhatsApp: no sale ningún correo; los recordatorios esperan a mandarse a mano por WhatsApp (POST /v1/collection_reminders/whatsapp).
     */
    public Boolean getWhatsappOnly() {
        return whatsappOnly;
    }

    public UpdateCollectionSettingsParams setWhatsappOnly(Boolean whatsappOnly) {
        this.whatsappOnly = whatsappOnly;
        return this;
    }

    /**
     * Al menos estos días entre dos correos al mismo cliente.
     */
    public Long getMinDaysBetween() {
        return minDaysBetween;
    }

    public UpdateCollectionSettingsParams setMinDaysBetween(Long minDaysBetween) {
        this.minDaysBetween = minDaysBetween;
        return this;
    }

    @JsonIgnore
    public UpdateCollectionSettingsParams setMinDaysBetween(long minDaysBetween) {
        return setMinDaysBetween(Long.valueOf(minDaysBetween));
    }

    /**
     * Solo facturas desde este día (AAAA-MM-DD); null: todas.
     */
    public String getSince() {
        return since;
    }

    public UpdateCollectionSettingsParams setSince(String since) {
        this.since = since;
        return this;
    }

    /**
     * Copia de cada recordatorio a estos correos (hasta 5).
     */
    public List<String> getCc() {
        return cc;
    }

    public UpdateCollectionSettingsParams setCc(List<String> cc) {
        this.cc = cc;
        return this;
    }

    /**
     * A dónde llegan las respuestas; null: al correo de la empresa (el de su emisor o sucursal).
     */
    public String getReplyTo() {
        return replyTo;
    }

    public UpdateCollectionSettingsParams setReplyTo(String replyTo) {
        this.replyTo = replyTo;
        return this;
    }

    /**
     * Su propio asunto y texto de cada mensaje; null vuelve al de Fiscalisto. Como en la app, puede usar {cliente}, {empresa}, {saldo}, {vencimiento}, {dias} y {enlace}, y el texto lleva {facturas}, la lista de lo que debe.
     */
    public UpdateCollectionSettingsParamsTemplates getTemplates() {
        return templates;
    }

    public UpdateCollectionSettingsParams setTemplates(UpdateCollectionSettingsParamsTemplates templates) {
        this.templates = templates;
        return this;
    }
}
