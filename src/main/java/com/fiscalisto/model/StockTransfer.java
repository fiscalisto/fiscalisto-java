// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.util.List;

/**
 * StockTransfer: Un traspaso de existencias de un almacén a otro del mismo emisor: sale al mandarlo y entra al recibirlo, al costo con que salió.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StockTransfer {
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
     * Siempre stock_transfer.
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * Su folio, como lo muestra la app.
     */
    @JsonProperty("number")
    private Long number;

    /**
     * draft (borrador: nada se movió), in_transit (salió del origen), received (llegó) o canceled.
     * <p>
     * Valores: draft, in_transit, received, canceled.
     */
    @JsonProperty("status")
    private String status;

    /**
     * El almacén de donde sale (whs_…).
     */
    @JsonProperty("from_warehouse")
    private String fromWarehouse;

    /**
     * El almacén al que llega (whs_…).
     */
    @JsonProperty("to_warehouse")
    private String toWarehouse;

    /**
     * Su nota, o null.
     */
    @JsonProperty("note")
    private String note;

    /**
     * Lo que se traspasa.
     */
    @JsonProperty("lines")
    private List<StockTransferLine> lines;

    /**
     * Cuándo se hizo.
     */
    @JsonProperty("created_at")
    private String createdAt;

    /**
     * Cuándo salió, o null.
     */
    @JsonProperty("sent_at")
    private String sentAt;

    /**
     * Cuándo llegó, o null.
     */
    @JsonProperty("received_at")
    private String receivedAt;

    /**
     * Identificador del objeto, con su prefijo (iss_, inv_, ret_, cus_, prd_, emp_, bat_, brn_, whs_, stm_, adj_, evt_, whe_).
     */
    public String getId() {
        return id;
    }

    public StockTransfer setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public StockTransfer setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * Siempre stock_transfer.
     */
    public String getObject() {
        return object;
    }

    public StockTransfer setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public StockTransfer setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public StockTransfer setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public StockTransfer setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * Su folio, como lo muestra la app.
     */
    public Long getNumber() {
        return number;
    }

    public StockTransfer setNumber(Long number) {
        this.number = number;
        return this;
    }

    @JsonIgnore
    public StockTransfer setNumber(long number) {
        return setNumber(Long.valueOf(number));
    }

    /**
     * draft (borrador: nada se movió), in_transit (salió del origen), received (llegó) o canceled.
     * <p>
     * Valores: draft, in_transit, received, canceled.
     */
    public String getStatus() {
        return status;
    }

    public StockTransfer setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * El almacén de donde sale (whs_…).
     */
    public String getFromWarehouse() {
        return fromWarehouse;
    }

    public StockTransfer setFromWarehouse(String fromWarehouse) {
        this.fromWarehouse = fromWarehouse;
        return this;
    }

    /**
     * El almacén al que llega (whs_…).
     */
    public String getToWarehouse() {
        return toWarehouse;
    }

    public StockTransfer setToWarehouse(String toWarehouse) {
        this.toWarehouse = toWarehouse;
        return this;
    }

    /**
     * Su nota, o null.
     */
    public String getNote() {
        return note;
    }

    public StockTransfer setNote(String note) {
        this.note = note;
        return this;
    }

    /**
     * Lo que se traspasa.
     */
    public List<StockTransferLine> getLines() {
        return lines;
    }

    public StockTransfer setLines(List<StockTransferLine> lines) {
        this.lines = lines;
        return this;
    }

    /**
     * Cuándo se hizo.
     */
    public String getCreatedAt() {
        return createdAt;
    }

    public StockTransfer setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * Cuándo salió, o null.
     */
    public String getSentAt() {
        return sentAt;
    }

    public StockTransfer setSentAt(String sentAt) {
        this.sentAt = sentAt;
        return this;
    }

    /**
     * Cuándo llegó, o null.
     */
    public String getReceivedAt() {
        return receivedAt;
    }

    public StockTransfer setReceivedAt(String receivedAt) {
        this.receivedAt = receivedAt;
        return this;
    }
}
