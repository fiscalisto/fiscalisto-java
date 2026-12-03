// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

/**
 * PurchaseProject: Un proyecto de compras (Compras › Proyectos): lo que se compra para un trabajo. Es de toda la empresa.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseProject {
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
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Para quién es.
     */
    @JsonProperty("client")
    private String client;

    /**
     * Su color en la app.
     * <p>
     * Valores: blue, green, yellow, red, gray.
     */
    @JsonProperty("color")
    private String color;

    /**
     * active, done o canceled.
     * <p>
     * Valores: active, done, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Su presupuesto, sin impuestos. null también si quien creó la llave no ve costos (inventario:costos).
     */
    @JsonProperty("budget")
    private BigDecimal budget;

    /**
     * Cuándo empieza.
     */
    @JsonProperty("starts_on")
    private String startsOn;

    /**
     * Cuándo termina.
     */
    @JsonProperty("ends_on")
    private String endsOn;

    /**
     * Su nota.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo pedido para él en órdenes enviadas de este emisor, sin impuestos. null sin inventario:costos.
     */
    @JsonProperty("ordered")
    private BigDecimal ordered;

    /**
     * Lo que está en órdenes en borrador. null sin inventario:costos.
     */
    @JsonProperty("draft")
    private BigDecimal draft;

    /**
     * Lo recibido. null sin inventario:costos.
     */
    @JsonProperty("received")
    private BigDecimal received;

    /**
     * Cuántas órdenes de este emisor tienen algo suyo.
     */
    @JsonProperty("purchase_orders")
    private Long purchaseOrders;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public PurchaseProject setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public PurchaseProject setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public PurchaseProject setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public PurchaseProject setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Para quién es.
     */
    public String getClient() {
        return client;
    }

    public PurchaseProject setClient(String client) {
        this.client = client;
        return this;
    }

    /**
     * Su color en la app.
     * <p>
     * Valores: blue, green, yellow, red, gray.
     */
    public String getColor() {
        return color;
    }

    public PurchaseProject setColor(String color) {
        this.color = color;
        return this;
    }

    /**
     * active, done o canceled.
     * <p>
     * Valores: active, done, canceled.
     */
    public String getStatus() {
        return status;
    }

    public PurchaseProject setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Su presupuesto, sin impuestos. null también si quien creó la llave no ve costos (inventario:costos).
     */
    public BigDecimal getBudget() {
        return budget;
    }

    public PurchaseProject setBudget(BigDecimal budget) {
        this.budget = budget;
        return this;
    }

    @JsonIgnore
    public PurchaseProject setBudget(double budget) {
        return setBudget(BigDecimal.valueOf(budget));
    }

    /**
     * Cuándo empieza.
     */
    public String getStartsOn() {
        return startsOn;
    }

    public PurchaseProject setStartsOn(String startsOn) {
        this.startsOn = startsOn;
        return this;
    }

    /**
     * Cuándo termina.
     */
    public String getEndsOn() {
        return endsOn;
    }

    public PurchaseProject setEndsOn(String endsOn) {
        this.endsOn = endsOn;
        return this;
    }

    /**
     * Su nota.
     */
    public String getNote() {
        return note;
    }

    public PurchaseProject setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo pedido para él en órdenes enviadas de este emisor, sin impuestos. null sin inventario:costos.
     */
    public BigDecimal getOrdered() {
        return ordered;
    }

    public PurchaseProject setOrdered(BigDecimal ordered) {
        this.ordered = ordered;
        return this;
    }

    @JsonIgnore
    public PurchaseProject setOrdered(double ordered) {
        return setOrdered(BigDecimal.valueOf(ordered));
    }

    /**
     * Lo que está en órdenes en borrador. null sin inventario:costos.
     */
    public BigDecimal getDraft() {
        return draft;
    }

    public PurchaseProject setDraft(BigDecimal draft) {
        this.draft = draft;
        return this;
    }

    @JsonIgnore
    public PurchaseProject setDraft(double draft) {
        return setDraft(BigDecimal.valueOf(draft));
    }

    /**
     * Lo recibido. null sin inventario:costos.
     */
    public BigDecimal getReceived() {
        return received;
    }

    public PurchaseProject setReceived(BigDecimal received) {
        this.received = received;
        return this;
    }

    @JsonIgnore
    public PurchaseProject setReceived(double received) {
        return setReceived(BigDecimal.valueOf(received));
    }

    /**
     * Cuántas órdenes de este emisor tienen algo suyo.
     */
    public Long getPurchaseOrders() {
        return purchaseOrders;
    }

    public PurchaseProject setPurchaseOrders(Long purchaseOrders) {
        this.purchaseOrders = purchaseOrders;
        return this;
    }

    @JsonIgnore
    public PurchaseProject setPurchaseOrders(long purchaseOrders) {
        return setPurchaseOrders(Long.valueOf(purchaseOrders));
    }
}
