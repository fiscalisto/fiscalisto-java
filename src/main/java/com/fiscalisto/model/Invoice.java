// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Invoice: Un CFDI 4.0 emitido: factura de ingreso o global, traslado, nota de crédito (E), complemento de pago (P) o recibo de nómina (N).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Invoice {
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
     * La sucursal (brn_…) desde donde se timbró, o null (el domicilio fiscal del emisor). Sus pagos y notas de crédito la siguen.
     */
    @JsonProperty("branch")
    private String branch;

    /**
     * Su centro de costo (ccn_…), o null. El que mandó al crearla, o el que le puso o cambió después con POST /v1/invoices/{id}.
     */
    @JsonProperty("cost_center")
    private String costCenter;

    /**
     * Tipo de comprobante (TipoDeComprobante): I ingreso, E egreso, P pago, T traslado, N nómina.
     * <p>
     * Valores: I, E, P, T, N.
     */
    @JsonProperty("type")
    private String type;

    /**
     * draft: un borrador, sin timbrar (POST /v1/invoices con draft: true, o hecho en Fiscalisto): se cambia con POST /v1/invoices/{id}, se timbra con POST /v1/invoices/{id}/stamp y se borra con DELETE /v1/invoices/{id}. processing: el PAC no ha contestado (se resuelve sola; escuche invoice.stamped). valid: timbrada. pending: timbrada, sin el UUID aún (se resuelve sola, como processing). Una cancelación en espera del cliente no cambia status: sigue valid, con cancellation.status pending. rejected: el SAT o el PAC no la aceptaron (ver error). canceled: cancelada.
     * <p>
     * Valores: draft, processing, pending, valid, rejected, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Folio fiscal que asigna el SAT (UUID del Timbre Fiscal Digital), en mayúsculas.
     */
    @JsonProperty("uuid")
    private String uuid;

    /**
     * La serie (Serie) con que se timbró, o null.
     */
    @JsonProperty("series")
    private String series;

    /**
     * Folio interno. En una rechazada es el que se intentó: no se gasta, y el siguiente CFDI de la serie lo usa.
     */
    @JsonProperty("folio")
    private String folio;

    /**
     * Fecha de emisión (Fecha), hora de la Ciudad de México.
     */
    @JsonProperty("date")
    private String date;

    /**
     * El cliente (Receptor) como quedó en el CFDI: RFC, nombre, régimen fiscal y código postal (y foreign si es extranjero).
     */
    @JsonProperty("customer")
    private InvoiceCustomer customer;

    /**
     * Uso del CFDI (UsoCFDI), clave de c_UsoCFDI. Por omisión G03, o S01 con régimen 616.
     */
    @JsonProperty("use")
    private String use;

    /**
     * Forma de pago (FormaPago), clave de c_FormaPago: 01 efectivo, 03 transferencia, 04 tarjeta de crédito, 28 débito, 99 por definir… Obligatoria con PUE; con PPD es 99.
     */
    @JsonProperty("payment_form")
    private String paymentForm;

    /**
     * Método de pago (MetodoPago): PUE (una sola exhibición, por omisión) o PPD (en parcialidades o diferido, se cobra con complementos de pago).
     */
    @JsonProperty("payment_method")
    private String paymentMethod;

    /**
     * Condiciones de pago (CondicionesDePago), hasta 1,000 caracteres sin «|»: «Crédito a 30 días», «50 % anticipo». Van en el XML y en el PDF; solo en ingresos y egresos. No cambian cuándo vence (due_date).
     */
    @JsonProperty("payment_terms")
    private String paymentTerms;

    /**
     * Nota para el cliente: sale en el PDF, no en el XML. Se cambia después de timbrar con POST /v1/invoices/{id} (el XML no cambia; el siguiente PDF ya la lleva).
     */
    @JsonProperty("notes")
    private String notes;

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * Tipo de cambio a pesos (TipoCambio). Obligatorio si la moneda no es MXN; use el del DOF del día anterior.
     */
    @JsonProperty("exchange_rate")
    private BigDecimal exchangeRate;

    /**
     * Conceptos (Conceptos), al menos uno.
     */
    @JsonProperty("items")
    private List<InvoiceItem> items;

    /**
     * Suma de los importes antes de impuestos y descuentos (SubTotal).
     */
    @JsonProperty("subtotal")
    private BigDecimal subtotal;

    /**
     * Descuento (Descuento).
     */
    @JsonProperty("discount")
    private BigDecimal discount;

    /**
     * Los impuestos del comprobante sumados por tipo: IVA e IEPS trasladados, IVA e ISR retenidos e impuestos locales; null en un complemento de pago.
     */
    @JsonProperty("taxes")
    private InvoiceTaxes taxes;

    /**
     * Total en la moneda del comprobante (Total).
     */
    @JsonProperty("total")
    private BigDecimal total;

    /**
     * Si ya se cobró (Cuentas por cobrar): paid, partial (complementos de pago o notas de crédito por una parte) o unpaid. Una PUE está paid, salvo con paid_later hasta POST /v1/invoices/{id}/mark_paid. null si no es de ingreso o no está vigente.
     * <p>
     * Valores: paid, partial, unpaid.
     */
    @JsonProperty("payment_status")
    private String paymentStatus;

    /**
     * Lo que falta por cobrar, en su moneda, o null.
     */
    @JsonProperty("amount_due")
    private BigDecimal amountDue;

    /**
     * Lo cobrado: complementos de pago y notas de crédito vigentes, o todo si es PUE pagada. null si no aplica.
     */
    @JsonProperty("amount_paid")
    private BigDecimal amountPaid;

    /**
     * Una PUE que estuvo por cobrar (paid_later o mark_unpaid): el día en que el cliente pagó (AAAA-MM-DD), el que dijo POST /v1/invoices/{id}/mark_paid o el del depósito conciliado con ella. null si no hay fecha de pago registrada (una PUE pagada al timbrarse), si no se ha pagado o si es PPD (sus pagos están en sus complementos).
     */
    @JsonProperty("paid_on")
    private String paidOn;

    /**
     * Mientras falta cobrarla (unpaid o partial): el día en que vence (AAAA-MM-DD): el que se le dio al crearla (due_date, solo PPD) o su fecha más los días de crédito de la ficha del cliente (o de su grupo de clientes) o, sin ellos, los de la empresa (30 si no los cambió); una PUE con paid_later, el último día de su mes. Son los días que usan Cuentas por cobrar y los recordatorios de cobranza. En un borrador, el due_date que se le dio, o null. null si ya se pagó o no aplica.
     */
    @JsonProperty("due_date")
    private String dueDate;

    /**
     * CFDI relacionados (CfdiRelacionados): tipo de relación de c_TipoRelacion y los UUID.
     */
    @JsonProperty("related")
    private Map<String, Object> related;

    /**
     * Solo en un complemento de pago (type P).
     */
    @JsonProperty("payment")
    private InvoicePayment payment;

    /**
     * Solo en un recibo de nómina (type N).
     */
    @JsonProperty("payroll")
    private InvoicePayroll payroll;

    /**
     * Solo en una factura global.
     */
    @JsonProperty("global")
    private Map<String, Object> global;

    /**
     * La cancelación, si se pidió: estado, motivo, sustituto y cuándo.
     */
    @JsonProperty("cancellation")
    private InvoiceCancellation cancellation;

    /**
     * El envío por correo: a quién, con copia a quién y cuándo (null si no se ha enviado).
     */
    @JsonProperty("email")
    private InvoiceEmail email;

    /**
     * Por qué el SAT o el PAC no lo aceptaron: mensaje, código del SAT y texto original.
     */
    @JsonProperty("error")
    private InvoiceError error;

    /**
     * La factura recurrente (rin_…) que la timbró sola, o null si se timbró con una llamada.
     */
    @JsonProperty("recurring_invoice")
    private StringOr<RecurringInvoice> recurringInvoice;

    /**
     * Los tickets (`tkt_…`) que factura: el que su cliente facturó en la autofactura, el que su equipo facturó desde la página del ticket o los que asoció a ella. Vacío en las demás; los de una factura global están en GET /v1/tickets con `status=global`.
     */
    @JsonProperty("tickets")
    private List<StringOr<Ticket>> tickets;

    /**
     * Qué timbró la factura; `null` si se timbró fuera de Fiscalisto.
     */
    @JsonProperty("origin")
    private InvoiceOrigin origin;

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Sus propios datos: hasta 50 llaves de 40 caracteres con valores de texto de hasta 500. No van al CFDI; vuelven en el objeto y en los webhooks.
     */
    @JsonProperty("metadata")
    private Map<String, String> metadata;

    /**
     * Solo en un borrador (status draft).
     */
    @JsonProperty("draft")
    private InvoiceDraft draft;

    /**
     * Avisos sobre la factura (solo en la respuesta que la timbra o, con 202, la que la deja en proceso): se timbra como se mandó.
     */
    @JsonProperty("warnings")
    private List<String> warnings;

    /**
     * Por qué no se pudo mandar el correo; el comprobante sí se timbró.
     */
    @JsonProperty("email_error")
    private String emailError;

    /**
     * La factura que esta sustituyó y si quedó cancelada.
     */
    @JsonProperty("substitutes")
    private InvoiceSubstitutes substitutes;

    /**
     * La aplicación del anticipo: método, nota de aplicación y su estado.
     */
    @JsonProperty("advance_application")
    private InvoiceAdvanceApplication advanceApplication;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public Invoice setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public Invoice setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public Invoice setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public Invoice setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public Invoice setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public Invoice setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * La sucursal (brn_…) desde donde se timbró, o null (el domicilio fiscal del emisor). Sus pagos y notas de crédito la siguen.
     */
    public String getBranch() {
        return branch;
    }

    public Invoice setBranch(String branch) {
        this.branch = branch;
        return this;
    }

    /**
     * Su centro de costo (ccn_…), o null. El que mandó al crearla, o el que le puso o cambió después con POST /v1/invoices/{id}.
     */
    public String getCostCenter() {
        return costCenter;
    }

    public Invoice setCostCenter(String costCenter) {
        this.costCenter = costCenter;
        return this;
    }

    /**
     * Tipo de comprobante (TipoDeComprobante): I ingreso, E egreso, P pago, T traslado, N nómina.
     * <p>
     * Valores: I, E, P, T, N.
     */
    public String getType() {
        return type;
    }

    public Invoice setType(String type) {
        this.type = type;
        return this;
    }

    /**
     * draft: un borrador, sin timbrar (POST /v1/invoices con draft: true, o hecho en Fiscalisto): se cambia con POST /v1/invoices/{id}, se timbra con POST /v1/invoices/{id}/stamp y se borra con DELETE /v1/invoices/{id}. processing: el PAC no ha contestado (se resuelve sola; escuche invoice.stamped). valid: timbrada. pending: timbrada, sin el UUID aún (se resuelve sola, como processing). Una cancelación en espera del cliente no cambia status: sigue valid, con cancellation.status pending. rejected: el SAT o el PAC no la aceptaron (ver error). canceled: cancelada.
     * <p>
     * Valores: draft, processing, pending, valid, rejected, canceled.
     */
    public String getStatus() {
        return status;
    }

    public Invoice setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Folio fiscal que asigna el SAT (UUID del Timbre Fiscal Digital), en mayúsculas.
     */
    public String getUuid() {
        return uuid;
    }

    public Invoice setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    /**
     * La serie (Serie) con que se timbró, o null.
     */
    public String getSeries() {
        return series;
    }

    public Invoice setSeries(String series) {
        this.series = series;
        return this;
    }

    /**
     * Folio interno. En una rechazada es el que se intentó: no se gasta, y el siguiente CFDI de la serie lo usa.
     */
    public String getFolio() {
        return folio;
    }

    public Invoice setFolio(String folio) {
        this.folio = folio;
        return this;
    }

    /**
     * Fecha de emisión (Fecha), hora de la Ciudad de México.
     */
    public String getDate() {
        return date;
    }

    public Invoice setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * El cliente (Receptor) como quedó en el CFDI: RFC, nombre, régimen fiscal y código postal (y foreign si es extranjero).
     */
    public InvoiceCustomer getCustomer() {
        return customer;
    }

    public Invoice setCustomer(InvoiceCustomer customer) {
        this.customer = customer;
        return this;
    }

    /**
     * Uso del CFDI (UsoCFDI), clave de c_UsoCFDI. Por omisión G03, o S01 con régimen 616.
     */
    public String getUse() {
        return use;
    }

    public Invoice setUse(String use) {
        this.use = use;
        return this;
    }

    /**
     * Forma de pago (FormaPago), clave de c_FormaPago: 01 efectivo, 03 transferencia, 04 tarjeta de crédito, 28 débito, 99 por definir… Obligatoria con PUE; con PPD es 99.
     */
    public String getPaymentForm() {
        return paymentForm;
    }

    public Invoice setPaymentForm(String paymentForm) {
        this.paymentForm = paymentForm;
        return this;
    }

    /**
     * Método de pago (MetodoPago): PUE (una sola exhibición, por omisión) o PPD (en parcialidades o diferido, se cobra con complementos de pago).
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Invoice setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
    }

    /**
     * Condiciones de pago (CondicionesDePago), hasta 1,000 caracteres sin «|»: «Crédito a 30 días», «50 % anticipo». Van en el XML y en el PDF; solo en ingresos y egresos. No cambian cuándo vence (due_date).
     */
    public String getPaymentTerms() {
        return paymentTerms;
    }

    public Invoice setPaymentTerms(String paymentTerms) {
        this.paymentTerms = paymentTerms;
        return this;
    }

    /**
     * Nota para el cliente: sale en el PDF, no en el XML. Se cambia después de timbrar con POST /v1/invoices/{id} (el XML no cambia; el siguiente PDF ya la lleva).
     */
    public String getNotes() {
        return notes;
    }

    public Invoice setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    /**
     * Moneda, clave ISO 4217 de c_Moneda (MXN, USD, EUR…). Por omisión MXN.
     */
    public String getCurrency() {
        return currency;
    }

    public Invoice setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    /**
     * Tipo de cambio a pesos (TipoCambio). Obligatorio si la moneda no es MXN; use el del DOF del día anterior.
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public Invoice setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
        return this;
    }

    @JsonIgnore
    public Invoice setExchangeRate(double exchangeRate) {
        return setExchangeRate(BigDecimal.valueOf(exchangeRate));
    }

    /**
     * Conceptos (Conceptos), al menos uno.
     */
    public List<InvoiceItem> getItems() {
        return items;
    }

    public Invoice setItems(List<InvoiceItem> items) {
        this.items = items;
        return this;
    }

    /**
     * Suma de los importes antes de impuestos y descuentos (SubTotal).
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public Invoice setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
        return this;
    }

    @JsonIgnore
    public Invoice setSubtotal(double subtotal) {
        return setSubtotal(BigDecimal.valueOf(subtotal));
    }

    /**
     * Descuento (Descuento).
     */
    public BigDecimal getDiscount() {
        return discount;
    }

    public Invoice setDiscount(BigDecimal discount) {
        this.discount = discount;
        return this;
    }

    @JsonIgnore
    public Invoice setDiscount(double discount) {
        return setDiscount(BigDecimal.valueOf(discount));
    }

    /**
     * Los impuestos del comprobante sumados por tipo: IVA e IEPS trasladados, IVA e ISR retenidos e impuestos locales; null en un complemento de pago.
     */
    public InvoiceTaxes getTaxes() {
        return taxes;
    }

    public Invoice setTaxes(InvoiceTaxes taxes) {
        this.taxes = taxes;
        return this;
    }

    /**
     * Total en la moneda del comprobante (Total).
     */
    public BigDecimal getTotal() {
        return total;
    }

    public Invoice setTotal(BigDecimal total) {
        this.total = total;
        return this;
    }

    @JsonIgnore
    public Invoice setTotal(double total) {
        return setTotal(BigDecimal.valueOf(total));
    }

    /**
     * Si ya se cobró (Cuentas por cobrar): paid, partial (complementos de pago o notas de crédito por una parte) o unpaid. Una PUE está paid, salvo con paid_later hasta POST /v1/invoices/{id}/mark_paid. null si no es de ingreso o no está vigente.
     * <p>
     * Valores: paid, partial, unpaid.
     */
    public String getPaymentStatus() {
        return paymentStatus;
    }

    public Invoice setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
        return this;
    }

    /**
     * Lo que falta por cobrar, en su moneda, o null.
     */
    public BigDecimal getAmountDue() {
        return amountDue;
    }

    public Invoice setAmountDue(BigDecimal amountDue) {
        this.amountDue = amountDue;
        return this;
    }

    @JsonIgnore
    public Invoice setAmountDue(double amountDue) {
        return setAmountDue(BigDecimal.valueOf(amountDue));
    }

    /**
     * Lo cobrado: complementos de pago y notas de crédito vigentes, o todo si es PUE pagada. null si no aplica.
     */
    public BigDecimal getAmountPaid() {
        return amountPaid;
    }

    public Invoice setAmountPaid(BigDecimal amountPaid) {
        this.amountPaid = amountPaid;
        return this;
    }

    @JsonIgnore
    public Invoice setAmountPaid(double amountPaid) {
        return setAmountPaid(BigDecimal.valueOf(amountPaid));
    }

    /**
     * Una PUE que estuvo por cobrar (paid_later o mark_unpaid): el día en que el cliente pagó (AAAA-MM-DD), el que dijo POST /v1/invoices/{id}/mark_paid o el del depósito conciliado con ella. null si no hay fecha de pago registrada (una PUE pagada al timbrarse), si no se ha pagado o si es PPD (sus pagos están en sus complementos).
     */
    public String getPaidOn() {
        return paidOn;
    }

    public Invoice setPaidOn(String paidOn) {
        this.paidOn = paidOn;
        return this;
    }

    /**
     * Mientras falta cobrarla (unpaid o partial): el día en que vence (AAAA-MM-DD): el que se le dio al crearla (due_date, solo PPD) o su fecha más los días de crédito de la ficha del cliente (o de su grupo de clientes) o, sin ellos, los de la empresa (30 si no los cambió); una PUE con paid_later, el último día de su mes. Son los días que usan Cuentas por cobrar y los recordatorios de cobranza. En un borrador, el due_date que se le dio, o null. null si ya se pagó o no aplica.
     */
    public String getDueDate() {
        return dueDate;
    }

    public Invoice setDueDate(String dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    /**
     * CFDI relacionados (CfdiRelacionados): tipo de relación de c_TipoRelacion y los UUID.
     */
    public Map<String, Object> getRelated() {
        return related;
    }

    public Invoice setRelated(Map<String, Object> related) {
        this.related = related;
        return this;
    }

    /**
     * Solo en un complemento de pago (type P).
     */
    public InvoicePayment getPayment() {
        return payment;
    }

    public Invoice setPayment(InvoicePayment payment) {
        this.payment = payment;
        return this;
    }

    /**
     * Solo en un recibo de nómina (type N).
     */
    public InvoicePayroll getPayroll() {
        return payroll;
    }

    public Invoice setPayroll(InvoicePayroll payroll) {
        this.payroll = payroll;
        return this;
    }

    /**
     * Solo en una factura global.
     */
    public Map<String, Object> getGlobal() {
        return global;
    }

    public Invoice setGlobal(Map<String, Object> global) {
        this.global = global;
        return this;
    }

    /**
     * La cancelación, si se pidió: estado, motivo, sustituto y cuándo.
     */
    public InvoiceCancellation getCancellation() {
        return cancellation;
    }

    public Invoice setCancellation(InvoiceCancellation cancellation) {
        this.cancellation = cancellation;
        return this;
    }

    /**
     * El envío por correo: a quién, con copia a quién y cuándo (null si no se ha enviado).
     */
    public InvoiceEmail getEmail() {
        return email;
    }

    public Invoice setEmail(InvoiceEmail email) {
        this.email = email;
        return this;
    }

    /**
     * Por qué el SAT o el PAC no lo aceptaron: mensaje, código del SAT y texto original.
     */
    public InvoiceError getError() {
        return error;
    }

    public Invoice setError(InvoiceError error) {
        this.error = error;
        return this;
    }

    /**
     * La factura recurrente (rin_…) que la timbró sola, o null si se timbró con una llamada.
     */
    public StringOr<RecurringInvoice> getRecurringInvoice() {
        return recurringInvoice;
    }

    public Invoice setRecurringInvoice(StringOr<RecurringInvoice> recurringInvoice) {
        this.recurringInvoice = recurringInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public Invoice setRecurringInvoice(String id) {
        return setRecurringInvoice(StringOr.<RecurringInvoice>id(id));
    }

    @JsonIgnore
    public Invoice setRecurringInvoice(RecurringInvoice recurringInvoice) {
        return setRecurringInvoice(StringOr.of(recurringInvoice));
    }

    /**
     * Los tickets (`tkt_…`) que factura: el que su cliente facturó en la autofactura, el que su equipo facturó desde la página del ticket o los que asoció a ella. Vacío en las demás; los de una factura global están en GET /v1/tickets con `status=global`.
     */
    public List<StringOr<Ticket>> getTickets() {
        return tickets;
    }

    public Invoice setTickets(List<StringOr<Ticket>> tickets) {
        this.tickets = tickets;
        return this;
    }

    /**
     * Qué timbró la factura; `null` si se timbró fuera de Fiscalisto.
     */
    public InvoiceOrigin getOrigin() {
        return origin;
    }

    public Invoice setOrigin(InvoiceOrigin origin) {
        this.origin = origin;
        return this;
    }

    /**
     * Cuándo se creó, ISO 8601 con la hora de la Ciudad de México (-06:00).
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public Invoice setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Sus propios datos: hasta 50 llaves de 40 caracteres con valores de texto de hasta 500. No van al CFDI; vuelven en el objeto y en los webhooks.
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public Invoice setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }

    /**
     * Solo en un borrador (status draft).
     */
    public InvoiceDraft getDraft() {
        return draft;
    }

    public Invoice setDraft(InvoiceDraft draft) {
        this.draft = draft;
        return this;
    }

    /**
     * Avisos sobre la factura (solo en la respuesta que la timbra o, con 202, la que la deja en proceso): se timbra como se mandó.
     */
    public List<String> getWarnings() {
        return warnings;
    }

    public Invoice setWarnings(List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    /**
     * Por qué no se pudo mandar el correo; el comprobante sí se timbró.
     */
    public String getEmailError() {
        return emailError;
    }

    public Invoice setEmailError(String emailError) {
        this.emailError = emailError;
        return this;
    }

    /**
     * La factura que esta sustituyó y si quedó cancelada.
     */
    public InvoiceSubstitutes getSubstitutes() {
        return substitutes;
    }

    public Invoice setSubstitutes(InvoiceSubstitutes substitutes) {
        this.substitutes = substitutes;
        return this;
    }

    /**
     * La aplicación del anticipo: método, nota de aplicación y su estado.
     */
    public InvoiceAdvanceApplication getAdvanceApplication() {
        return advanceApplication;
    }

    public Invoice setAdvanceApplication(InvoiceAdvanceApplication advanceApplication) {
        this.advanceApplication = advanceApplication;
        return this;
    }
}
