// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

/**
 * El cliente de la API de Fiscalisto. Cada recurso es un método: {@code client.invoices().create(…)}.
 * <p>
 * {@code var client = new FiscalistoClient();} toma la llave de FISCALISTO_API_KEY. Úselo desde
 * varios hilos: no guarda estado entre llamadas.
 */
public final class FiscalistoClient {
    private final ApiClient api;
    private final AccountService account;
    private final TestDataService testData;
    private final SandboxesService sandboxes;
    private final TestClocksService testClocks;
    private final BalanceService balance;
    private final IssuersService issuers;
    private final ScheduleSettingsService scheduleSettings;
    private final SettingChangesService settingChanges;
    private final InvoicesService invoices;
    private final ReceivablesService receivables;
    private final CustomersService customers;
    private final CollectionSettingsService collectionSettings;
    private final CollectionRemindersService collectionReminders;
    private final OnlinePaymentSettingsService onlinePaymentSettings;
    private final CashForecastService cashForecast;
    private final BankTransactionsService bankTransactions;
    private final PurchaseReceiptsService purchaseReceipts;
    private final PaymentsService payments;
    private final CreditNotesService creditNotes;
    private final AdvancesService advances;
    private final RetentionsService retentions;
    private final EmployeesService employees;
    private final EmployeeNoticeSettingsService employeeNoticeSettings;
    private final VacationRequestsService vacationRequests;
    private final PayrollReceiptsService payrollReceipts;
    private final PayrollBatchesService payrollBatches;
    private final PayrollApprovalsService payrollApprovals;
    private final PayrollBankFilesService payrollBankFiles;
    private final PayrollPayoutsService payrollPayouts;
    private final ImssMovementsService imssMovements;
    private final ImssFilesService imssFiles;
    private final IdseService idse;
    private final IdseSubmissionsService idseSubmissions;
    private final IdseLotesService idseLotes;
    private final IdseEmisionesService idseEmisiones;
    private final EmployeeDeductionsService employeeDeductions;
    private final VariableSalariesService variableSalaries;
    private final AnnualAdjustmentsService annualAdjustments;
    private final PayrollTaxesService payrollTaxes;
    private final PayrollReportsService payrollReports;
    private final PayrollCalendarService payrollCalendar;
    private final RepseContractsService repseContracts;
    private final RepseProfileService repseProfile;
    private final RepseReturnsService repseReturns;
    private final PayrollOrgChartService payrollOrgChart;
    private final HiringService hiring;
    private final CandidatesService candidates;
    private final TrainingService training;
    private final TrainingCoursesService trainingCourses;
    private final ClimateService climate;
    private final ClimateSurveysService climateSurveys;
    private final ClimateActionsService climateActions;
    private final ClimateComplaintsService climateComplaints;
    private final ReviewCyclesService reviewCycles;
    private final ReviewObjectivesService reviewObjectives;
    private final InvoiceBatchesService invoiceBatches;
    private final TaxIdsService taxIds;
    private final BranchesService branches;
    private final RulesService rules;
    private final SupplierGroupsService supplierGroups;
    private final FindingsService findings;
    private final CostCentersService costCenters;
    private final TagsService tags;
    private final PriceListsService priceLists;
    private final CustomerGroupsService customerGroups;
    private final PricesService prices;
    private final AttendanceService attendance;
    private final ExpensePeopleService expensePeople;
    private final ExpenseReportsService expenseReports;
    private final ExpensePolicyService expensePolicy;
    private final CustomerDataRequestsService customerDataRequests;
    private final ProductsService products;
    private final SatMailboxMessagesService satMailboxMessages;
    private final SatFindingsService satFindings;
    private final SatFindingCounterpartiesService satFindingCounterparties;
    private final CompanyReportService companyReport;
    private final MaterialitySuppliersService materialitySuppliers;
    private final MaterialityInvoicesService materialityInvoices;
    private final SatReviewsService satReviews;
    private final SatRiskCheckService satRiskCheck;
    private final TaxDiscrepancyService taxDiscrepancy;
    private final WarehousesService warehouses;
    private final StockMovementsService stockMovements;
    private final StockAdjustmentsService stockAdjustments;
    private final ProductionOrdersService productionOrders;
    private final PurchaseOrdersService purchaseOrders;
    private final DirectPurchasesService directPurchases;
    private final PurchaseOrderPaymentsService purchaseOrderPayments;
    private final PurchaseApprovalStepsService purchaseApprovalSteps;
    private final PurchaseProjectsService purchaseProjects;
    private final PurchaseSchedulesService purchaseSchedules;
    private final SupplierPortalSettingsService supplierPortalSettings;
    private final SupplierPortalRequirementsService supplierPortalRequirements;
    private final PortalSuppliersService portalSuppliers;
    private final PaymentPlanTemplatesService paymentPlanTemplates;
    private final RequisitionsService requisitions;
    private final SupplierProductsService supplierProducts;
    private final SupplierPriceRequestsService supplierPriceRequests;
    private final StockTransfersService stockTransfers;
    private final StockCountsService stockCounts;
    private final InventorySettingsService inventorySettings;
    private final ReorderSuggestionsService reorderSuggestions;
    private final InventoryReportService inventoryReport;
    private final SatCatalogsService satCatalogs;
    private final SatListsService satLists;
    private final CfdiVerificationsService cfdiVerifications;
    private final MembersService members;
    private final InvitationsService invitations;
    private final RolesService roles;
    private final PermissionsService permissions;
    private final OrgChartService orgChart;
    private final ApprovalPolicyService approvalPolicy;
    private final ExportsService exports;
    private final SatDownloadsService satDownloads;
    private final SatInvoicesService satInvoices;
    private final SatRetentionsService satRetentions;
    private final StampQueueService stampQueue;
    private final ApprovalRequestsService approvalRequests;
    private final CancellationRequestsService cancellationRequests;
    private final SupplierInvoicesService supplierInvoices;
    private final PayableInvoicesService payableInvoices;
    private final PayoutsService payouts;
    private final PayeeAccountsService payeeAccounts;
    private final PayoutMandatesService payoutMandates;
    private final SatDeclarationsService satDeclarations;
    private final SatRefreshesService satRefreshes;
    private final TicketsService tickets;
    private final PosService pos;
    private final AccountingService accounting;
    private final VatRefundRequestsService vatRefundRequests;
    private final ManualEntriesService manualEntries;
    private final AutomaticEntriesService automaticEntries;
    private final PrepaidExpensesService prepaidExpenses;
    private final OpeningBalancesService openingBalances;
    private final FixedAssetsService fixedAssets;
    private final AccountingSettingsService accountingSettings;
    private final ClosedPeriodService closedPeriod;
    private final FxRevaluationsService fxRevaluations;
    private final CostOfSalesService costOfSales;
    private final BudgetsService budgets;
    private final InflationAdjustmentsService inflationAdjustments;
    private final InflationAccountsService inflationAccounts;
    private final AnnualReturnsService annualReturns;
    private final DepreciationReconciliationsService depreciationReconciliations;
    private final BookDepreciationRatesService bookDepreciationRates;
    private final ChartTemplatesService chartTemplates;
    private final AccountRenumberingsService accountRenumberings;
    private final BooksLogService booksLog;
    private final ConsolidationEliminationsService consolidationEliminations;
    private final EntryTemplatesService entryTemplates;
    private final CostCenterResultsService costCenterResults;
    private final PayrollProvisionsService payrollProvisions;
    private final TaxDeterminationsService taxDeterminations;
    private final LedgerBankAccountsService ledgerBankAccounts;
    private final BankMovementsService bankMovements;
    private final StoreConnectionsService storeConnections;
    private final RecurringInvoicesService recurringInvoices;
    private final InpcAdjustmentsService inpcAdjustments;
    private final PendingItemsService pendingItems;
    private final QuotesService quotes;
    private final SalesOrdersService salesOrders;
    private final ApiKeysService apiKeys;
    private final WebhookEndpointsService webhookEndpoints;
    private final EventsService events;

