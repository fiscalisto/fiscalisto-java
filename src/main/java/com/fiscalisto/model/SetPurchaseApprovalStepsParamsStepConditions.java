// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * SetPurchaseApprovalStepsParamsStepConditions: Listas de valores por condición: basta con uno de cada lista.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SetPurchaseApprovalStepsParamsStepConditions {
    /**
     * Categorías de sus productos, por ruta («Ferretería › Tornillos»), con sus subcategorías.
     */
    @JsonProperty("categories")
    private List<String> categories;

    /**
     * Productos (prd_…).
     */
    @JsonProperty("products")
    private List<String> products;

    /**
     * Proveedores, por RFC.
     */
    @JsonProperty("suppliers")
    private List<String> suppliers;

    /**
     * RFC de la empresa que compra.
     */
    @JsonProperty("rfcs")
    private List<String> rfcs;

    /**
     * Almacenes donde se recibe (whs_…).
     */
    @JsonProperty("warehouses")
    private List<String> warehouses;

    /**
     * Proyectos (prj_…).
     */
    @JsonProperty("projects")
    private List<String> projects;

    /**
     * Quién hizo la orden (mem_…).
     */
    @JsonProperty("members")
    private List<String> members;

    /**
     * Áreas del organigrama (sus id de GET /v1/org_chart).
     */
    @JsonProperty("areas")
    private List<String> areas;

    /**
     * Monedas (MXN, USD…).
     */
    @JsonProperty("currencies")
    private List<String> currencies;

    /**
     * Cómo se paga: contado, credito o anticipo.
     */
    @JsonProperty("payment")
    private List<String> payment;

    /**
     * Categorías de sus productos, por ruta («Ferretería › Tornillos»), con sus subcategorías.
     */
    public List<String> getCategories() {
        return categories;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setCategories(List<String> categories) {
        this.categories = categories;
        return this;
    }

    /**
     * Productos (prd_…).
     */
    public List<String> getProducts() {
        return products;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setProducts(List<String> products) {
        this.products = products;
        return this;
    }

    /**
     * Proveedores, por RFC.
     */
    public List<String> getSuppliers() {
        return suppliers;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setSuppliers(List<String> suppliers) {
        this.suppliers = suppliers;
        return this;
    }

    /**
     * RFC de la empresa que compra.
     */
    public List<String> getRfcs() {
        return rfcs;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setRfcs(List<String> rfcs) {
        this.rfcs = rfcs;
        return this;
    }

    /**
     * Almacenes donde se recibe (whs_…).
     */
    public List<String> getWarehouses() {
        return warehouses;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setWarehouses(List<String> warehouses) {
        this.warehouses = warehouses;
        return this;
    }

    /**
     * Proyectos (prj_…).
     */
    public List<String> getProjects() {
        return projects;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setProjects(List<String> projects) {
        this.projects = projects;
        return this;
    }

    /**
     * Quién hizo la orden (mem_…).
     */
    public List<String> getMembers() {
        return members;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setMembers(List<String> members) {
        this.members = members;
        return this;
    }

    /**
     * Áreas del organigrama (sus id de GET /v1/org_chart).
     */
    public List<String> getAreas() {
        return areas;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setAreas(List<String> areas) {
        this.areas = areas;
        return this;
    }

    /**
     * Monedas (MXN, USD…).
     */
    public List<String> getCurrencies() {
        return currencies;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setCurrencies(List<String> currencies) {
        this.currencies = currencies;
        return this;
    }

    /**
     * Cómo se paga: contado, credito o anticipo.
     */
    public List<String> getPayment() {
        return payment;
    }

    public SetPurchaseApprovalStepsParamsStepConditions setPayment(List<String> payment) {
        this.payment = payment;
        return this;
    }
}
