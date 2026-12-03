// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * PurchaseApprovalStepsStep: PurchaseApprovalStepsStep.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseApprovalStepsStep {
    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Desde este total (MXN, con IVA).
     */
    @JsonProperty("min_amount")
    private BigDecimal minAmount;

    /**
     * Hasta este total.
     */
    @JsonProperty("max_amount")
    private BigDecimal maxAmount;

    /**
     * Condiciones «es»: basta un valor de cada lista.
     */
    @JsonProperty("conditions")
    private PurchaseApprovalStepsStepConditions conditions;

    /**
     * Condiciones «no es».
     */
    @JsonProperty("exclude")
    private PurchaseApprovalStepsStepExclude exclude;

    /**
     * Solo si subió un precio.
     */
    @JsonProperty("price_rise")
    private Boolean priceRise;

    /**
     * Solo a un proveedor del extranjero.
     */
    @JsonProperty("foreign_supplier")
    private Boolean foreignSupplier;

    /**
     * Solo la primera orden a un proveedor.
     */
    @JsonProperty("new_supplier")
    private Boolean newSupplier;

    /**
     * Grupos de condiciones.
     */
    @JsonProperty("groups")
    private List<PurchaseApprovalStepsStepGroup> groups;

    /**
     * all: todas sus condiciones; any: basta una.
     * <p>
     * Valores: all, any.
     */
    @JsonProperty("match")
    private String match;

    /**
     * Quién aprueba: members, roles, manager (el jefe en el organigrama) o anyone.
     * <p>
     * Valores: members, roles, manager, anyone.
     */
    @JsonProperty("approvers")
    private String approvers;

    /**
     * Con members: las personas (mem_…).
     */
    @JsonProperty("members")
    private List<String> members;

    /**
     * Con roles: los roles.
     */
    @JsonProperty("roles")
    private List<String> roles;

    /**
     * Con manager: cuántos jefes hacia arriba.
     */
    @JsonProperty("levels")
    private Long levels;

    /**
     * any: basta una persona; all: todas.
     * <p>
     * Valores: any, all.
     */
    @JsonProperty("mode")
    private String mode;

    /**
     * Recordar tras estos días.
     */
    @JsonProperty("remind_after_days")
    private Long remindAfterDays;

    /**
     * Escalar tras estos días.
     */
    @JsonProperty("escalate_after_days")
    private Long escalateAfterDays;

    /**
     * A quién se escala (mem_…).
     */
    @JsonProperty("escalate_to")
    private List<String> escalateTo;

    /**
     * Espera junto con el paso anterior.
     */
    @JsonProperty("parallel")
    private Boolean parallel;

    /**
     * Se aprueba sola cuando cumple sus condiciones.
     */
    @JsonProperty("auto")
    private Boolean auto;

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public PurchaseApprovalStepsStep setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Desde este total (MXN, con IVA).
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public PurchaseApprovalStepsStep setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStep setMinAmount(double minAmount) {
        return setMinAmount(BigDecimal.valueOf(minAmount));
    }

    /**
     * Hasta este total.
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public PurchaseApprovalStepsStep setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStep setMaxAmount(double maxAmount) {
        return setMaxAmount(BigDecimal.valueOf(maxAmount));
    }

    /**
     * Condiciones «es»: basta un valor de cada lista.
     */
    public PurchaseApprovalStepsStepConditions getConditions() {
        return conditions;
    }

    public PurchaseApprovalStepsStep setConditions(PurchaseApprovalStepsStepConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    /**
     * Condiciones «no es».
     */
    public PurchaseApprovalStepsStepExclude getExclude() {
        return exclude;
    }

    public PurchaseApprovalStepsStep setExclude(PurchaseApprovalStepsStepExclude exclude) {
        this.exclude = exclude;
        return this;
    }

    /**
     * Solo si subió un precio.
     */
    public Boolean getPriceRise() {
        return priceRise;
    }

    public PurchaseApprovalStepsStep setPriceRise(Boolean priceRise) {
        this.priceRise = priceRise;
        return this;
    }

    /**
     * Solo a un proveedor del extranjero.
     */
    public Boolean getForeignSupplier() {
        return foreignSupplier;
    }

    public PurchaseApprovalStepsStep setForeignSupplier(Boolean foreignSupplier) {
        this.foreignSupplier = foreignSupplier;
        return this;
    }

    /**
     * Solo la primera orden a un proveedor.
     */
    public Boolean getNewSupplier() {
        return newSupplier;
    }

    public PurchaseApprovalStepsStep setNewSupplier(Boolean newSupplier) {
        this.newSupplier = newSupplier;
        return this;
    }

    /**
     * Grupos de condiciones.
     */
    public List<PurchaseApprovalStepsStepGroup> getGroups() {
        return groups;
    }

    public PurchaseApprovalStepsStep setGroups(List<PurchaseApprovalStepsStepGroup> groups) {
        this.groups = groups;
        return this;
    }

    /**
     * all: todas sus condiciones; any: basta una.
     * <p>
     * Valores: all, any.
     */
    public String getMatch() {
        return match;
    }

    public PurchaseApprovalStepsStep setMatch(String match) {
        this.match = match;
        return this;
    }

    /**
     * Quién aprueba: members, roles, manager (el jefe en el organigrama) o anyone.
     * <p>
     * Valores: members, roles, manager, anyone.
     */
    public String getApprovers() {
        return approvers;
    }

    public PurchaseApprovalStepsStep setApprovers(String approvers) {
        this.approvers = approvers;
        return this;
    }

    /**
     * Con members: las personas (mem_…).
     */
    public List<String> getMembers() {
        return members;
    }

    public PurchaseApprovalStepsStep setMembers(List<String> members) {
        this.members = members;
        return this;
    }

    /**
     * Con roles: los roles.
     */
    public List<String> getRoles() {
        return roles;
    }

    public PurchaseApprovalStepsStep setRoles(List<String> roles) {
        this.roles = roles;
        return this;
    }

    /**
     * Con manager: cuántos jefes hacia arriba.
     */
    public Long getLevels() {
        return levels;
    }

    public PurchaseApprovalStepsStep setLevels(Long levels) {
        this.levels = levels;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStep setLevels(long levels) {
        return setLevels(Long.valueOf(levels));
    }

    /**
     * any: basta una persona; all: todas.
     * <p>
     * Valores: any, all.
     */
    public String getMode() {
        return mode;
    }

    public PurchaseApprovalStepsStep setMode(String mode) {
        this.mode = mode;
        return this;
    }

    /**
     * Recordar tras estos días.
     */
    public Long getRemindAfterDays() {
        return remindAfterDays;
    }

    public PurchaseApprovalStepsStep setRemindAfterDays(Long remindAfterDays) {
        this.remindAfterDays = remindAfterDays;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStep setRemindAfterDays(long remindAfterDays) {
        return setRemindAfterDays(Long.valueOf(remindAfterDays));
    }

    /**
     * Escalar tras estos días.
     */
    public Long getEscalateAfterDays() {
        return escalateAfterDays;
    }

    public PurchaseApprovalStepsStep setEscalateAfterDays(Long escalateAfterDays) {
        this.escalateAfterDays = escalateAfterDays;
        return this;
    }

    @JsonIgnore
    public PurchaseApprovalStepsStep setEscalateAfterDays(long escalateAfterDays) {
        return setEscalateAfterDays(Long.valueOf(escalateAfterDays));
    }

    /**
     * A quién se escala (mem_…).
     */
    public List<String> getEscalateTo() {
        return escalateTo;
    }

    public PurchaseApprovalStepsStep setEscalateTo(List<String> escalateTo) {
        this.escalateTo = escalateTo;
        return this;
    }

    /**
     * Espera junto con el paso anterior.
     */
    public Boolean getParallel() {
        return parallel;
    }

    public PurchaseApprovalStepsStep setParallel(Boolean parallel) {
        this.parallel = parallel;
        return this;
    }

    /**
     * Se aprueba sola cuando cumple sus condiciones.
     */
    public Boolean getAuto() {
        return auto;
    }

    public PurchaseApprovalStepsStep setAuto(Boolean auto) {
        this.auto = auto;
        return this;
    }
}