    /** Con la llave de la variable FISCALISTO_API_KEY. */
    public FiscalistoClient() {
        this(ClientOptions.builder().build());
    }

    /** Con su llave fk_test_… o fk_live_…. */
    public FiscalistoClient(String apiKey) {
        this(ClientOptions.builder().apiKey(apiKey).build());
    }

    public FiscalistoClient(ClientOptions options) {
        ApiClient api = new ApiClient(options);
        this.api = api;
        this.account = new AccountService(api);
        this.testData = new TestDataService(api);
        this.sandboxes = new SandboxesService(api);
        this.testClocks = new TestClocksService(api);
        this.balance = new BalanceService(api);
        this.issuers = new IssuersService(api);
        this.scheduleSettings = new ScheduleSettingsService(api);
        this.settingChanges = new SettingChangesService(api);
        this.invoices = new InvoicesService(api);
        this.receivables = new ReceivablesService(api);
        this.customers = new CustomersService(api);
        this.collectionSettings = new CollectionSettingsService(api);
        this.collectionReminders = new CollectionRemindersService(api);
        this.onlinePaymentSettings = new OnlinePaymentSettingsService(api);
        this.cashForecast = new CashForecastService(api);
        this.bankTransactions = new BankTransactionsService(api);
        this.purchaseReceipts = new PurchaseReceiptsService(api);
        this.payments = new PaymentsService(api);
        this.creditNotes = new CreditNotesService(api);
        this.advances = new AdvancesService(api);
        this.retentions = new RetentionsService(api);
        this.employees = new EmployeesService(api);
        this.employeeNoticeSettings = new EmployeeNoticeSettingsService(api);
        this.vacationRequests = new VacationRequestsService(api);
        this.payrollReceipts = new PayrollReceiptsService(api);
        this.payrollBatches = new PayrollBatchesService(api);
        this.payrollApprovals = new PayrollApprovalsService(api);
        this.payrollBankFiles = new PayrollBankFilesService(api);
        this.payrollPayouts = new PayrollPayoutsService(api);
        this.imssMovements = new ImssMovementsService(api);
        this.imssFiles = new ImssFilesService(api);
        this.idse = new IdseService(api);
        this.idseSubmissions = new IdseSubmissionsService(api);
        this.idseLotes = new IdseLotesService(api);
        this.idseEmisiones = new IdseEmisionesService(api);
        this.employeeDeductions = new EmployeeDeductionsService(api);
        this.variableSalaries = new VariableSalariesService(api);
        this.annualAdjustments = new AnnualAdjustmentsService(api);
        this.payrollTaxes = new PayrollTaxesService(api);
        this.payrollReports = new PayrollReportsService(api);
        this.payrollCalendar = new PayrollCalendarService(api);
        this.repseContracts = new RepseContractsService(api);
        this.repseProfile = new RepseProfileService(api);
        this.repseReturns = new RepseReturnsService(api);
        this.payrollOrgChart = new PayrollOrgChartService(api);
        this.hiring = new HiringService(api);
        this.candidates = new CandidatesService(api);
        this.training = new TrainingService(api);
        this.trainingCourses = new TrainingCoursesService(api);
        this.climate = new ClimateService(api);
        this.climateSurveys = new ClimateSurveysService(api);
        this.climateActions = new ClimateActionsService(api);
        this.climateComplaints = new ClimateComplaintsService(api);
        this.reviewCycles = new ReviewCyclesService(api);
        this.reviewObjectives = new ReviewObjectivesService(api);
        this.invoiceBatches = new InvoiceBatchesService(api);
        this.taxIds = new TaxIdsService(api);
        this.branches = new BranchesService(api);
        this.rules = new RulesService(api);
        this.supplierGroups = new SupplierGroupsService(api);
        this.findings = new FindingsService(api);
        this.costCenters = new CostCentersService(api);
        this.tags = new TagsService(api);
        this.priceLists = new PriceListsService(api);
        this.customerGroups = new CustomerGroupsService(api);
        this.prices = new PricesService(api);
        this.attendance = new AttendanceService(api);
        this.expensePeople = new ExpensePeopleService(api);
        this.expenseReports = new ExpenseReportsService(api);
        this.expensePolicy = new ExpensePolicyService(api);
        this.customerDataRequests = new CustomerDataRequestsService(api);
        this.products = new ProductsService(api);
        this.satMailboxMessages = new SatMailboxMessagesService(api);
        this.satFindings = new SatFindingsService(api);
        this.satFindingCounterparties = new SatFindingCounterpartiesService(api);
        this.companyReport = new CompanyReportService(api);
        this.materialitySuppliers = new MaterialitySuppliersService(api);
        this.materialityInvoices = new MaterialityInvoicesService(api);
        this.satReviews = new SatReviewsService(api);
        this.satRiskCheck = new SatRiskCheckService(api);
        this.taxDiscrepancy = new TaxDiscrepancyService(api);
        this.warehouses = new WarehousesService(api);
        this.stockMovements = new StockMovementsService(api);
        this.stockAdjustments = new StockAdjustmentsService(api);
        this.productionOrders = new ProductionOrdersService(api);
        this.purchaseOrders = new PurchaseOrdersService(api);
        this.directPurchases = new DirectPurchasesService(api);
        this.purchaseOrderPayments = new PurchaseOrderPaymentsService(api);
        this.purchaseApprovalSteps = new PurchaseApprovalStepsService(api);
        this.purchaseProjects = new PurchaseProjectsService(api);
        this.purchaseSchedules = new PurchaseSchedulesService(api);
        this.supplierPortalSettings = new SupplierPortalSettingsService(api);
        this.supplierPortalRequirements = new SupplierPortalRequirementsService(api);
        this.portalSuppliers = new PortalSuppliersService(api);
        this.paymentPlanTemplates = new PaymentPlanTemplatesService(api);
        this.requisitions = new RequisitionsService(api);
        this.supplierProducts = new SupplierProductsService(api);
        this.supplierPriceRequests = new SupplierPriceRequestsService(api);
        this.stockTransfers = new StockTransfersService(api);
        this.stockCounts = new StockCountsService(api);
        this.inventorySettings = new InventorySettingsService(api);
        this.reorderSuggestions = new ReorderSuggestionsService(api);
        this.inventoryReport = new InventoryReportService(api);
        this.satCatalogs = new SatCatalogsService(api);
        this.satLists = new SatListsService(api);
        this.cfdiVerifications = new CfdiVerificationsService(api);
        this.members = new MembersService(api);
        this.invitations = new InvitationsService(api);
        this.roles = new RolesService(api);
        this.permissions = new PermissionsService(api);
        this.orgChart = new OrgChartService(api);
        this.approvalPolicy = new ApprovalPolicyService(api);
        this.exports = new ExportsService(api);
        this.satDownloads = new SatDownloadsService(api);
        this.satInvoices = new SatInvoicesService(api);
        this.satRetentions = new SatRetentionsService(api);
        this.stampQueue = new StampQueueService(api);
        this.approvalRequests = new ApprovalRequestsService(api);
        this.cancellationRequests = new CancellationRequestsService(api);
        this.supplierInvoices = new SupplierInvoicesService(api);
        this.payableInvoices = new PayableInvoicesService(api);
        this.payouts = new PayoutsService(api);
        this.payeeAccounts = new PayeeAccountsService(api);
        this.payoutMandates = new PayoutMandatesService(api);
        this.satDeclarations = new SatDeclarationsService(api);
        this.satRefreshes = new SatRefreshesService(api);
        this.tickets = new TicketsService(api);
        this.pos = new PosService(api);
        this.accounting = new AccountingService(api);
        this.vatRefundRequests = new VatRefundRequestsService(api);
        this.manualEntries = new ManualEntriesService(api);
        this.automaticEntries = new AutomaticEntriesService(api);
        this.prepaidExpenses = new PrepaidExpensesService(api);
        this.openingBalances = new OpeningBalancesService(api);
        this.fixedAssets = new FixedAssetsService(api);
        this.accountingSettings = new AccountingSettingsService(api);
        this.closedPeriod = new ClosedPeriodService(api);
        this.fxRevaluations = new FxRevaluationsService(api);
        this.costOfSales = new CostOfSalesService(api);
        this.budgets = new BudgetsService(api);
        this.inflationAdjustments = new InflationAdjustmentsService(api);
        this.inflationAccounts = new InflationAccountsService(api);
        this.annualReturns = new AnnualReturnsService(api);
        this.depreciationReconciliations = new DepreciationReconciliationsService(api);
        this.bookDepreciationRates = new BookDepreciationRatesService(api);
        this.chartTemplates = new ChartTemplatesService(api);
        this.accountRenumberings = new AccountRenumberingsService(api);
        this.booksLog = new BooksLogService(api);
        this.consolidationEliminations = new ConsolidationEliminationsService(api);
        this.entryTemplates = new EntryTemplatesService(api);
        this.costCenterResults = new CostCenterResultsService(api);
        this.payrollProvisions = new PayrollProvisionsService(api);
        this.taxDeterminations = new TaxDeterminationsService(api);
        this.ledgerBankAccounts = new LedgerBankAccountsService(api);
        this.bankMovements = new BankMovementsService(api);
        this.storeConnections = new StoreConnectionsService(api);
        this.recurringInvoices = new RecurringInvoicesService(api);
        this.inpcAdjustments = new InpcAdjustmentsService(api);
        this.pendingItems = new PendingItemsService(api);
        this.quotes = new QuotesService(api);
        this.salesOrders = new SalesOrdersService(api);
        this.apiKeys = new ApiKeysService(api);
        this.webhookEndpoints = new WebhookEndpointsService(api);
        this.events = new EventsService(api);
    }

