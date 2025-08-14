package com.example.payment.service;

import com.example.payment.domain.Payment;
import com.example.payment.dto.PaymentRequest;
import com.example.payment.dto.PaymentResponse;
import com.example.payment.repo.PaymentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {
	private final PaymentRepository paymentRepository;
	private final KafkaTemplate<String, Object> kafkaTemplate;
	private final String paymentTopic;

	public PaymentService(PaymentRepository paymentRepository, KafkaTemplate<String, Object> kafkaTemplate,
						 @Value("${app.kafka.topics.payment}") String paymentTopic) {
		this.paymentRepository = paymentRepository;
		this.kafkaTemplate = kafkaTemplate;
		this.paymentTopic = paymentTopic;
	}

	@Transactional
	public PaymentResponse process(PaymentRequest request) {
		Payment payment = new Payment();
		payment.setOrderId(request.getOrderId());
		payment.setAmount(request.getAmount());
		payment.setStatus("SUCCESS"); // simulate success
		Payment saved = paymentRepository.save(payment);

		Map<String, Object> event = new HashMap<>();
		event.put("event", "PAYMENT_SUCCESS");
		event.put("orderId", saved.getOrderId());
		event.put("paymentId", saved.getId());
		event.put("amount", saved.getAmount());
		kafkaTemplate.send(paymentTopic, event);

		PaymentResponse resp = new PaymentResponse();
		resp.setPaymentId(saved.getId());
		resp.setOrderId(saved.getOrderId());
		resp.setAmount(saved.getAmount());
		resp.setStatus(saved.getStatus());
		return resp;
	}
}