// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * OrgChartPeopleItem: OrgChartPeopleItem.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrgChartPeopleItem {
    /**
     * El miembro (mem_…).
     */
    @JsonProperty("member")
    private String member;

    /**
     * Su jefe (mem_…), o null.
     */
    @JsonProperty("manager")
    private String manager;

    /**
     * Su área, o null.
     */
    @JsonProperty("area")
    private String area;

    /**
     * Su puesto, o null.
     */
    @JsonProperty("title")
    private String title;

    /**
     * El miembro (mem_…).
     */
    public String getMember() {
        return member;
    }

    public OrgChartPeopleItem setMember(String member) {
        this.member = member;
        return this;
    }

    /**
     * Su jefe (mem_…), o null.
     */
    public String getManager() {
        return manager;
    }

    public OrgChartPeopleItem setManager(String manager) {
        this.manager = manager;
        return this;
    }

    /**
     * Su área, o null.
     */
    public String getArea() {
        return area;
    }

    public OrgChartPeopleItem setArea(String area) {
        this.area = area;
        return this;
    }

    /**
     * Su puesto, o null.
     */
    public String getTitle() {
        return title;
    }

    public OrgChartPeopleItem setTitle(String title) {
        this.title = title;
        return this;
    }
}
