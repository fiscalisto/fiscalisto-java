// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

/**
 * SetPurchaseApprovalStepsParamsStep: SetPurchaseApprovalStepsParamsStep.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseApprovalStepsParamsStep {
    /**
     * Su nombre: «Dirección», «Finanzas».
     * <p>
     * Obligatorio.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Desde este total (en pesos, con IVA).
     */
    @JsonProperty("min_amount")
    private BigDecimal minAmount;

    /**
     * Hasta este total. Con min_amount, un rango.
     */
    @JsonProperty("max_amount")
    private BigDecimal maxAmount;

    /**
     * Listas de valores por condición: basta con uno de cada lista.
     */
    @JsonProperty("conditions")
    private SetPurchaseApprovalStepsParamsStepConditions conditions;

    /**
     * Condiciones que no deben cumplirse («no es»): p. ej. proveedores que no son.
     */
    @JsonProperty("exclude")
    private SetPurchaseApprovalStepsParamsStepExclude exclude;

    /**
     * Solo si un precio subió contra lo último que cobró el proveedor.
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
     * Grupos de condiciones: cada uno cuenta como una condición.
     */
    @JsonProperty("groups")
    private List<SetPurchaseApprovalStepsParamsStepGroup> groups;

    /**
     * all (por omisión): deben cumplirse todas sus condiciones; any: basta una.
     * <p>
     * Valores: all, any.
     */
    @JsonProperty("match")
    private String match;

    /**
     * Quién aprueba: members (las personas de members), roles (quien tenga uno de roles), manager (el jefe de quien la hace en el organigrama) o anyone (quien pueda aprobar órdenes de otros).
     * <p>
     * Valores: members, roles, manager, anyone.
     * <p>
     * Obligatorio.
     */
    @JsonProperty("approvers")
    private String approvers;

    /**
     * Con members: las personas (mem_…).
     */
    @JsonProperty("members")
    private List<String> members;

    /**
     * Con roles: los roles (su id de GET /v1/roles).
     */
    @JsonProperty("roles")
    private List<String> roles;

    /**
     * Con manager: cuántos jefes hacia arriba (por omisión 1).
     */
    @JsonProperty("levels")
    private Long levels;

    /**
     * any (por omisión): basta una persona; all: todas.
     * <p>
     * Valores: any, all.
     */
    @JsonProperty("mode")
    private String mode;

    /**
     * Recordarles tras estos días sin decidir.
     */
    @JsonProperty("remind_after_days")
    private Long remindAfterDays;

    /**
     * Escalar tras estos días a escalate_to.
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
     * Se aprueba sola: las órdenes que cumplen sus condiciones no esperan a nadie (necesita una condición).
     */
    @JsonProperty("auto")
    private Boolean auto;

    /**
     * Su nombre: «Dirección», «Finanzas».
     * <p>
     * Obligatorio.
     */
    public String getName() {
        return name;
    }

    public SetPurchaseApprovalStepsParamsStep setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Desde este total (en pesos, con IVA).
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public SetPurchaseApprovalStepsParamsStep setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStep setMinAmount(double minAmount) {
        return setMinAmount(BigDecimal.valueOf(minAmount));
    }

    /**
     * Hasta este total. Con min_amount, un rango.
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public SetPurchaseApprovalStepsParamsStep setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStep setMaxAmount(double maxAmount) {
        return setMaxAmount(BigDecimal.valueOf(maxAmount));
    }

    /**
     * Listas de valores por condición: basta con uno de cada lista.
     */
    public SetPurchaseApprovalStepsParamsStepConditions getConditions() {
        return conditions;
    }

    public SetPurchaseApprovalStepsParamsStep setConditions(SetPurchaseApprovalStepsParamsStepConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    /**
     * Condiciones que no deben cumplirse («no es»): p. ej. proveedores que no son.
     */
    public SetPurchaseApprovalStepsParamsStepExclude getExclude() {
        return exclude;
    }

    public SetPurchaseApprovalStepsParamsStep setExclude(SetPurchaseApprovalStepsParamsStepExclude exclude) {
        this.exclude = exclude;
        return this;
    }

    /**
     * Solo si un precio subió contra lo último que cobró el proveedor.
     */
    public Boolean getPriceRise() {
        return priceRise;
    }

    public SetPurchaseApprovalStepsParamsStep setPriceRise(Boolean priceRise) {
        this.priceRise = priceRise;
        return this;
    }

    /**
     * Solo a un proveedor del extranjero.
     */
    public Boolean getForeignSupplier() {
        return foreignSupplier;
    }

    public SetPurchaseApprovalStepsParamsStep setForeignSupplier(Boolean foreignSupplier) {
        this.foreignSupplier = foreignSupplier;
        return this;
    }

    /**
     * Solo la primera orden a un proveedor.
     */
    public Boolean getNewSupplier() {
        return newSupplier;
    }

    public SetPurchaseApprovalStepsParamsStep setNewSupplier(Boolean newSupplier) {
        this.newSupplier = newSupplier;
        return this;
    }

    /**
     * Grupos de condiciones: cada uno cuenta como una condición.
     */
    public List<SetPurchaseApprovalStepsParamsStepGroup> getGroups() {
        return groups;
    }

    public SetPurchaseApprovalStepsParamsStep setGroups(List<SetPurchaseApprovalStepsParamsStepGroup> groups) {
        this.groups = groups;
        return this;
    }

    /**
     * all (por omisión): deben cumplirse todas sus condiciones; any: basta una.
     * <p>
     * Valores: all, any.
     */
    public String getMatch() {
        return match;
    }

    public SetPurchaseApprovalStepsParamsStep setMatch(String match) {
        this.match = match;
        return this;
    }

    /**
     * Quién aprueba: members (las personas de members), roles (quien tenga uno de roles), manager (el jefe de quien la hace en el organigrama) o anyone (quien pueda aprobar órdenes de otros).
     * <p>
     * Valores: members, roles, manager, anyone.
     * <p>
     * Obligatorio.
     */
    public String getApprovers() {
        return approvers;
    }

    public SetPurchaseApprovalStepsParamsStep setApprovers(String approvers) {
        this.approvers = approvers;
        return this;
    }

    /**
     * Con members: las personas (mem_…).
     */
    public List<String> getMembers() {
        return members;
    }

    public SetPurchaseApprovalStepsParamsStep setMembers(List<String> members) {
        this.members = members;
        return this;
    }

    /**
     * Con roles: los roles (su id de GET /v1/roles).
     */
    public List<String> getRoles() {
        return roles;
    }

    public SetPurchaseApprovalStepsParamsStep setRoles(List<String> roles) {
        this.roles = roles;
        return this;
    }

    /**
     * Con manager: cuántos jefes hacia arriba (por omisión 1).
     */
    public Long getLevels() {
        return levels;
    }

    public SetPurchaseApprovalStepsParamsStep setLevels(Long levels) {
        this.levels = levels;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStep setLevels(long levels) {
        return setLevels(Long.valueOf(levels));
    }

    /**
     * any (por omisión): basta una persona; all: todas.
     * <p>
     * Valores: any, all.
     */
    public String getMode() {
        return mode;
    }

    public SetPurchaseApprovalStepsParamsStep setMode(String mode) {
        this.mode = mode;
        return this;
    }

    /**
     * Recordarles tras estos días sin decidir.
     */
    public Long getRemindAfterDays() {
        return remindAfterDays;
    }

    public SetPurchaseApprovalStepsParamsStep setRemindAfterDays(Long remindAfterDays) {
        this.remindAfterDays = remindAfterDays;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStep setRemindAfterDays(long remindAfterDays) {
        return setRemindAfterDays(Long.valueOf(remindAfterDays));
    }

    /**
     * Escalar tras estos días a escalate_to.
     */
    public Long getEscalateAfterDays() {
        return escalateAfterDays;
    }

    public SetPurchaseApprovalStepsParamsStep setEscalateAfterDays(Long escalateAfterDays) {
        this.escalateAfterDays = escalateAfterDays;
        return this;
    }

    @JsonIgnore
    public SetPurchaseApprovalStepsParamsStep setEscalateAfterDays(long escalateAfterDays) {
        return setEscalateAfterDays(Long.valueOf(escalateAfterDays));
    }

    /**
     * A quién se escala (mem_…).
     */
    public List<String> getEscalateTo() {
        return escalateTo;
    }

    public SetPurchaseApprovalStepsParamsStep setEscalateTo(List<String> escalateTo) {
        this.escalateTo = escalateTo;
        return this;
    }

    /**
     * Espera junto con el paso anterior.
     */
    public Boolean getParallel() {
        return parallel;
    }

    public SetPurchaseApprovalStepsParamsStep setParallel(Boolean parallel) {
        this.parallel = parallel;
        return this;
    }

    /**
     * Se aprueba sola: las órdenes que cumplen sus condiciones no esperan a nadie (necesita una condición).
     */
    public Boolean getAuto() {
        return auto;
    }

    public SetPurchaseApprovalStepsParamsStep setAuto(Boolean auto) {
        this.auto = auto;
        return this;
    }
}
