package br.edu.facens.trilhaia.core.treinamento.adapter;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Topologia mínima para receber eventos de andamento do RF05. */
@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "treinamento.exchange";
    public static final String FILA_STATUS = "core.treinamento.status";
    public static final String CHAVE_STATUS = "treinamento.status";

    @Bean
    DirectExchange exchangeTreinamento() { return new DirectExchange(EXCHANGE, true, false); }

    @Bean
    Queue filaStatusTreinamento() { return QueueBuilder.durable(FILA_STATUS).build(); }

    @Bean
    Binding bindingStatusTreinamento(Queue filaStatusTreinamento, DirectExchange exchangeTreinamento) {
        return BindingBuilder.bind(filaStatusTreinamento).to(exchangeTreinamento).with(CHAVE_STATUS);
    }
}
