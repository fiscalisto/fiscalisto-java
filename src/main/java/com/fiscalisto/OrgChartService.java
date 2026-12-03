// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CreateOrgChartAreaParams;
import com.fiscalisto.model.DeleteOrgChartAreaParams;
import com.fiscalisto.model.GetOrgChartParams;
import com.fiscalisto.model.OrgChart;
import com.fiscalisto.model.UpdateOrgChartAreaParams;
import com.fiscalisto.model.UpdateOrgChartPersonParams;

/**
 * Equipo: client.orgChart().
 */
public final class OrgChartService {
    private final ApiClient api;

    OrgChartService(ApiClient api) {
        this.api = api;
    }

    /**
     * Ver el organigrama
     * <p>
     * Como Equipo › Organigrama: las áreas de la empresa y el jefe, el área y el puesto de cada persona, que los «Pasos de aprobación» usan (su jefe, quien encabeza su área). Pide que quien creó la llave pueda ver el equipo.
     * <p>
     * GET /v1/org_chart
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/get-org-chart
     */
    public OrgChart get(GetOrgChartParams params, RequestOptions options) {
        return api.request("GET", "/v1/org_chart", null, params, false, OrgChart.class, options);
    }

    public OrgChart get(GetOrgChartParams params) {
        return get(params, null);
    }

    public OrgChart get() {
        return get(null, null);
    }

    /**
     * Cambiar el lugar de una persona en el organigrama
     * <p>
     * El jefe, el área o el puesto de un miembro (mem_…); lo que no mande queda igual. Un jefe que le reporta a esa persona: 400 org_chart_invalid. Pide que quien creó la llave pueda cambiar el acceso del equipo.
     * <p>
     * POST /v1/org_chart/people/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/update-org-chart-person
     */
    public OrgChart updatePerson(String id, UpdateOrgChartPersonParams params, RequestOptions options) {
        return api.request("POST", "/v1/org_chart/people/" + ApiClient.encode(id), params, null, true, OrgChart.class, options);
    }

    public OrgChart updatePerson(String id, UpdateOrgChartPersonParams params) {
        return updatePerson(id, params, null);
    }

    public OrgChart updatePerson(String id) {
        return updatePerson(id, null, null);
    }

    /**
     * Crear un área
     * <p>
     * Un área del organigrama, debajo de otra o hasta arriba, con quien la encabeza. Contesta el organigrama completo.
     * <p>
     * POST /v1/org_chart/areas
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/create-org-chart-area
     */
    public OrgChart createArea(CreateOrgChartAreaParams params, RequestOptions options) {
        return api.request("POST", "/v1/org_chart/areas", params, null, true, OrgChart.class, options);
    }

    public OrgChart createArea(CreateOrgChartAreaParams params) {
        return createArea(params, null);
    }

    /**
     * Actualizar un área
     * <p>
     * Su nombre, el área de arriba o quien la encabeza; lo que no mande queda igual. Un área dentro de sí misma: 400 org_chart_invalid.
     * <p>
     * POST /v1/org_chart/areas/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/update-org-chart-area
     */
    public OrgChart updateArea(String id, UpdateOrgChartAreaParams params, RequestOptions options) {
        return api.request("POST", "/v1/org_chart/areas/" + ApiClient.encode(id), params, null, true, OrgChart.class, options);
    }

    public OrgChart updateArea(String id, UpdateOrgChartAreaParams params) {
        return updateArea(id, params, null);
    }

    public OrgChart updateArea(String id) {
        return updateArea(id, null, null);
    }

    /**
     * Borrar un área
     * <p>
     * Sus subáreas y su gente pasan al área de arriba (o a ninguna). Contesta el organigrama como queda.
     * <p>
     * DELETE /v1/org_chart/areas/{id}
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/equipo/delete-org-chart-area
     */
    public OrgChart deleteArea(String id, DeleteOrgChartAreaParams params, RequestOptions options) {
        return api.request("DELETE", "/v1/org_chart/areas/" + ApiClient.encode(id), null, params, false, OrgChart.class, options);
    }

    public OrgChart deleteArea(String id, DeleteOrgChartAreaParams params) {
        return deleteArea(id, params, null);
    }

    public OrgChart deleteArea(String id) {
        return deleteArea(id, null, null);
    }
}