    /** true con una llave fk_live_ (producción), false con fk_test_ (pruebas). */
    public boolean livemode() {
        return api.livemode();
    }

    /** Cuenta. */
    public AccountService account() {
        return account;
    }

    /** Cuenta. */
    public TestDataService testData() {
        return testData;
    }

    /** Entornos de prueba. */
    public SandboxesService sandboxes() {
        return sandboxes;
    }

    /** Entornos de prueba. */
    public TestClocksService testClocks() {
        return testClocks;
    }

    /** Cuenta. */
    public BalanceService balance() {
        return balance;
    }

    /** Emisores. */
    public IssuersService issuers() {
        return issuers;
    }

    /** Emisores. */
    public ScheduleSettingsService scheduleSettings() {
        return scheduleSettings;
    }

    /** Emisores. */
    public SettingChangesService settingChanges() {
        return settingChanges;
    }

    /** Facturas. */
    public InvoicesService invoices() {
        return invoices;
    }

    /** Cuentas por cobrar. */
    public ReceivablesService receivables() {
        return receivables;
    }

    /** Cuentas por cobrar. */
    public CustomersService customers() {
        return customers;
    }

    /** Cuentas por cobrar. */
    public CollectionSettingsService collectionSettings() {
        return collectionSettings;
    }

    /** Cuentas por cobrar. */
    public CollectionRemindersService collectionReminders() {
        return collectionReminders;
    }

