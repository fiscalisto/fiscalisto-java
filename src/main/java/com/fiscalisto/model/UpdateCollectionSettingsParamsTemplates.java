// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UpdateCollectionSettingsParamsTemplates: Su propio asunto y texto de cada mensaje; null vuelve al de Fiscalisto. Como en la app, puede usar {cliente}, {empresa}, {saldo}, {vencimiento}, {dias} y {enlace}, y el texto lleva {facturas}, la lista de lo que debe.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateCollectionSettingsParamsTemplates {
    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("before_due")
    private UpdateCollectionSettingsParamsTemplatesBeforeDue beforeDue;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("due_today")
    private UpdateCollectionSettingsParamsTemplatesDueToday dueToday;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("overdue")
    private UpdateCollectionSettingsParamsTemplatesOverdue overdue;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("thank_you")
    private UpdateCollectionSettingsParamsTemplatesThankYou thankYou;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public UpdateCollectionSettingsParamsTemplatesBeforeDue getBeforeDue() {
        return beforeDue;
    }

    public UpdateCollectionSettingsParamsTemplates setBeforeDue(UpdateCollectionSettingsParamsTemplatesBeforeDue beforeDue) {
        this.beforeDue = beforeDue;
        return this;
    }

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public UpdateCollectionSettingsParamsTemplatesDueToday getDueToday() {
        return dueToday;
    }

    public UpdateCollectionSettingsParamsTemplates setDueToday(UpdateCollectionSettingsParamsTemplatesDueToday dueToday) {
        this.dueToday = dueToday;
        return this;
    }

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public UpdateCollectionSettingsParamsTemplatesOverdue getOverdue() {
        return overdue;
    }

    public UpdateCollectionSettingsParamsTemplates setOverdue(UpdateCollectionSettingsParamsTemplatesOverdue overdue) {
        this.overdue = overdue;
        return this;
    }

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public UpdateCollectionSettingsParamsTemplatesThankYou getThankYou() {
        return thankYou;
    }

    public UpdateCollectionSettingsParamsTemplates setThankYou(UpdateCollectionSettingsParamsTemplatesThankYou thankYou) {
        this.thankYou = thankYou;
        return this;
    }
}
