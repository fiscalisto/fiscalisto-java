// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;
import java.util.Map;

/**
 * SupplierPortalRequirement: Algo que el Portal de proveedores pide: un documento o un dato, en el alta o con cada factura.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierPortalRequirement {
    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    @JsonProperty("id")
    private String id;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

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
     * onboarding: en su alta; invoice: con cada factura.
     * <p>
     * Valores: onboarding, invoice.
     */
    @JsonProperty("scope")
    private String scope;

    /**
     * document o field.
     * <p>
     * Valores: document, field.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * El documento (csf, opinion_32d, repse…).
     */
    @JsonProperty("preset")
    private String preset;

    /**
     * Su nombre.
     */
    @JsonProperty("label")
    private String label;

    /**
     * Sus indicaciones.
     */
    @JsonProperty("help")
    private String help;

    /**
     * Un campo: su tipo.
     */
    @JsonProperty("field_type")
    private String fieldType;

    /**
     * Con select: sus opciones.
     */
    @JsonProperty("options")
    private List<String> options;

    /**
     * Un campo: sus validaciones.
     */
    @JsonProperty("validation")
    private Map<String, Object> validation;

    /**
     * Obligatorio.
     */
    @JsonProperty("required")
    private Boolean required;

    /**
     * A quién se le pide.
     * <p>
     * Valores: todos, morales, fisicas, repse.
     */
    @JsonProperty("applies_to")
    private String appliesTo;

    /**
     * Cada cuánto vence.
     * <p>
     * Valores: nunca, mensual, trimestral, anual, dias.
     */
    @JsonProperty("renewal")
    private String renewal;

    /**
     * Con dias: cuántos.
     */
    @JsonProperty("renewal_days")
    private Long renewalDays;

    /**
     * Un documento: los archivos que acepta.
     */
    @JsonProperty("formats")
    private List<String> formats;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public SupplierPortalRequirement setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public SupplierPortalRequirement setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public SupplierPortalRequirement setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public SupplierPortalRequirement setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public SupplierPortalRequirement setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public SupplierPortalRequirement setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * onboarding: en su alta; invoice: con cada factura.
     * <p>
     * Valores: onboarding, invoice.
     */
    public String getScope() {
        return scope;
    }

    public SupplierPortalRequirement setScope(String scope) {
        this.scope = scope;
        return this;
    }

    /**
     * document o field.
     * <p>
     * Valores: document, field.
     */
    public String getKind() {
        return kind;
    }

    public SupplierPortalRequirement setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * El documento (csf, opinion_32d, repse…).
     */
    public String getPreset() {
        return preset;
    }

    public SupplierPortalRequirement setPreset(String preset) {
        this.preset = preset;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getLabel() {
        return label;
    }

    public SupplierPortalRequirement setLabel(String label) {
        this.label = label;
        return this;
    }

    /**
     * Sus indicaciones.
     */
    public String getHelp() {
        return help;
    }

    public SupplierPortalRequirement setHelp(String help) {
        this.help = help;
        return this;
    }

    /**
     * Un campo: su tipo.
     */
    public String getFieldType() {
        return fieldType;
    }

    public SupplierPortalRequirement setFieldType(String fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    /**
     * Con select: sus opciones.
     */
    public List<String> getOptions() {
        return options;
    }

    public SupplierPortalRequirement setOptions(List<String> options) {
        this.options = options;
        return this;
    }

    /**
     * Un campo: sus validaciones.
     */
    public Map<String, Object> getValidation() {
        return validation;
    }

    public SupplierPortalRequirement setValidation(Map<String, Object> validation) {
        this.validation = validation;
        return this;
    }

    /**
     * Obligatorio.
     */
    public Boolean getRequired() {
        return required;
    }

    public SupplierPortalRequirement setRequired(Boolean required) {
        this.required = required;
        return this;
    }

    /**
     * A quién se le pide.
     * <p>
     * Valores: todos, morales, fisicas, repse.
     */
    public String getAppliesTo() {
        return appliesTo;
    }

    public SupplierPortalRequirement setAppliesTo(String appliesTo) {
        this.appliesTo = appliesTo;
        return this;
    }

    /**
     * Cada cuánto vence.
     * <p>
     * Valores: nunca, mensual, trimestral, anual, dias.
     */
    public String getRenewal() {
        return renewal;
    }

    public SupplierPortalRequirement setRenewal(String renewal) {
        this.renewal = renewal;
        return this;
    }

    /**
     * Con dias: cuántos.
     */
    public Long getRenewalDays() {
        return renewalDays;
    }

    public SupplierPortalRequirement setRenewalDays(Long renewalDays) {
        this.renewalDays = renewalDays;
        return this;
    }

    @JsonIgnore
    public SupplierPortalRequirement setRenewalDays(long renewalDays) {
        return setRenewalDays(Long.valueOf(renewalDays));
    }

    /**
     * Un documento: los archivos que acepta.
     */
    public List<String> getFormats() {
        return formats;
    }

    public SupplierPortalRequirement setFormats(List<String> formats) {
        this.formats = formats;
        return this;
    }
}