    /** Cuentas por cobrar. */
    public OnlinePaymentSettingsService onlinePaymentSettings() {
        return onlinePaymentSettings;
    }

    /** Flujo de efectivo. */
    public CashForecastService cashForecast() {
        return cashForecast;
    }

    /** Conciliación bancaria. */
    public BankTransactionsService bankTransactions() {
        return bankTransactions;
    }

    /** Tickets de compra. */
    public PurchaseReceiptsService purchaseReceipts() {
        return purchaseReceipts;
    }

    /** Pagos y notas de crédito. */
    public PaymentsService payments() {
        return payments;
    }

    /** Pagos y notas de crédito. */
    public CreditNotesService creditNotes() {
        return creditNotes;
    }

    /** Anticipos. */
    public AdvancesService advances() {
        return advances;
    }

    /** Retenciones. */
    public RetentionsService retentions() {
        return retentions;
    }

    /** Nómina. */
    public EmployeesService employees() {
        return employees;
    }

    /** Nómina. */
    public EmployeeNoticeSettingsService employeeNoticeSettings() {
        return employeeNoticeSettings;
    }

    /** Nómina. */
    public VacationRequestsService vacationRequests() {
        return vacationRequests;
    }

    /** Nómina. */
    public PayrollReceiptsService payrollReceipts() {
        return payrollReceipts;
    }

