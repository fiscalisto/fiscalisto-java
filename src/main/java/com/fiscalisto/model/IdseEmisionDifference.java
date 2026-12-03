// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * IdseEmisionDifference: IdseEmisionDifference.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IdseEmisionDifference {
    /**
     * Tipo de diferencia detectada en la confronta.
     * <p>
     * Valores: missing_alta, missing_baja, unknown_worker, wrong_registration, salary_mismatch, days_mismatch, infonavit_mismatch.
     */
    @JsonProperty("kind")
    private String kind;

    /**
     * NSS del trabajador.
     */
    @JsonProperty("nss")
    private String nss;

    /**
     * Nombre del trabajador.
     */
    @JsonProperty("name")
    private String name;

    /**
     * Empleado (emp_…) en Fiscalisto, si existe.
     */
    @JsonProperty("employee_id")
    private StringOr<Employee> employeeId;

    /**
     * Registro patronal donde el IMSS cobra al trabajador.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Registro patronal asignado al empleado en la nómina de Fiscalisto.
     */
    @JsonProperty("payroll_registration")
    private String payrollRegistration;

    /**
     * Días y SBC que cobra el IMSS en la emisión.
     */
    @JsonProperty("imss")
    private IdseEmisionDifferenceImss imss;

    /**
     * Días, SBC y fechas que tiene la nómina de Fiscalisto.
     */
    @JsonProperty("payroll")
    private IdseEmisionDifferencePayroll payroll;

    /**
     * Desglose de incapacidades y faltas cuando difieren los días.
     */
    @JsonProperty("leave")
    private IdseEmisionDifferenceLeave leave;

    /**
     * Detalle cuando difiere el crédito Infonavit de la EBA.
     */
    @JsonProperty("infonavit")
    private IdseEmisionDifferenceInfonavit infonavit;

    /**
     * Tipo de diferencia detectada en la confronta.
     * <p>
     * Valores: missing_alta, missing_baja, unknown_worker, wrong_registration, salary_mismatch, days_mismatch, infonavit_mismatch.
     */
    public String getKind() {
        return kind;
    }

    public IdseEmisionDifference setKind(String kind) {
        this.kind = kind;
        return this;
    }

    /**
     * NSS del trabajador.
     */
    public String getNss() {
        return nss;
    }

    public IdseEmisionDifference setNss(String nss) {
        this.nss = nss;
        return this;
    }

    /**
     * Nombre del trabajador.
     */
    public String getName() {
        return name;
    }

    public IdseEmisionDifference setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * Empleado (emp_…) en Fiscalisto, si existe.
     */
    public StringOr<Employee> getEmployeeId() {
        return employeeId;
    }

    public IdseEmisionDifference setEmployeeId(StringOr<Employee> employeeId) {
        this.employeeId = employeeId;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public IdseEmisionDifference setEmployeeId(String id) {
        return setEmployeeId(StringOr.<Employee>id(id));
    }

    @JsonIgnore
    public IdseEmisionDifference setEmployeeId(Employee employeeId) {
        return setEmployeeId(StringOr.of(employeeId));
    }

    /**
     * Registro patronal donde el IMSS cobra al trabajador.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public IdseEmisionDifference setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Registro patronal asignado al empleado en la nómina de Fiscalisto.
     */
    public String getPayrollRegistration() {
        return payrollRegistration;
    }

    public IdseEmisionDifference setPayrollRegistration(String payrollRegistration) {
        this.payrollRegistration = payrollRegistration;
        return this;
    }

    /**
     * Días y SBC que cobra el IMSS en la emisión.
     */
    public IdseEmisionDifferenceImss getImss() {
        return imss;
    }

    public IdseEmisionDifference setImss(IdseEmisionDifferenceImss imss) {
        this.imss = imss;
        return this;
    }

    /**
     * Días, SBC y fechas que tiene la nómina de Fiscalisto.
     */
    public IdseEmisionDifferencePayroll getPayroll() {
        return payroll;
    }

    public IdseEmisionDifference setPayroll(IdseEmisionDifferencePayroll payroll) {
        this.payroll = payroll;
        return this;
    }

    /**
     * Desglose de incapacidades y faltas cuando difieren los días.
     */
    public IdseEmisionDifferenceLeave getLeave() {
        return leave;
    }

    public IdseEmisionDifference setLeave(IdseEmisionDifferenceLeave leave) {
        this.leave = leave;
        return this;
    }

    /**
     * Detalle cuando difiere el crédito Infonavit de la EBA.
     */
    public IdseEmisionDifferenceInfonavit getInfonavit() {
        return infonavit;
    }

    public IdseEmisionDifference setInfonavit(IdseEmisionDifferenceInfonavit infonavit) {
        this.infonavit = infonavit;
        return this;
    }
}
