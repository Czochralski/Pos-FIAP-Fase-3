package com.czo.events;

/**
 * Nomes da topologia do RabbitMQ, compartilhados pelo produtor e pelos consumidores.
 */
public final class MensageriaConstantes {

    public static final String EXCHANGE = "consultas.exchange";
    public static final String DLX = "consultas.dlx";

    public static final String RK_CRIADA = "consulta.criada";
    public static final String RK_EDITADA = "consulta.editada";
    public static final String RK_CANCELADA = "consulta.cancelada";
    public static final String RK_TODAS = "consulta.*";

    public static final String FILA_NOTIFICACAO = "notificacao.consultas.queue";
    public static final String FILA_NOTIFICACAO_DLQ = "notificacao.consultas.dlq";

    public static final String FILA_HISTORICO = "historico.consultas.queue";
    public static final String FILA_HISTORICO_DLQ = "historico.consultas.dlq";

    private MensageriaConstantes() {
    }
}
