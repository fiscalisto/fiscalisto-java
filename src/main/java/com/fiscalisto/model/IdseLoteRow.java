// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

import java.math.BigDecimal;

/**
 * IdseLoteRow: IdseLoteRow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseLoteRow {
    /**
     * Número de Seguridad Social (11 dígitos).
     */
    @JsonProperty("nss")
    private String nss;

    /**
     * Nombre del trabajador en la constancia.
     */
    @JsonProperty("name")
    private String name;

    /**
     * CURP del trabajador, si viene.
     */
    @JsonProperty("curp")
    private String curp;

    /**
     * Clave IMSS del movimiento (08, 07 o 02).
     */
    @JsonProperty("kind_code")
    private String kindCode;

    /**
     * Fecha del movimiento (AAAA-MM-DD).
     */
    @JsonProperty("date")
    private String date;

    /**
     * Salario Base de Cotización reportado.
     */
    @JsonProperty("integrated_daily_salary")
    private BigDecimal integratedDailySalary;

    /**
     * Resultado individual del IMSS.
     * <p>
     * Valores: accepted, rejected.
     */
    @JsonProperty("status")
    private String status;

    /**
     * Código de rechazo del IMSS, si fue rechazado.
     */
    @JsonProperty("error_code")
    private String errorCode;

    /**
     * Descripción del rechazo del IMSS, si fue rechazado.
     */
    @JsonProperty("error_message")
    private String errorMessage;

    /**
     * Movimiento (imv_…) emparejado en Fiscalisto, si existe.
     */
    @JsonProperty("movement_id")
    private StringOr<ImssMovement> movementId;

    /**
     * Número de Seguridad Social (11 dígitos).
     */
    public String getNss() {
        return nss;
    }

    public IdseLoteRow setNss(String nss) {
        this.nss = nss;
        return this;
    }

    /**
     * Nombre del trabajador en la constancia.
     */
    public String getName() {
        return name;
    }

    public IdseLoteRow setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * CURP del trabajador, si viene.
     */
    public String getCurp() {
        return curp;
    }

    public IdseLoteRow setCurp(String curp) {
        this.curp = curp;
        return this;
    }

    /**
     * Clave IMSS del movimiento (08, 07 o 02).
     */
    public String getKindCode() {
        return kindCode;
    }

    public IdseLoteRow setKindCode(String kindCode) {
        this.kindCode = kindCode;
        return this;
    }

    /**
     * Fecha del movimiento (AAAA-MM-DD).
     */
    public String getDate() {
        return date;
    }

    public IdseLoteRow setDate(String date) {
        this.date = date;
        return this;
    }

    /**
     * Salario Base de Cotización reportado.
     */
    public BigDecimal getIntegratedDailySalary() {
        return integratedDailySalary;
    }

    public IdseLoteRow setIntegratedDailySalary(BigDecimal integratedDailySalary) {
        this.integratedDailySalary = integratedDailySalary;
        return this;
    }

    @JsonIgnore
    public IdseLoteRow setIntegratedDailySalary(double integratedDailySalary) {
        return setIntegratedDailySalary(BigDecimal.valueOf(integratedDailySalary));
    }

    /**
     * Resultado individual del IMSS.
     * <p>
     * Valores: accepted, rejected.
     */
    public String getStatus() {
        return status;
    }

    public IdseLoteRow setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Código de rechazo del IMSS, si fue rechazado.
     */
    public String getErrorCode() {
        return errorCode;
    }

    public IdseLoteRow setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }

    /**
     * Descripción del rechazo del IMSS, si fue rechazado.
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    public IdseLoteRow setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    /**
     * Movimiento (imv_…) emparejado en Fiscalisto, si existe.
     */
    public StringOr<ImssMovement> getMovementId() {
        return movementId;
    }

    public IdseLoteRow setMovementId(StringOr<ImssMovement> movementId) {
        this.movementId = movementId;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseLoteRow setMovementId(String id) {
        return setMovementId(StringOr.<ImssMovement>id(id));
    }

    @JsonIgnore
    public IdseLoteRow setMovementId(ImssMovement movementId) {
        return setMovementId(StringOr.of(movementId));
    }
}
