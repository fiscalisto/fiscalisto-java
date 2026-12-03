// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * PurchaseApprovalStepsStepConditions: Condiciones «es»: basta un valor de cada lista.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseApprovalStepsStepConditions {
    /**
     * Categorías, por ruta.
     */
    @JsonProperty("categories")
    private List<String> categories;

    /**
     * Productos (prd_…).
     */
    @JsonProperty("products")
    private List<StringOr<Product>> products;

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
     * Almacenes (whs_…).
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
     * Áreas del organigrama.
     */
    @JsonProperty("areas")
    private List<String> areas;

    /**
     * Monedas.
     */
    @JsonProperty("currencies")
    private List<String> currencies;

    /**
     * Cómo se paga: contado, credito o anticipo.
     */
    @JsonProperty("payment")
    private List<String> payment;

    /**
     * Categorías, por ruta.
     */
    public List<String> getCategories() {
        return categories;
    }

    public PurchaseApprovalStepsStepConditions setCategories(List<String> categories) {
        this.categories = categories;
        return this;
    }

    /**
     * Productos (prd_…).
     */
    public List<StringOr<Product>> getProducts() {
        return products;
    }

    public PurchaseApprovalStepsStepConditions setProducts(List<StringOr<Product>> products) {
        this.products = products;
        return this;
    }

    /**
     * Proveedores, por RFC.
     */
    public List<String> getSuppliers() {
        return suppliers;
    }

    public PurchaseApprovalStepsStepConditions setSuppliers(List<String> suppliers) {
        this.suppliers = suppliers;
        return this;
    }

    /**
     * RFC de la empresa que compra.
     */
    public List<String> getRfcs() {
        return rfcs;
    }

    public PurchaseApprovalStepsStepConditions setRfcs(List<String> rfcs) {
        this.rfcs = rfcs;
        return this;
    }

    /**
     * Almacenes (whs_…).
     */
    public List<String> getWarehouses() {
        return warehouses;
    }

    public PurchaseApprovalStepsStepConditions setWarehouses(List<String> warehouses) {
        this.warehouses = warehouses;
        return this;
    }

    /**
     * Proyectos (prj_…).
     */
    public List<String> getProjects() {
        return projects;
    }

    public PurchaseApprovalStepsStepConditions setProjects(List<String> projects) {
        this.projects = projects;
        return this;
    }

    /**
     * Quién hizo la orden (mem_…).
     */
    public List<String> getMembers() {
        return members;
    }

    public PurchaseApprovalStepsStepConditions setMembers(List<String> members) {
        this.members = members;
        return this;
    }

    /**
     * Áreas del organigrama.
     */
    public List<String> getAreas() {
        return areas;
    }

    public PurchaseApprovalStepsStepConditions setAreas(List<String> areas) {
        this.areas = areas;
        return this;
    }

    /**
     * Monedas.
     */
    public List<String> getCurrencies() {
        return currencies;
    }

    public PurchaseApprovalStepsStepConditions setCurrencies(List<String> currencies) {
        this.currencies = currencies;
        return this;
    }

    /**
     * Cómo se paga: contado, credito o anticipo.
     */
    public List<String> getPayment() {
        return payment;
    }

    public PurchaseApprovalStepsStepConditions setPayment(List<String> payment) {
        this.payment = payment;
        return this;
    }
}
