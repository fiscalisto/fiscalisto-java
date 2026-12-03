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
 * CollectionSettings: La cobranza automática de la empresa (Ajustes › Cobranza automática): cuándo y cómo les recuerda a sus clientes lo que deben. Vale para todos sus RFC.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionSettings {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * Si manda los recordatorios cada mañana.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * Días de crédito de la empresa (un cliente o su grupo pueden tener los suyos).
     */
    @JsonProperty("credit_days")
    private Long creditDays;

    /**
     * Los avisos, en días desde el vencimiento (negativo antes, 0 el día).
     */
    @JsonProperty("steps")
    private List<Long> steps;

    /**
     * Después del último aviso, cada cuántos días se repite; null: no se repite.
     */
    @JsonProperty("repeat_days")
    private Long repeatDays;

    /**
     * Cuántas veces como máximo se repite.
     */
    @JsonProperty("repeat_times")
    private Long repeatTimes;

    /**
     * No se le escribe a quien debe menos de esto (pesos).
     */
    @JsonProperty("min_balance")
    private BigDecimal minBalance;

    /**
     * Solo de lunes a viernes.
     */
    @JsonProperty("business_days_only")
    private Boolean businessDaysOnly;

    /**
     * Si recuerda también las PUE por cobrar.
     */
    @JsonProperty("include_pue")
    private Boolean includePue;

    /**
     * Si las PUE nuevas empiezan por cobrar en lugar de pagadas.
     */
    @JsonProperty("pue_unpaid_by_default")
    private Boolean pueUnpaidByDefault;

    /**
     * Si adjunta el estado de cuenta en PDF.
     */
    @JsonProperty("attach_statement")
    private Boolean attachStatement;

    /**
     * Si pone el enlace a su portal.
     */
    @JsonProperty("portal_link")
    private Boolean portalLink;

    /**
     * Si agradece cuando le pagan lo recordado.
     */
    @JsonProperty("thank_you")
    private Boolean thankYou;

    /**
     * Solo WhatsApp: no sale ningún correo; se mandan a mano por WhatsApp.
     */
    @JsonProperty("whatsapp_only")
    private Boolean whatsappOnly;

    /**
     * Días mínimos entre dos correos al mismo cliente.
     */
    @JsonProperty("min_days_between")
    private Long minDaysBetween;

    /**
     * Solo facturas desde este día; null: todas.
     */
    @JsonProperty("since")
    private String since;

    /**
     * A quién le llega copia de cada recordatorio.
     */
    @JsonProperty("cc")
    private List<String> cc;

    /**
     * A dónde llegan las respuestas; null: al correo de la empresa.
     */
    @JsonProperty("reply_to")
    private String replyTo;

    /**
     * El texto de cada mensaje.
     */
    @JsonProperty("templates")
    private CollectionSettingsTemplates templates;

    /**
     * Cuándo se cambió por última vez; null: nunca.
     */
    @JsonProperty("updated_at")
    private String updatedAt;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public CollectionSettings setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public CollectionSettings setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CollectionSettings setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public CollectionSettings setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public CollectionSettings setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Si manda los recordatorios cada mañana.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public CollectionSettings setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * Días de crédito de la empresa (un cliente o su grupo pueden tener los suyos).
     */
    public Long getCreditDays() {
        return creditDays;
    }

    public CollectionSettings setCreditDays(Long creditDays) {
        this.creditDays = creditDays;
        return this;
    }

    @JsonIgnore
    public CollectionSettings setCreditDays(long creditDays) {
        return setCreditDays(Long.valueOf(creditDays));
    }

    /**
     * Los avisos, en días desde el vencimiento (negativo antes, 0 el día).
     */
    public List<Long> getSteps() {
        return steps;
    }

    public CollectionSettings setSteps(List<Long> steps) {
        this.steps = steps;
        return this;
    }

    /**
     * Después del último aviso, cada cuántos días se repite; null: no se repite.
     */
    public Long getRepeatDays() {
        return repeatDays;
    }

    public CollectionSettings setRepeatDays(Long repeatDays) {
        this.repeatDays = repeatDays;
        return this;
    }

    @JsonIgnore
    public CollectionSettings setRepeatDays(long repeatDays) {
        return setRepeatDays(Long.valueOf(repeatDays));
    }

    /**
     * Cuántas veces como máximo se repite.
     */
    public Long getRepeatTimes() {
        return repeatTimes;
    }

    public CollectionSettings setRepeatTimes(Long repeatTimes) {
        this.repeatTimes = repeatTimes;
        return this;
    }

    @JsonIgnore
    public CollectionSettings setRepeatTimes(long repeatTimes) {
        return setRepeatTimes(Long.valueOf(repeatTimes));
    }

    /**
     * No se le escribe a quien debe menos de esto (pesos).
     */
    public BigDecimal getMinBalance() {
        return minBalance;
    }

    public CollectionSettings setMinBalance(BigDecimal minBalance) {
        this.minBalance = minBalance;
        return this;
    }

    @JsonIgnore
    public CollectionSettings setMinBalance(double minBalance) {
        return setMinBalance(BigDecimal.valueOf(minBalance));
    }

    /**
     * Solo de lunes a viernes.
     */
    public Boolean getBusinessDaysOnly() {
        return businessDaysOnly;
    }

    public CollectionSettings setBusinessDaysOnly(Boolean businessDaysOnly) {
        this.businessDaysOnly = businessDaysOnly;
        return this;
    }

    /**
     * Si recuerda también las PUE por cobrar.
     */
    public Boolean getIncludePue() {
        return includePue;
    }

    public CollectionSettings setIncludePue(Boolean includePue) {
        this.includePue = includePue;
        return this;
    }

    /**
     * Si las PUE nuevas empiezan por cobrar en lugar de pagadas.
     */
    public Boolean getPueUnpaidByDefault() {
        return pueUnpaidByDefault;
    }

    public CollectionSettings setPueUnpaidByDefault(Boolean pueUnpaidByDefault) {
        this.pueUnpaidByDefault = pueUnpaidByDefault;
        return this;
    }

    /**
     * Si adjunta el estado de cuenta en PDF.
     */
    public Boolean getAttachStatement() {
        return attachStatement;
    }

    public CollectionSettings setAttachStatement(Boolean attachStatement) {
        this.attachStatement = attachStatement;
        return this;
    }

    /**
     * Si pone el enlace a su portal.
     */
    public Boolean getPortalLink() {
        return portalLink;
    }

    public CollectionSettings setPortalLink(Boolean portalLink) {
        this.portalLink = portalLink;
        return this;
    }

    /**
     * Si agradece cuando le pagan lo recordado.
     */
    public Boolean getThankYou() {
        return thankYou;
    }

    public CollectionSettings setThankYou(Boolean thankYou) {
        this.thankYou = thankYou;
        return this;
    }

    /**
     * Solo WhatsApp: no sale ningún correo; se mandan a mano por WhatsApp.
     */
    public Boolean getWhatsappOnly() {
        return whatsappOnly;
    }

    public CollectionSettings setWhatsappOnly(Boolean whatsappOnly) {
        this.whatsappOnly = whatsappOnly;
        return this;
    }

    /**
     * Días mínimos entre dos correos al mismo cliente.
     */
    public Long getMinDaysBetween() {
        return minDaysBetween;
    }

    public CollectionSettings setMinDaysBetween(Long minDaysBetween) {
        this.minDaysBetween = minDaysBetween;
        return this;
    }

    @JsonIgnore
    public CollectionSettings setMinDaysBetween(long minDaysBetween) {
        return setMinDaysBetween(Long.valueOf(minDaysBetween));
    }

    /**
     * Solo facturas desde este día; null: todas.
     */
    public String getSince() {
        return since;
    }

    public CollectionSettings setSince(String since) {
        this.since = since;
        return this;
    }

    /**
     * A quién le llega copia de cada recordatorio.
     */
    public List<String> getCc() {
        return cc;
    }

    public CollectionSettings setCc(List<String> cc) {
        this.cc = cc;
        return this;
    }

    /**
     * A dónde llegan las respuestas; null: al correo de la empresa.
     */
    public String getReplyTo() {
        return replyTo;
    }

    public CollectionSettings setReplyTo(String replyTo) {
        this.replyTo = replyTo;
        return this;
    }

    /**
     * El texto de cada mensaje.
     */
    public CollectionSettingsTemplates getTemplates() {
        return templates;
    }

    public CollectionSettings setTemplates(CollectionSettingsTemplates templates) {
        this.templates = templates;
        return this;
    }

    /**
     * Cuándo se cambió por última vez; null: nunca.
     */
    public String getUpdatedAt() {
        return updatedAt;
    }

    public CollectionSettings setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
}