    /** Nómina. */
    public PayrollBatchesService payrollBatches() {
        return payrollBatches;
    }

    /** Nómina. */
    public PayrollApprovalsService payrollApprovals() {
        return payrollApprovals;
    }

    /** Nómina. */
    public PayrollBankFilesService payrollBankFiles() {
        return payrollBankFiles;
    }

    /** Nómina. */
    public PayrollPayoutsService payrollPayouts() {
        return payrollPayouts;
    }

    /** Nómina. */
    public ImssMovementsService imssMovements() {
        return imssMovements;
    }

    /** Nómina. */
    public ImssFilesService imssFiles() {
        return imssFiles;
    }

    /** Nómina. */
    public IdseService idse() {
        return idse;
    }

    /** Nómina. */
    public IdseSubmissionsService idseSubmissions() {
        return idseSubmissions;
    }

    /** Nómina. */
    public IdseLotesService idseLotes() {
        return idseLotes;
    }

    /** Nómina. */
    public IdseEmisionesService idseEmisiones() {
        return idseEmisiones;
    }

    /** Nómina. */
    public EmployeeDeductionsService employeeDeductions() {
        return employeeDeductions;
    }

    /** Nómina. */
    public VariableSalariesService variableSalaries() {
        return variableSalaries;
    }

    /** Nómina. */
    public AnnualAdjustmentsService annualAdjustments() {
        return annualAdjustments;
    }

    /** Nómina. */
    public PayrollTaxesService payrollTaxes() {
        return payrollTaxes;
    }

    /** Nómina. */
    public PayrollReportsService payrollReports() {
        return payrollReports;
    }

    /** Nómina. */
    public PayrollCalendarService payrollCalendar() {
        return payrollCalendar;
    }

    /** Nómina. */
    public RepseContractsService repseContracts() {
        return repseContracts;
    }

