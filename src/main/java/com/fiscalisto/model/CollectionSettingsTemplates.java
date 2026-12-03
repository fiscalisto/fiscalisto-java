// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CollectionSettingsTemplates: El texto de cada mensaje.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionSettingsTemplates {
    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("before_due")
    private CollectionSettingsTemplatesBeforeDue beforeDue;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("due_today")
    private CollectionSettingsTemplatesDueToday dueToday;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("overdue")
    private CollectionSettingsTemplatesOverdue overdue;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    @JsonProperty("thank_you")
    private CollectionSettingsTemplatesThankYou thankYou;

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public CollectionSettingsTemplatesBeforeDue getBeforeDue() {
        return beforeDue;
    }

    public CollectionSettingsTemplates setBeforeDue(CollectionSettingsTemplatesBeforeDue beforeDue) {
        this.beforeDue = beforeDue;
        return this;
    }

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public CollectionSettingsTemplatesDueToday getDueToday() {
        return dueToday;
    }

    public CollectionSettingsTemplates setDueToday(CollectionSettingsTemplatesDueToday dueToday) {
        this.dueToday = dueToday;
        return this;
    }

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public CollectionSettingsTemplatesOverdue getOverdue() {
        return overdue;
    }

    public CollectionSettingsTemplates setOverdue(CollectionSettingsTemplatesOverdue overdue) {
        this.overdue = overdue;
        return this;
    }

    /**
     * Su propio asunto y texto, o null: el de Fiscalisto.
     */
    public CollectionSettingsTemplatesThankYou getThankYou() {
        return thankYou;
    }

    public CollectionSettingsTemplates setThankYou(CollectionSettingsTemplatesThankYou thankYou) {
        this.thankYou = thankYou;
        return this;
    }
}
