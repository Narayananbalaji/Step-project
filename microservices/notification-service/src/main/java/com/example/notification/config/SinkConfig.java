package com.example.notification.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import reactor.core.publisher.Sinks;

import java.util.Map;

@Configuration
public class SinkConfig {
	@Bean
	public Sinks.Many<Map> notificationSink() {
		return Sinks.many().multicast().onBackpressureBuffer();
	}

	private final Sinks.Many<Map> sink;

	@Value("${app.kafka.topics.order}")
	private String orderTopic;
	@Value("${app.kafka.topics.shipment}")
	private String shipmentTopic;
	@Value("${app.kafka.topics.inventory}")
	private String inventoryTopic;

	public SinkConfig(Sinks.Many<Map> sink) {
		this.sink = sink;
	}

	@KafkaListener(topics = "#{'${app.kafka.topics.order}'}", groupId = "notification-service-group")
	public void onOrder(Map event) { sink.tryEmitNext(event); }

	@KafkaListener(topics = "#{'${app.kafka.topics.shipment}'}", groupId = "notification-service-group")
	public void onShipment(Map event) { sink.tryEmitNext(event); }

	@KafkaListener(topics = "#{'${app.kafka.topics.inventory}'}", groupId = "notification-service-group")
	public void onInventory(Map event) { sink.tryEmitNext(event); }
}