    /** Nómina. */
    public RepseProfileService repseProfile() {
        return repseProfile;
    }

    /** Nómina. */
    public RepseReturnsService repseReturns() {
        return repseReturns;
    }

    /** Nómina. */
    public PayrollOrgChartService payrollOrgChart() {
        return payrollOrgChart;
    }

    /** Nómina. */
    public HiringService hiring() {
        return hiring;
    }

    /** Nómina. */
    public CandidatesService candidates() {
        return candidates;
    }

    /** Nómina. */
    public TrainingService training() {
        return training;
    }

    /** Nómina. */
    public TrainingCoursesService trainingCourses() {
        return trainingCourses;
    }

    /** Nómina. */
    public ClimateService climate() {
        return climate;
    }

    /** Nómina. */
    public ClimateSurveysService climateSurveys() {
        return climateSurveys;
    }

    /** Nómina. */
    public ClimateActionsService climateActions() {
        return climateActions;
    }

    /** Nómina. */
    public ClimateComplaintsService climateComplaints() {
        return climateComplaints;
    }

    /** Nómina. */
    public ReviewCyclesService reviewCycles() {
        return reviewCycles;
    }

    /** Nómina. */
    public ReviewObjectivesService reviewObjectives() {
        return reviewObjectives;
    }

    /** Lotes. */
    public InvoiceBatchesService invoiceBatches() {
        return invoiceBatches;
    }

    /** Clientes. */
    public TaxIdsService taxIds() {
        return taxIds;
    }

    /** Sucursales. */
    public BranchesService branches() {
        return branches;
    }

    /** Reglas. */
    public RulesService rules() {
        return rules;
    }

    /** Reglas. */
    public SupplierGroupsService supplierGroups() {
        return supplierGroups;
    }

    /** Hallazgos. */
    public FindingsService findings() {
        return findings;
    }

    /** Centros de costo. */
    public CostCentersService costCenters() {
        return costCenters;
    }

    /** Etiquetas. */
    public TagsService tags() {
        return tags;
    }

    /** Listas de precios. */
    public PriceListsService priceLists() {
        return priceLists;
    }

    /** Listas de precios. */
    public CustomerGroupsService customerGroups() {
        return customerGroups;
    }

    /** Listas de precios. */
    public PricesService prices() {
        return prices;
    }

    /** Asistencia. */
    public AttendanceService attendance() {
        return attendance;
    }

    /** Viáticos y gastos. */
    public ExpensePeopleService expensePeople() {
        return expensePeople;
    }

    /** Viáticos y gastos. */
    public ExpenseReportsService expenseReports() {
        return expenseReports;
    }

    /** Viáticos y gastos. */
    public ExpensePolicyService expensePolicy() {
        return expensePolicy;
    }

    /** Clientes. */
    public CustomerDataRequestsService customerDataRequests() {
        return customerDataRequests;
    }

    /** Productos. */
    public ProductsService products() {
        return products;
    }

    /** Cumplimiento SAT. */
    public SatMailboxMessagesService satMailboxMessages() {
        return satMailboxMessages;
    }

    /** Cumplimiento SAT. */
    public SatFindingsService satFindings() {
        return satFindings;
    }

    /** Cumplimiento SAT. */
    public SatFindingCounterpartiesService satFindingCounterparties() {
        return satFindingCounterparties;
    }

    /** Cumplimiento SAT. */
    public CompanyReportService companyReport() {
        return companyReport;
    }

    /** Cumplimiento SAT. */
    public MaterialitySuppliersService materialitySuppliers() {
        return materialitySuppliers;
    }

    /** Cumplimiento SAT. */
    public MaterialityInvoicesService materialityInvoices() {
        return materialityInvoices;
    }

    /** Cumplimiento SAT. */
    public SatReviewsService satReviews() {
        return satReviews;
    }

    /** Cumplimiento SAT. */
    public SatRiskCheckService satRiskCheck() {
        return satRiskCheck;
    }

    /** Cumplimiento SAT. */
    public TaxDiscrepancyService taxDiscrepancy() {
        return taxDiscrepancy;
    }

    /** Inventario. */
    public WarehousesService warehouses() {
        return warehouses;
    }

    /** Inventario. */
    public StockMovementsService stockMovements() {
        return stockMovements;
    }

    /** Inventario. */
    public StockAdjustmentsService stockAdjustments() {
        return stockAdjustments;
    }

    /** Inventario. */
    public ProductionOrdersService productionOrders() {
        return productionOrders;
    }

