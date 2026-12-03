// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * ApprovalRequest: Una solicitud de aprobación de la app (Pendientes › Por aprobar): un miembro pidió timbrar una factura o cancelar una timbrada y espera a que alguien que puede la apruebe.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovalRequest {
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
     * invoice: timbrar una factura; cancellation: cancelar una factura timbrada.
     * <p>
     * Valores: invoice, cancellation.
     */
    @JsonProperty("type")
    private String type;

    /**
     * pending: espera aprobación; approved: se aprobó (la factura se timbró o la cancelación se mandó al SAT); rejected: se rechazó; withdrawn: se retiró (o el borrador cambió).
     * <p>
     * Valores: pending, approved, rejected, withdrawn.
     */
    @JsonProperty("status")
    private String status;

    /**
     * La factura (inv_…): el borrador por timbrar, o la timbrada que se pide cancelar.
     */
    @JsonProperty("invoice")
    private StringOr<Invoice> invoice;

    /**
     * Lo que se pide cancelar (type cancellation); null en una factura.
     */
    @JsonProperty("cancellation")
    private ApprovalRequestCancellation cancellation;

    /**
     * El cliente de la factura.
     */
    @JsonProperty("customer_name")
    private String customerName;

    /**
     * El monto en pesos, como se compara con el límite.
     */
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * La moneda de la factura por timbrar (MXN, USD…); null si no aplica o ya se resolvió.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * El primer concepto de la factura, o null.
     */
    @JsonProperty("description")
    private String description;

    /**
     * Quién la pidió (su nombre o correo); null si la pidió una factura recurrente o ya se resolvió.
     */
    @JsonProperty("requested_by")
    private String requestedBy;

    /**
     * Cuándo se pidió.
     */
    @JsonProperty("requested_at")
    private String requestedAt;

    /**
     * Cuándo se aprobó, rechazó o retiró, o null.
     */
    @JsonProperty("decided_at")
    private String decidedAt;

    /**
     * El comentario del rechazo, o null.
     */
    @JsonProperty("comment")
    private String comment;

    /**
     * true si esta llave puede aprobar o rechazar el paso que espera: con pasos de aprobación, solo un paso que no nombra a nadie; uno con personas lo aprueban ellas en la app.
     */
    @JsonProperty("can_approve")
    private Boolean canApprove;

    /**
     * Sus pasos de aprobación (Aprobaciones › Pasos), si tiene; null si no.
     */
    @JsonProperty("steps")
    private ApprovalRequestSteps steps;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public ApprovalRequest setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public ApprovalRequest setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public ApprovalRequest setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public ApprovalRequest setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ApprovalRequest setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public ApprovalRequest setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * invoice: timbrar una factura; cancellation: cancelar una factura timbrada.
     * <p>
     * Valores: invoice, cancellation.
     */
    public String getType() {
        return type;
    }

    public ApprovalRequest setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * pending: espera aprobación; approved: se aprobó (la factura se timbró o la cancelación se mandó al SAT); rejected: se rechazó; withdrawn: se retiró (o el borrador cambió).
     * <p>
     * Valores: pending, approved, rejected, withdrawn.
     */
    public String getStatus() {
        return status;
    }

    public ApprovalRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * La factura (inv_…): el borrador por timbrar, o la timbrada que se pide cancelar.
     */
    public StringOr<Invoice> getInvoice() {
        return invoice;
    }

    public ApprovalRequest setInvoice(StringOr<Invoice> invoice) {
        this.invoice = invoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public ApprovalRequest setInvoice(String id) {
        return setInvoice(StringOr.<Invoice>id(id));
    }

    @JsonIgnore
    public ApprovalRequest setInvoice(Invoice invoice) {
        return setInvoice(StringOr.of(invoice));
    }

    /**
     * Lo que se pide cancelar (type cancellation); null en una factura.
     */
    public ApprovalRequestCancellation getCancellation() {
        return cancellation;
    }

    public ApprovalRequest setCancellation(ApprovalRequestCancellation cancellation) {
        this.cancellation = cancellation;
        return this;
    }

    /**
     * El cliente de la factura.
     */
    public String getCustomerName() {
        return customerName;
    }

    public ApprovalRequest setCustomerName(String customerName) {
        this.customerName = customerName;
        return this;
    }

    /**
     * El monto en pesos, como se compara con el límite.
     */
    public BigDecimal getAmount() {
        return amount;
    }

    public ApprovalRequest setAmount(BigDecimal amount) {
        this.amount = amount;
        return this;
    }

    @JsonIgnore
    public ApprovalRequest setAmount(double amount) {
        return setAmount(BigDecimal.valueOf(amount));
    }

    /**
     * La moneda de la factura por timbrar (MXN, USD…); null si no aplica o ya se resolvió.
     */
    public String getCurrency() {
        return currency;
    }

    public ApprovalRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * El primer concepto de la factura, o null.
     */
    public String getDescription() {
        return description;
    }

    public ApprovalRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    /**
     * Quién la pidió (su nombre o correo); null si la pidió una factura recurrente o ya se resolvió.
     */
    public String getRequestedBy() {
        return requestedBy;
    }

    public ApprovalRequest setRequestedBy(String requestedBy) {
        this.requestedBy = requestedBy;
        return this;
    }

    /**
     * Cuándo se pidió.
     */
    public String getRequestedAt() {
        return requestedAt;
    }

    public ApprovalRequest setRequestedAt(String requestedAt) {
        this.requestedAt = requestedAt;
        return this;
    }

    /**
     * Cuándo se aprobó, rechazó o retiró, o null.
     */
    public String getDecidedAt() {
        return decidedAt;
    }

    public ApprovalRequest setDecidedAt(String decidedAt) {
        this.decidedAt = decidedAt;
        return this;
    }

    /**
     * El comentario del rechazo, o null.
     */
    public String getComment() {
        return comment;
    }

    public ApprovalRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }

    /**
     * true si esta llave puede aprobar o rechazar el paso que espera: con pasos de aprobación, solo un paso que no nombra a nadie; uno con personas lo aprueban ellas en la app.
     */
    public Boolean getCanApprove() {
        return canApprove;
    }

    public ApprovalRequest setCanApprove(Boolean canApprove) {
        this.canApprove = canApprove;
        return this;
    }

    /**
     * Sus pasos de aprobación (Aprobaciones › Pasos), si tiene; null si no.
     */
    public ApprovalRequestSteps getSteps() {
        return steps;
    }

    public ApprovalRequest setSteps(ApprovalRequestSteps steps) {
        this.steps = steps;
        return this;
    }
}
