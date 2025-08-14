package com.example.order.messaging;

import com.example.order.service.OrderService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentEventListener {
	private final OrderService orderService;

	public PaymentEventListener(OrderService orderService) {
		this.orderService = orderService;
	}

	@KafkaListener(topics = "#{'${app.kafka.topics.payment}'}", groupId = "order-service-group")
	public void onPaymentEvent(Map event) {
		Object type = event.get("event");
		if (type != null && type.toString().equals("PAYMENT_SUCCESS")) {
			Long orderId = Long.valueOf(event.get("orderId").toString());
			orderService.updateStatus(orderId, "PAID");
		}
	}
}