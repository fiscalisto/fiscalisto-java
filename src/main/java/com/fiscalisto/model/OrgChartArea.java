// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * OrgChartArea: OrgChartArea.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrgChartArea {
    /**
     * Su id («ar_…»).
     */
    @JsonProperty("id")
    private String id;

    /**
     * Su nombre.
     */
    @JsonProperty("name")
    private String name;

    /**
     * El área de arriba, o null.
     */
    @JsonProperty("parent")
    private String parent;

    /**
     * Quien la encabeza (mem_…), o null.
     */
    @JsonProperty("lead")
    private String lead;

    /**
     * Su id («ar_…»).
     */
    public String getId() {
        return id;
    }

    public OrgChartArea setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Su nombre.
     */
    public String getName() {
        return name;
    }

    public OrgChartArea setName(String name) {
        this.name = name;
        return this;
    }

    /**
     * El área de arriba, o null.
     */
    public String getParent() {
        return parent;
    }

    public OrgChartArea setParent(String parent) {
        this.parent = parent;
        return this;
    }

    /**
     * Quien la encabeza (mem_…), o null.
     */
    public String getLead() {
        return lead;
    }

    public OrgChartArea setLead(String lead) {
        this.lead = lead;
        return this;
    }
}
