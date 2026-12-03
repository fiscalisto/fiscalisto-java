// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * RecurringInvoiceInpc: «Actualizar con el INPC cada año» de una factura recurrente (una renta, una iguala).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RecurringInvoiceInpc {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * La factura recurrente (rin_…).
     */
    @JsonProperty("recurring_invoice")
    private StringOr<RecurringInvoice> recurringInvoice;

    /**
     * Si su precio se actualiza con el INPC cada año.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * El mes del ajuste (1 a 12).
     */
    @JsonProperty("month")
    private Long month;

    /**
     * El INPC base, AAAA-MM.
     */
    @JsonProperty("base_period")
    private String basePeriod;

    /**
     * Cómo se redondea: al centavo, al peso o a la decena.
     * <p>
     * Valores: cent, peso, ten.
     */
    @JsonProperty("rounding")
    private String rounding;

    /**
     * Tope anual en %, o null.
     */
    @JsonProperty("cap_percent")
    private BigDecimal capPercent;

    /**
     * Mínimo anual en %, o null.
     */
    @JsonProperty("floor_percent")
    private BigDecimal floorPercent;

    /**
     * propose: espera a que lo decida; auto: se aplica solo.
     * <p>
     * Valores: propose, auto.
     */
    @JsonProperty("apply")
    private String apply;

    /**
     * Si se le escribe al cliente.
     */
    @JsonProperty("notify_customer")
    private Boolean notifyCustomer;

    /**
     * Si Fiscalisto lee el INPC solo (si no, se escribe el factor cada año).
     */
    @JsonProperty("automatic_index")
    private Boolean automaticIndex;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public RecurringInvoiceInpc setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public RecurringInvoiceInpc setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * La factura recurrente (rin_…).
     */
    public StringOr<RecurringInvoice> getRecurringInvoice() {
        return recurringInvoice;
    }

    public RecurringInvoiceInpc setRecurringInvoice(StringOr<RecurringInvoice> recurringInvoice) {
        this.recurringInvoice = recurringInvoice;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public RecurringInvoiceInpc setRecurringInvoice(String id) {
        return setRecurringInvoice(StringOr.<RecurringInvoice>id(id));
    }

    @JsonIgnore
    public RecurringInvoiceInpc setRecurringInvoice(RecurringInvoice recurringInvoice) {
        return setRecurringInvoice(StringOr.of(recurringInvoice));
    }

    /**
     * Si su precio se actualiza con el INPC cada año.
     */
    public Boolean getEnabled() {
        return enabled;
    }

    public RecurringInvoiceInpc setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    /**
     * El mes del ajuste (1 a 12).
     */
    public Long getMonth() {
        return month;
    }

    public RecurringInvoiceInpc setMonth(Long month) {
        this.month = month;
        return this;
    }

    @JsonIgnore
    public RecurringInvoiceInpc setMonth(long month) {
        return setMonth(Long.valueOf(month));
    }

    /**
     * El INPC base, AAAA-MM.
     */
    public String getBasePeriod() {
        return basePeriod;
    }

    public RecurringInvoiceInpc setBasePeriod(String basePeriod) {
        this.basePeriod = basePeriod;
        return this;
    }

    /**
     * Cómo se redondea: al centavo, al peso o a la decena.
     * <p>
     * Valores: cent, peso, ten.
     */
    public String getRounding() {
        return rounding;
    }

    public RecurringInvoiceInpc setRounding(String rounding) {
        this.rounding = rounding;
        return this;
    }

    /**
     * Tope anual en %, o null.
     */
    public BigDecimal getCapPercent() {
        return capPercent;
    }

    public RecurringInvoiceInpc setCapPercent(BigDecimal capPercent) {
        this.capPercent = capPercent;
        return this;
    }

    @JsonIgnore
    public RecurringInvoiceInpc setCapPercent(double capPercent) {
        return setCapPercent(BigDecimal.valueOf(capPercent));
    }

    /**
     * Mínimo anual en %, o null.
     */
    public BigDecimal getFloorPercent() {
        return floorPercent;
    }

    public RecurringInvoiceInpc setFloorPercent(BigDecimal floorPercent) {
        this.floorPercent = floorPercent;
        return this;
    }

    @JsonIgnore
    public RecurringInvoiceInpc setFloorPercent(double floorPercent) {
        return setFloorPercent(BigDecimal.valueOf(floorPercent));
    }

    /**
     * propose: espera a que lo decida; auto: se aplica solo.
     * <p>
     * Valores: propose, auto.
     */
    public String getApply() {
        return apply;
    }

    public RecurringInvoiceInpc setApply(String apply) {
        this.apply = apply;
        return this;
    }

    /**
     * Si se le escribe al cliente.
     */
    public Boolean getNotifyCustomer() {
        return notifyCustomer;
    }

    public RecurringInvoiceInpc setNotifyCustomer(Boolean notifyCustomer) {
        this.notifyCustomer = notifyCustomer;
        return this;
    }

    /**
     * Si Fiscalisto lee el INPC solo (si no, se escribe el factor cada año).
     */
    public Boolean getAutomaticIndex() {
        return automaticIndex;
    }

    public RecurringInvoiceInpc setAutomaticIndex(Boolean automaticIndex) {
        this.automaticIndex = automaticIndex;
        return this;
    }
}
