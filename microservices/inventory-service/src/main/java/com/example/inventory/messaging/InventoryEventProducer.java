package com.example.inventory.messaging;

import com.example.inventory.events.DomainEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class InventoryEventProducer {
	private static final Logger log = LoggerFactory.getLogger(InventoryEventProducer.class);

	private final KafkaTemplate<String, Object> kafkaTemplate;
	private final String inventoryTopic;

	public InventoryEventProducer(KafkaTemplate<String, Object> kafkaTemplate,
								 @Value("${app.kafka.topics.inventory}") String inventoryTopic) {
		this.kafkaTemplate = kafkaTemplate;
		this.inventoryTopic = inventoryTopic;
	}

	public void sendEvent(DomainEvent event) {
		log.info("Publishing inventory event: {}", event.getType());
		kafkaTemplate.send(inventoryTopic, event);
	}
}