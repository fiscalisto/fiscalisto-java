// Generado por `bun run openapi` desde la especificación OpenAPI de la API: no lo edite.

package com.fiscalisto;

import com.fiscalisto.model.CollectionReminderList;
import com.fiscalisto.model.CollectionWhatsapp;
import com.fiscalisto.model.ListCollectionRemindersParams;
import com.fiscalisto.model.WhatsappCollectionReminderParams;

/**
 * Cuentas por cobrar: client.collectionReminders().
 */
public final class CollectionRemindersService {
    private final ApiClient api;

    CollectionRemindersService(ApiClient api) {
        this.api = api;
    }

    /**
     * Listar recordatorios de cobro
     * <p>
     * Con status upcoming (por omisión), como Próximos en la app: a quién le escribiría la cobranza automática en los próximos 14 días, con qué mensaje, qué facturas y cuánto, o por qué no le sale (reason); también con la cobranza apagada, para verlo antes de encenderla. Con not_sent, los que tocaban y no salieron, con por qué. Del RFC del emisor.
     * <p>
     * GET /v1/collection_reminders
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/list-collection-reminders
     */
    public CollectionReminderList list(ListCollectionRemindersParams params, RequestOptions options) {
        return api.request("GET", "/v1/collection_reminders", null, params, false, CollectionReminderList.class, options);
    }

    public CollectionReminderList list(ListCollectionRemindersParams params) {
        return list(params, null);
    }

    public CollectionReminderList list() {
        return list(null, null);
    }

    /**
     * Mandar un recordatorio por WhatsApp
     * <p>
     * Como «Mandar por WhatsApp» en Próximos: el recordatorio de un cliente sin correo pero con WhatsApp (reason whatsapp en GET /v1/collection_reminders). Fiscalisto no lo envía: contesta el enlace de WhatsApp con el mensaje escrito para que usted lo mande, y queda registrado como enviado (no vuelve a salir). En una empresa, lo hace la persona que creó la llave si puede enviar facturas (facturar:enviar).
     * <p>
     * POST /v1/collection_reminders/whatsapp
     * <p>
     * Vea https://fiscalisto.com/docs/api/referencia/cuentas-por-cobrar/whatsapp-collection-reminder
     */
    public CollectionWhatsapp whatsapp(WhatsappCollectionReminderParams params, RequestOptions options) {
        return api.request("POST", "/v1/collection_reminders/whatsapp", params, null, true, CollectionWhatsapp.class, options);
    }

    public CollectionWhatsapp whatsapp(WhatsappCollectionReminderParams params) {
        return whatsapp(params, null);
    }
}