    /** Órdenes de compra. */
    public PurchaseOrdersService purchaseOrders() {
        return purchaseOrders;
    }

    /** Órdenes de compra. */
    public DirectPurchasesService directPurchases() {
        return directPurchases;
    }

    /** Órdenes de compra. */
    public PurchaseOrderPaymentsService purchaseOrderPayments() {
        return purchaseOrderPayments;
    }

    /** Órdenes de compra. */
    public PurchaseApprovalStepsService purchaseApprovalSteps() {
        return purchaseApprovalSteps;
    }

    /** Órdenes de compra. */
    public PurchaseProjectsService purchaseProjects() {
        return purchaseProjects;
    }

    /** Órdenes de compra. */
    public PurchaseSchedulesService purchaseSchedules() {
        return purchaseSchedules;
    }

    /** Portal de proveedores. */
    public SupplierPortalSettingsService supplierPortalSettings() {
        return supplierPortalSettings;
    }

    /** Portal de proveedores. */
    public SupplierPortalRequirementsService supplierPortalRequirements() {
        return supplierPortalRequirements;
    }

    /** Portal de proveedores. */
    public PortalSuppliersService portalSuppliers() {
        return portalSuppliers;
    }

    /** Órdenes de compra. */
    public PaymentPlanTemplatesService paymentPlanTemplates() {
        return paymentPlanTemplates;
    }

    /** Órdenes de compra. */
    public RequisitionsService requisitions() {
        return requisitions;
    }

    /** Órdenes de compra. */
    public SupplierProductsService supplierProducts() {
        return supplierProducts;
    }

    /** Órdenes de compra. */
    public SupplierPriceRequestsService supplierPriceRequests() {
        return supplierPriceRequests;
    }

    /** Inventario. */
    public StockTransfersService stockTransfers() {
        return stockTransfers;
    }

    /** Inventario. */
    public StockCountsService stockCounts() {
        return stockCounts;
    }

    /** Inventario. */
    public InventorySettingsService inventorySettings() {
        return inventorySettings;
    }

    /** Inventario. */
    public ReorderSuggestionsService reorderSuggestions() {
        return reorderSuggestions;
    }

    /** Inventario. */
    public InventoryReportService inventoryReport() {
        return inventoryReport;
    }

    /** Catálogos del SAT. */
    public SatCatalogsService satCatalogs() {
        return satCatalogs;
    }

    /** Listas del SAT. */
    public SatListsService satLists() {
        return satLists;
    }

    /** Verificar comprobantes. */
    public CfdiVerificationsService cfdiVerifications() {
        return cfdiVerifications;
    }

    /** Equipo. */
    public MembersService members() {
        return members;
    }

    /** Equipo. */
    public InvitationsService invitations() {
        return invitations;
    }

    /** Equipo. */
    public RolesService roles() {
        return roles;
    }

    /** Equipo. */
    public PermissionsService permissions() {
        return permissions;
    }

    /** Equipo. */
    public OrgChartService orgChart() {
        return orgChart;
    }

    /** Equipo. */
    public ApprovalPolicyService approvalPolicy() {
        return approvalPolicy;
    }

    /** Exportaciones. */
    public ExportsService exports() {
        return exports;
    }

    /** Descargas del SAT. */
    public SatDownloadsService satDownloads() {
        return satDownloads;
    }

    /** Descargas del SAT. */
    public SatInvoicesService satInvoices() {
        return satInvoices;
    }

    /** Descargas del SAT. */
    public SatRetentionsService satRetentions() {
        return satRetentions;
    }

    /** Facturas. */
    public StampQueueService stampQueue() {
        return stampQueue;
    }

    /** Facturas. */
    public ApprovalRequestsService approvalRequests() {
        return approvalRequests;
    }

    /** Descargas del SAT. */
    public CancellationRequestsService cancellationRequests() {
        return cancellationRequests;
    }

    /** Portal de proveedores. */
    public SupplierInvoicesService supplierInvoices() {
        return supplierInvoices;
    }

    /** Pagos a proveedores. */
    public PayableInvoicesService payableInvoices() {
        return payableInvoices;
    }

    /** Pagos a proveedores. */
    public PayoutsService payouts() {
        return payouts;
    }

    /** Pagos a proveedores. */
    public PayeeAccountsService payeeAccounts() {
        return payeeAccounts;
    }

    /** Pagos a proveedores. */
    public PayoutMandatesService payoutMandates() {
        return payoutMandates;
    }

