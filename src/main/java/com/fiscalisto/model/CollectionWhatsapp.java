// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fiscalisto.StringOr;

/**
 * CollectionWhatsapp: Un recordatorio para mandar por WhatsApp: Fiscalisto no lo envía; quedó registrado como enviado.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CollectionWhatsapp {
    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    @JsonProperty("object")
    private String object;

    /**
     * El emisor (iss_…).
     */
    @JsonProperty("issuer")
    private StringOr<Issuer> issuer;

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    @JsonProperty("livemode")
    private Boolean livemode;

    /**
     * El RFC del cliente.
     */
    @JsonProperty("customer")
    private String customer;

    /**
     * Su WhatsApp, como se muestra.
     */
    @JsonProperty("to")
    private String to;

    /**
     * El enlace de WhatsApp (wa.me) con el mensaje escrito, para mandarlo usted.
     */
    @JsonProperty("url")
    private String url;

    /**
     * Qué tipo de objeto es («invoice», «customer»…).
     */
    public String getObject() {
        return object;
    }

    public CollectionWhatsapp setObject(String object) {
        this.object = object;
        return this;
    }

    /**
     * El emisor (iss_…).
     */
    public StringOr<Issuer> getIssuer() {
        return issuer;
    }

    public CollectionWhatsapp setIssuer(StringOr<Issuer> issuer) {
        this.issuer = issuer;
        return this;
    }

    /** Solo el id. */
    @JsonIgnore
    public CollectionWhatsapp setIssuer(String id) {
        return setIssuer(StringOr.<Issuer>id(id));
    }

    @JsonIgnore
    public CollectionWhatsapp setIssuer(Issuer issuer) {
        return setIssuer(StringOr.of(issuer));
    }

    /**
     * true en producción (llaves fk_live_), false en pruebas (fk_test_). Lo de pruebas no vale ante el SAT.
     */
    public Boolean getLivemode() {
        return livemode;
    }

    public CollectionWhatsapp setLivemode(Boolean livemode) {
        this.livemode = livemode;
        return this;
    }

    /**
     * El RFC del cliente.
     */
    public String getCustomer() {
        return customer;
    }

    public CollectionWhatsapp setCustomer(String customer) {
        this.customer = customer;
        return this;
    }

    /**
     * Su WhatsApp, como se muestra.
     */
    public String getTo() {
        return to;
    }

    public CollectionWhatsapp setTo(String to) {
        this.to = to;
        return this;
    }

    /**
     * El enlace de WhatsApp (wa.me) con el mensaje escrito, para mandarlo usted.
     */
    public String getUrl() {
        return url;
    }

    public CollectionWhatsapp setUrl(String url) {
        this.url = url;
        return this;
    }
}
