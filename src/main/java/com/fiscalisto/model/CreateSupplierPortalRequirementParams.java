// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * CreateSupplierPortalRequirementParams: los campos de «Pedir algo nuevo en el portal».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateSupplierPortalRequirementParams {
    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    @JsonProperty("issuer")
    private String issuer;

    /**
     * onboarding: en su alta; invoice: con cada factura.
     * <p>
     * Valores: onboarding, invoice.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("scope")
    private String scope;

    /**
     * document (un archivo) o field (un dato).
     * <p>
     * Valores: document, field.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * Un documento: csf y opinion_32d se leen solos; también opinion_imss, opinion_infonavit, repse, icsoe, sisub, caratula, acta, poder, ine, domicilio, contrato, evidencia u otro.
     * <p>
     * Valores: csf, opinion_32d, opinion_imss, opinion_infonavit, repse, icsoe, sisub, caratula, acta, poder, ine, domicilio, contrato, evidencia, otro.
     */
    @JsonProperty("preset")
    private String preset;

    /**
     * Su nombre. Por omisión, el del documento.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Indicaciones para el proveedor.
     */
    @JsonProperty("help")
    private String help;

    /**
     * Un campo: text, number, date, select, yesno, email o phone.
     * <p>
     * Valores: text, number, date, select, yesno, email, phone.
     */
    @JsonProperty("field_type")
    private String fieldType;

    /**
     * Con select: sus opciones.
     */
    @JsonProperty("options")
    private List<String> options;

    /**
     * Un campo: sus validaciones como las devuelve GET (minLength, maxLength, format, min, max, integer, dates, days, from, to, expect, example). Reemplaza las que tenía.
     */
    @JsonProperty("validation")
    private Map<String, Object> validation;

    /**
     * Obligatorio (por omisión true).
     */
    @JsonProperty("required")
    private Boolean required;

    /**
     * A quién: todos, morales, fisicas o repse.
     * <p>
     * Valores: todos, morales, fisicas, repse.
     */
    @JsonProperty("applies_to")
    private String appliesTo;

    /**
     * Cada cuánto vence: nunca, mensual, trimestral, anual o dias.
     * <p>
     * Valores: nunca, mensual, trimestral, anual, dias.
     */
    @JsonProperty("renewal")
    private String renewal;

    /**
     * Con renewal dias: cuántos.
     */
    @JsonProperty("renewal_days")
    private Long renewalDays;

    /**
     * Un documento: los archivos que acepta. null: los de ese documento.
     */
    @JsonProperty("formats")
    private List<String> formats;

    /**
     * El emisor (iss_…). Por omisión, su único emisor.
     */
    public String getIssuer() {
        return issuer;
    }

    public CreateSupplierPortalRequirementParams setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }

    /**
     * onboarding: en su alta; invoice: con cada factura.
     * <p>
     * Valores: onboarding, invoice.
     * <p>
     * Obligatorio.
     */
    public String getScope() {
        return scope;
    }

    public CreateSupplierPortalRequirementParams setScope(String scope) {
        this.scope = scope;
        return this;
    }

    /**
     * document (un archivo) o field (un dato).
     * <p>
     * Valores: document, field.
     * <p>
     * Obligatorio.
     */
    public String getKind() {
        return kind;
    }

    public CreateSupplierPortalRequirementParams setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * Un documento: csf y opinion_32d se leen solos; también opinion_imss, opinion_infonavit, repse, icsoe, sisub, caratula, acta, poder, ine, domicilio, contrato, evidencia u otro.
     * <p>
     * Valores: csf, opinion_32d, opinion_imss, opinion_infonavit, repse, icsoe, sisub, caratula, acta, poder, ine, domicilio, contrato, evidencia, otro.
     */
    public String getPreset() {
        return preset;
    }

    public CreateSupplierPortalRequirementParams setPreset(String preset) {
        this.preset = preset;
        return this;
    }

    /**
     * Su nombre. Por omisión, el del documento.
     */
    public String getLabel() {
        return label;
    }

    public CreateSupplierPortalRequirementParams setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Indicaciones para el proveedor.
     */
    public String getHelp() {
        return help;
    }

    public CreateSupplierPortalRequirementParams setHelp(String help) {
        this.help = help;
        return this;
    }

    /**
     * Un campo: text, number, date, select, yesno, email o phone.
     * <p>
     * Valores: text, number, date, select, yesno, email, phone.
     */
    public String getFieldType() {
        return fieldType;
    }

    public CreateSupplierPortalRequirementParams setFieldType(String fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    /**
     * Con select: sus opciones.
     */
    public List<String> getOptions() {
        return options;
    }

    public CreateSupplierPortalRequirementParams setOptions(List<String> options) {
        this.options = options;
        return this;
    }

    /**
     * Un campo: sus validaciones como las devuelve GET (minLength, maxLength, format, min, max, integer, dates, days, from, to, expect, example). Reemplaza las que tenía.
     */
    public Map<String, Object> getValidation() {
        return validation;
    }

    public CreateSupplierPortalRequirementParams setValidation(Map<String, Object> validation) {
        this.validation = validation;
        return this;
    }

    /**
     * Obligatorio (por omisión true).
     */
    public Boolean getRequired() {
        return required;
    }

    public CreateSupplierPortalRequirementParams setRequired(Boolean required) {
        this.required = required;
        return this;
    }

    /**
     * A quién: todos, morales, fisicas o repse.
     * <p>
     * Valores: todos, morales, fisicas, repse.
     */
    public String getAppliesTo() {
        return appliesTo;
    }

    public CreateSupplierPortalRequirementParams setAppliesTo(String appliesTo) {
        this.appliesTo = appliesTo;
        return this;
    }

    /**
     * Cada cuánto vence: nunca, mensual, trimestral, anual o dias.
     * <p>
     * Valores: nunca, mensual, trimestral, anual, dias.
     */
    public String getRenewal() {
        return renewal;
    }

    public CreateSupplierPortalRequirementParams setRenewal(String renewal) {
        this.renewal = renewal;
        return this;
    }

    /**
     * Con renewal dias: cuántos.
     */
    public Long getRenewalDays() {
        return renewalDays;
    }

    public CreateSupplierPortalRequirementParams setRenewalDays(Long renewalDays) {
        this.renewalDays = renewalDays;
        return this;
    }

    @JsonIgnore
    public CreateSupplierPortalRequirementParams setRenewalDays(long renewalDays) {
        return setRenewalDays(Long.valueOf(renewalDays));
    }

    /**
     * Un documento: los archivos que acepta. null: los de ese documento.
     */
    public List<String> getFormats() {
        return formats;
    }

    public CreateSupplierPortalRequirementParams setFormats(List<String> formats) {
        this.formats = formats;
        return this;
    }
}
