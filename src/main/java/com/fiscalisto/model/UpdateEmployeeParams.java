// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Map;

/**
 * UpdateEmployeeParams: los campos de «Actualizar un empleado».
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateEmployeeParams {
    /**
     * Número de empleado (NumEmpleado).
     */
    @JsonProperty("number")
    private String number;

    /**
     * Nombre completo del empleado, como en su constancia de situación fiscal.
     */
    @JsonProperty("name")
    private String name;

    /**
     * RFC (Rfc), 12 caracteres una persona moral y 13 una física.
     */
    @JsonProperty("tax_id")
    private String taxId;

    /**
     * CURP, 18 caracteres.
     */
    @JsonProperty("curp")
    private String curp;

    /**
     * Número de seguridad social (NumSeguridadSocial), 11 dígitos.
     */
    @JsonProperty("social_security_number")
    private String socialSecurityNumber;

    /**
     * Código postal del domicilio fiscal, 5 dígitos, como en la constancia de situación fiscal. El de un emisor es el lugar de expedición (LugarExpedicion) de sus comprobantes.
     */
    @JsonProperty("zip")
    private String zip;

    /**
     * Correo del empleado, a donde van sus recibos con send_email.
     */
    @JsonProperty("email")
    private String email;

    /**
     * Fecha de inicio de la relación laboral (FechaInicioRelLaboral), AAAA-MM-DD.
     */
    @JsonProperty("start_date")
    private String startDate;

    /**
     * Último día trabajado si ya no trabaja ahí, AAAA-MM-DD.
     */
    @JsonProperty("end_date")
    private String endDate;

    /**
     * Salario diario.
     */
    @JsonProperty("daily_salary")
    private BigDecimal dailySalary;

    /**
     * Salario diario integrado (SalarioDiarioIntegrado): no menor al salario diario.
     */
    @JsonProperty("integrated_daily_salary")
    private BigDecimal integratedDailySalary;

    /**
     * Días de aguinaldo al año: al menos 15 (LFT art. 87), que es el valor por omisión.
     */
    @JsonProperty("aguinaldo_days")
    private BigDecimal aguinaldoDays;

    /**
     * Prima vacacional como fracción del salario de sus vacaciones: al menos 0.25 (LFT art. 80), el valor por omisión.
     */
    @JsonProperty("vacation_premium")
    private BigDecimal vacationPremium;

    /**
     * Vales de despensa al mes (percepción 029), por los días pagados de cada recibo ordinario: exentos como previsión social con el límite del artículo 93 de la LISR. 0 por omisión.
     */
    @JsonProperty("pantry_vouchers")
    private BigDecimal pantryVouchers;

    /**
     * Fondo de ahorro: fracción del sueldo de cada recibo que aporta la empresa y el trabajador por igual, hasta 0.13 (LISR art. 27 fr. XI). Va como percepción 005 y como deducciones 004 (claves FAT y FAE) de ambas aportaciones. 0 por omisión.
     */
    @JsonProperty("savings_fund_rate")
    private BigDecimal savingsFundRate;

    /**
     * Tipo de contrato (TipoContrato), c_TipoContrato. Por omisión 01, por tiempo indeterminado.
     * <p>
     * Valores: 01, 02, 03, 04, 05, 06, 07, 08.
     */
    @JsonProperty("contract_type")
    private String contractType;

    /**
     * Tipo de jornada (TipoJornada), c_TipoJornada. Por omisión 01, diurna.
     */
    @JsonProperty("workday_type")
    private String workdayType;

    /**
     * Periodicidad del pago (PeriodicidadPago): 02 semanal, 03 catorcenal, 04 quincenal (por omisión), 05 mensual.
     */
    @JsonProperty("periodicity")
    private String periodicity;

    /**
     * Clase de riesgo del puesto ante el IMSS (RiesgoPuesto), 1 a 5. Por omisión 1.
     */
    @JsonProperty("risk_class")
    private String riskClass;

    /**
     * Entidad federativa donde trabaja (ClaveEntFed): JAL, CMX, NLE…
     */
    @JsonProperty("state")
    private String state;

    /**
     * true si trabaja en la zona libre de la frontera norte (salario mínimo de frontera).
     */
    @JsonProperty("border_zone")
    private Boolean borderZone;

    /**
     * true si es sindicalizado (Sindicalizado).
     */
    @JsonProperty("unionized")
    private Boolean unionized;

    /**
     * Departamento (Departamento).
     */
    @JsonProperty("department")
    private String department;

    /**
     * Puesto (Puesto).
     */
    @JsonProperty("position")
    private String position;

    /**
     * CLABE de 18 dígitos de la cuenta del empleado: a donde le paga el archivo para el banco (POST /v1/payroll_bank_files).
     */
    @JsonProperty("clabe")
    private String clabe;

    /**
     * Nombre(s), como en su CURP. Con first_surname y second_surname, los archivos del IMSS (IDSE y SUA) escriben el nombre en sus tres partes; sin ellos, Fiscalisto lo separa con la CURP.
     */
    @JsonProperty("given_names")
    private String givenNames;

    /**
     * Primer apellido, como en su CURP.
     */
    @JsonProperty("first_surname")
    private String firstSurname;

    /**
     * Segundo apellido (vacío si tiene uno).
     */
    @JsonProperty("second_surname")
    private String secondSurname;

    /**
     * Tipo de trabajador del IMSS: 1 permanente, 2 eventual de la ciudad, 3 eventual de la construcción, 4 eventual del campo. Por omisión 1.
     * <p>
     * Valores: 1, 2, 3, 4.
     */
    @JsonProperty("imss_worker_type")
    private String imssWorkerType;

    /**
     * Tipo de salario del IMSS: 0 fijo, 1 variable, 2 mixto. Por omisión 0.
     * <p>
     * Valores: 0, 1, 2.
     */
    @JsonProperty("imss_salary_type")
    private String imssSalaryType;

    /**
     * Semana o jornada reducida: 0 normal, 1 a 5 los días que trabaja a la semana, 6 jornada de menos de 8 horas. Por omisión 0.
     * <p>
     * Valores: 0, 1, 2, 3, 4, 5, 6.
     */
    @JsonProperty("imss_reduced_week")
    private String imssReducedWeek;

    /**
     * Unidad de medicina familiar (UMF) del IMSS, opcional.
     */
    @JsonProperty("family_medicine_unit")
    private String familyMedicineUnit;

    /**
     * Causa de la baja ante el IMSS, con end_date: 1 término de contrato, 2 separación voluntaria (la usual), 3 abandono, 4 defunción, 5 clausura, 6 otras, 7 ausentismo, 8 rescisión, 9 jubilación, A pensión.
     * <p>
     * Valores: 1, 2, 3, 4, 5, 6, 7, 8, 9, A.
     */
    @JsonProperty("exit_reason")
    private String exitReason;

    /**
     * Registro patronal del IMSS al que pertenece el empleado (11 caracteres). Si se omite o es null, usa el registro patronal principal del emisor.
     */
    @JsonProperty("employer_registration")
    private String employerRegistration;

    /**
     * Fecha del traspaso de registro patronal (AAAA-MM-DD) cuando cambia employer_registration: el reingreso lleva esta fecha y la baja el día anterior.
     */
    @JsonProperty("transfer_date")
    private String transferDate;

    /**
     * true (por omisión) registra automáticamente la baja en el registro anterior y el reingreso en el nuevo al cambiar employer_registration; false actualiza solo la ficha sin generar movimientos IMSS.
     */
    @JsonProperty("record_transfer_movements")
    private Boolean recordTransferMovements;

    /**
     * Sus propios datos: hasta 50 llaves de 40 caracteres con valores de texto de hasta 500. No van al CFDI; vuelven en el objeto y en los webhooks.
     */
    @JsonProperty("metadata")
    private Map<String, String> metadata;

    /**
     * Número de empleado (NumEmpleado).
     */
    public String getNumber() {
        return number;
    }

    public UpdateEmployeeParams setNumber(String number) {
        this.number = number;
        return this;
    }

    /**
     * Nombre completo del empleado, como en su constancia de situación fiscal.
     */
    public String getName() {
        return name;
    }

    public UpdateEmployeeParams setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * RFC (Rfc), 12 caracteres una persona moral y 13 una física.
     */
    public String getTaxId() {
        return taxId;
    }

    public UpdateEmployeeParams setTaxId(String taxId) {
        this.taxId = taxId;
        return this;
    }

    /**
     * CURP, 18 caracteres.
     */
    public String getCurp() {
        return curp;
    }

    public UpdateEmployeeParams setCurp(String curp) {
        this.curp = curp;
        return this;
    }

    /**
     * Número de seguridad social (NumSeguridadSocial), 11 dígitos.
     */
    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    public UpdateEmployeeParams setSocialSecurityNumber(String socialSecurityNumber) {
        this.socialSecurityNumber = socialSecurityNumber;
        return this;
    }

    /**
     * Código postal del domicilio fiscal, 5 dígitos, como en la constancia de situación fiscal. El de un emisor es el lugar de expedición (LugarExpedicion) de sus comprobantes.
     */
    public String getZip() {
        return zip;
    }

    public UpdateEmployeeParams setZip(String zip) {
        this.zip = zip;
        return this;
    }

    /**
     * Correo del empleado, a donde van sus recibos con send_email.
     */
    public String getEmail() {
        return email;
    }

    public UpdateEmployeeParams setEmail(String email) {
        this.email = email;
        return this;
    }

    /**
     * Fecha de inicio de la relación laboral (FechaInicioRelLaboral), AAAA-MM-DD.
     */
    public String getStartDate() {
        return startDate;
    }

    public UpdateEmployeeParams setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }

    /**
     * Último día trabajado si ya no trabaja ahí, AAAA-MM-DD.
     */
    public String getEndDate() {
        return endDate;
    }

    public UpdateEmployeeParams setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }

    /**
     * Salario diario.
     */
    public BigDecimal getDailySalary() {
        return dailySalary;
    }

    public UpdateEmployeeParams setDailySalary(BigDecimal dailySalary) {
        this.dailySalary = dailySalary;
        return this;
    }

    @JsonIgnore
    public UpdateEmployeeParams setDailySalary(double dailySalary) {
        return setDailySalary(BigDecimal.valueOf(dailySalary));
    }

    /**
     * Salario diario integrado (SalarioDiarioIntegrado): no menor al salario diario.
     */
    public BigDecimal getIntegratedDailySalary() {
        return integratedDailySalary;
    }

    public UpdateEmployeeParams setIntegratedDailySalary(BigDecimal integratedDailySalary) {
        this.integratedDailySalary = integratedDailySalary;
        return this;
    }

    @JsonIgnore
    public UpdateEmployeeParams setIntegratedDailySalary(double integratedDailySalary) {
        return setIntegratedDailySalary(BigDecimal.valueOf(integratedDailySalary));
    }

    /**
     * Días de aguinaldo al año: al menos 15 (LFT art. 87), que es el valor por omisión.
     */
    public BigDecimal getAguinaldoDays() {
        return aguinaldoDays;
    }

    public UpdateEmployeeParams setAguinaldoDays(BigDecimal aguinaldoDays) {
        this.aguinaldoDays = aguinaldoDays;
        return this;
    }

    @JsonIgnore
    public UpdateEmployeeParams setAguinaldoDays(double aguinaldoDays) {
        return setAguinaldoDays(BigDecimal.valueOf(aguinaldoDays));
    }

    /**
     * Prima vacacional como fracción del salario de sus vacaciones: al menos 0.25 (LFT art. 80), el valor por omisión.
     */
    public BigDecimal getVacationPremium() {
        return vacationPremium;
    }

    public UpdateEmployeeParams setVacationPremium(BigDecimal vacationPremium) {
        this.vacationPremium = vacationPremium;
        return this;
    }

    @JsonIgnore
    public UpdateEmployeeParams setVacationPremium(double vacationPremium) {
        return setVacationPremium(BigDecimal.valueOf(vacationPremium));
    }

    /**
     * Vales de despensa al mes (percepción 029), por los días pagados de cada recibo ordinario: exentos como previsión social con el límite del artículo 93 de la LISR. 0 por omisión.
     */
    public BigDecimal getPantryVouchers() {
        return pantryVouchers;
    }

    public UpdateEmployeeParams setPantryVouchers(BigDecimal pantryVouchers) {
        this.pantryVouchers = pantryVouchers;
        return this;
    }

    @JsonIgnore
    public UpdateEmployeeParams setPantryVouchers(double pantryVouchers) {
        return setPantryVouchers(BigDecimal.valueOf(pantryVouchers));
    }

    /**
     * Fondo de ahorro: fracción del sueldo de cada recibo que aporta la empresa y el trabajador por igual, hasta 0.13 (LISR art. 27 fr. XI). Va como percepción 005 y como deducciones 004 (claves FAT y FAE) de ambas aportaciones. 0 por omisión.
     */
    public BigDecimal getSavingsFundRate() {
        return savingsFundRate;
    }

    public UpdateEmployeeParams setSavingsFundRate(BigDecimal savingsFundRate) {
        this.savingsFundRate = savingsFundRate;
        return this;
    }

    @JsonIgnore
    public UpdateEmployeeParams setSavingsFundRate(double savingsFundRate) {
        return setSavingsFundRate(BigDecimal.valueOf(savingsFundRate));
    }

    /**
     * Tipo de contrato (TipoContrato), c_TipoContrato. Por omisión 01, por tiempo indeterminado.
     * <p>
     * Valores: 01, 02, 03, 04, 05, 06, 07, 08.
     */
    public String getContractType() {
        return contractType;
    }

    public UpdateEmployeeParams setContractType(String contractType) {
        this.contractType = contractType;
        return this;
    }

    /**
     * Tipo de jornada (TipoJornada), c_TipoJornada. Por omisión 01, diurna.
     */
    public String getWorkdayType() {
        return workdayType;
    }

    public UpdateEmployeeParams setWorkdayType(String workdayType) {
        this.workdayType = workdayType;
        return this;
    }

    /**
     * Periodicidad del pago (PeriodicidadPago): 02 semanal, 03 catorcenal, 04 quincenal (por omisión), 05 mensual.
     */
    public String getPeriodicity() {
        return periodicity;
    }

    public UpdateEmployeeParams setPeriodicity(String periodicity) {
        this.periodicity = periodicity;
        return this;
    }

    /**
     * Clase de riesgo del puesto ante el IMSS (RiesgoPuesto), 1 a 5. Por omisión 1.
     */
    public String getRiskClass() {
        return riskClass;
    }

    public UpdateEmployeeParams setRiskClass(String riskClass) {
        this.riskClass = riskClass;
        return this;
    }

    /**
     * Entidad federativa donde trabaja (ClaveEntFed): JAL, CMX, NLE…
     */
    public String getState() {
        return state;
    }

    public UpdateEmployeeParams setState(String state) {
        this.state = state;
        return this;
    }

    /**
     * true si trabaja en la zona libre de la frontera norte (salario mínimo de frontera).
     */
    public Boolean getBorderZone() {
        return borderZone;
    }

    public UpdateEmployeeParams setBorderZone(Boolean borderZone) {
        this.borderZone = borderZone;
        return this;
    }

    /**
     * true si es sindicalizado (Sindicalizado).
     */
    public Boolean getUnionized() {
        return unionized;
    }

    public UpdateEmployeeParams setUnionized(Boolean unionized) {
        this.unionized = unionized;
        return this;
    }

    /**
     * Departamento (Departamento).
     */
    public String getDepartment() {
        return department;
    }

    public UpdateEmployeeParams setDepartment(String department) {
        this.department = department;
        return this;
    }

    /**
     * Puesto (Puesto).
     */
    public String getPosition() {
        return position;
    }

    public UpdateEmployeeParams setPosition(String position) {
        this.position = position;
        return this;
    }

    /**
     * CLABE de 18 dígitos de la cuenta del empleado: a donde le paga el archivo para el banco (POST /v1/payroll_bank_files).
     */
    public String getClabe() {
        return clabe;
    }

    public UpdateEmployeeParams setClabe(String clabe) {
        this.clabe = clabe;
        return this;
    }

    /**
     * Nombre(s), como en su CURP. Con first_surname y second_surname, los archivos del IMSS (IDSE y SUA) escriben el nombre en sus tres partes; sin ellos, Fiscalisto lo separa con la CURP.
     */
    public String getGivenNames() {
        return givenNames;
    }

    public UpdateEmployeeParams setGivenNames(String givenNames) {
        this.givenNames = givenNames;
        return this;
    }

    /**
     * Primer apellido, como en su CURP.
     */
    public String getFirstSurname() {
        return firstSurname;
    }

    public UpdateEmployeeParams setFirstSurname(String firstSurname) {
        this.firstSurname = firstSurname;
        return this;
    }

    /**
     * Segundo apellido (vacío si tiene uno).
     */
    public String getSecondSurname() {
        return secondSurname;
    }

    public UpdateEmployeeParams setSecondSurname(String secondSurname) {
        this.secondSurname = secondSurname;
        return this;
    }

    /**
     * Tipo de trabajador del IMSS: 1 permanente, 2 eventual de la ciudad, 3 eventual de la construcción, 4 eventual del campo. Por omisión 1.
     * <p>
     * Valores: 1, 2, 3, 4.
     */
    public String getImssWorkerType() {
        return imssWorkerType;
    }

    public UpdateEmployeeParams setImssWorkerType(String imssWorkerType) {
        this.imssWorkerType = imssWorkerType;
        return this;
    }

    /**
     * Tipo de salario del IMSS: 0 fijo, 1 variable, 2 mixto. Por omisión 0.
     * <p>
     * Valores: 0, 1, 2.
     */
    public String getImssSalaryType() {
        return imssSalaryType;
    }

    public UpdateEmployeeParams setImssSalaryType(String imssSalaryType) {
        this.imssSalaryType = imssSalaryType;
        return this;
    }

    /**
     * Semana o jornada reducida: 0 normal, 1 a 5 los días que trabaja a la semana, 6 jornada de menos de 8 horas. Por omisión 0.
     * <p>
     * Valores: 0, 1, 2, 3, 4, 5, 6.
     */
    public String getImssReducedWeek() {
        return imssReducedWeek;
    }

    public UpdateEmployeeParams setImssReducedWeek(String imssReducedWeek) {
        this.imssReducedWeek = imssReducedWeek;
        return this;
    }

    /**
     * Unidad de medicina familiar (UMF) del IMSS, opcional.
     */
    public String getFamilyMedicineUnit() {
        return familyMedicineUnit;
    }

    public UpdateEmployeeParams setFamilyMedicineUnit(String familyMedicineUnit) {
        this.familyMedicineUnit = familyMedicineUnit;
        return this;
    }

    /**
     * Causa de la baja ante el IMSS, con end_date: 1 término de contrato, 2 separación voluntaria (la usual), 3 abandono, 4 defunción, 5 clausura, 6 otras, 7 ausentismo, 8 rescisión, 9 jubilación, A pensión.
     * <p>
     * Valores: 1, 2, 3, 4, 5, 6, 7, 8, 9, A.
     */
    public String getExitReason() {
        return exitReason;
    }

    public UpdateEmployeeParams setExitReason(String exitReason) {
        this.exitReason = exitReason;
        return this;
    }

    /**
     * Registro patronal del IMSS al que pertenece el empleado (11 caracteres). Si se omite o es null, usa el registro patronal principal del emisor.
     */
    public String getEmployerRegistration() {
        return employerRegistration;
    }

    public UpdateEmployeeParams setEmployerRegistration(String employerRegistration) {
        this.employerRegistration = employerRegistration;
        return this;
    }

    /**
     * Fecha del traspaso de registro patronal (AAAA-MM-DD) cuando cambia employer_registration: el reingreso lleva esta fecha y la baja el día anterior.
     */
    public String getTransferDate() {
        return transferDate;
    }

    public UpdateEmployeeParams setTransferDate(String transferDate) {
        this.transferDate = transferDate;
        return this;
    }

    /**
     * true (por omisión) registra automáticamente la baja en el registro anterior y el reingreso en el nuevo al cambiar employer_registration; false actualiza solo la ficha sin generar movimientos IMSS.
     */
    public Boolean getRecordTransferMovements() {
        return recordTransferMovements;
    }

    public UpdateEmployeeParams setRecordTransferMovements(Boolean recordTransferMovements) {
        this.recordTransferMovements = recordTransferMovements;
        return this;
    }

    /**
     * Sus propios datos: hasta 50 llaves de 40 caracteres con valores de texto de hasta 500. No van al CFDI; vuelven en el objeto y en los webhooks.
     */
    public Map<String, String> getMetadata() {
        return metadata;
    }

    public UpdateEmployeeParams setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
        return this;
    }
}