    /** Declaraciones del SAT. */
    public SatDeclarationsService satDeclarations() {
        return satDeclarations;
    }

    /** Declaraciones del SAT. */
    public SatRefreshesService satRefreshes() {
        return satRefreshes;
    }

    /** Autofactura. */
    public TicketsService tickets() {
        return tickets;
    }

    /** Punto de venta. */
    public PosService pos() {
        return pos;
    }

    /** Contabilidad. */
    public AccountingService accounting() {
        return accounting;
    }

    /** Contabilidad. */
    public VatRefundRequestsService vatRefundRequests() {
        return vatRefundRequests;
    }

    /** Contabilidad. */
    public ManualEntriesService manualEntries() {
        return manualEntries;
    }

    /** Contabilidad. */
    public AutomaticEntriesService automaticEntries() {
        return automaticEntries;
    }

    /** Contabilidad. */
    public PrepaidExpensesService prepaidExpenses() {
        return prepaidExpenses;
    }

    /** Contabilidad. */
    public OpeningBalancesService openingBalances() {
        return openingBalances;
    }

    /** Contabilidad. */
    public FixedAssetsService fixedAssets() {
        return fixedAssets;
    }

    /** Contabilidad. */
    public AccountingSettingsService accountingSettings() {
        return accountingSettings;
    }

    /** Contabilidad. */
    public ClosedPeriodService closedPeriod() {
        return closedPeriod;
    }

    /** Contabilidad. */
    public FxRevaluationsService fxRevaluations() {
        return fxRevaluations;
    }

    /** Contabilidad. */
    public CostOfSalesService costOfSales() {
        return costOfSales;
    }

    /** Contabilidad. */
    public BudgetsService budgets() {
        return budgets;
    }

    /** Contabilidad. */
    public InflationAdjustmentsService inflationAdjustments() {
        return inflationAdjustments;
    }

    /** Contabilidad. */
    public InflationAccountsService inflationAccounts() {
        return inflationAccounts;
    }

    /** Contabilidad. */
    public AnnualReturnsService annualReturns() {
        return annualReturns;
    }

    /** Contabilidad. */
    public DepreciationReconciliationsService depreciationReconciliations() {
        return depreciationReconciliations;
    }

    /** Contabilidad. */
    public BookDepreciationRatesService bookDepreciationRates() {
        return bookDepreciationRates;
    }

    /** Contabilidad. */
    public ChartTemplatesService chartTemplates() {
        return chartTemplates;
    }

    /** Contabilidad. */
    public AccountRenumberingsService accountRenumberings() {
        return accountRenumberings;
    }

    /** Contabilidad. */
    public BooksLogService booksLog() {
        return booksLog;
    }

    /** Contabilidad. */
    public ConsolidationEliminationsService consolidationEliminations() {
        return consolidationEliminations;
    }

    /** Contabilidad. */
    public EntryTemplatesService entryTemplates() {
        return entryTemplates;
    }

    /** Contabilidad. */
    public CostCenterResultsService costCenterResults() {
        return costCenterResults;
    }

    /** Contabilidad. */
    public PayrollProvisionsService payrollProvisions() {
        return payrollProvisions;
    }

    /** Contabilidad. */
    public TaxDeterminationsService taxDeterminations() {
        return taxDeterminations;
    }

    /** Contabilidad. */
    public LedgerBankAccountsService ledgerBankAccounts() {
        return ledgerBankAccounts;
    }

    /** Contabilidad. */
    public BankMovementsService bankMovements() {
        return bankMovements;
    }

    /** Tiendas en línea. */
    public StoreConnectionsService storeConnections() {
        return storeConnections;
    }

    /** Facturas recurrentes. */
    public RecurringInvoicesService recurringInvoices() {
        return recurringInvoices;
    }

    /** Facturas recurrentes. */
    public InpcAdjustmentsService inpcAdjustments() {
        return inpcAdjustments;
    }

    /** Facturas. */
    public PendingItemsService pendingItems() {
        return pendingItems;
    }

    /** Cotizaciones. */
    public QuotesService quotes() {
        return quotes;
    }

    /** Pedidos. */
    public SalesOrdersService salesOrders() {
        return salesOrders;
    }

    /** Llaves de API. */
    public ApiKeysService apiKeys() {
        return apiKeys;
    }

    /** Webhooks. */
    public WebhookEndpointsService webhookEndpoints() {
        return webhookEndpoints;
    }

    /** Eventos. */
    public EventsService events() {
        return events;
    }
}
