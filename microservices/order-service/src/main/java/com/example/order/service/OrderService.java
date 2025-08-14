package com.example.order.service;

import com.example.order.domain.Order;
import com.example.order.domain.OrderItem;
import com.example.order.dto.CreateOrderRequest;
import com.example.order.dto.OrderResponse;
import com.example.order.repo.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
	private final OrderRepository orderRepository;
	private final KafkaTemplate<String, Object> kafkaTemplate;
	private final String orderTopic;

	public OrderService(OrderRepository orderRepository, KafkaTemplate<String, Object> kafkaTemplate,
					   @Value("${app.kafka.topics.order}") String orderTopic) {
		this.orderRepository = orderRepository;
		this.kafkaTemplate = kafkaTemplate;
		this.orderTopic = orderTopic;
	}

	@Transactional
	public OrderResponse createOrder(CreateOrderRequest request) {
		validateTwoHourSlot(request.getTimeSlotStart(), request.getTimeSlotEnd());
		Order order = new Order();
		order.setCustomerId(request.getCustomerId());
		order.setStatus("CREATED");
		order.setDeliveryDate(request.getDeliveryDate());
		order.setTimeSlotStart(request.getTimeSlotStart());
		order.setTimeSlotEnd(request.getTimeSlotEnd());
		order.setItems(request.getItems().stream().map(i -> {
			OrderItem oi = new OrderItem();
			oi.setOrder(order);
			oi.setSku(i.getSku());
			oi.setQuantity(i.getQuantity());
			oi.setPrice(i.getPrice());
			return oi;
		}).collect(Collectors.toList()));
		order.setTotalAmount(order.getItems().stream()
				.map(oi -> oi.getPrice().multiply(new BigDecimal(oi.getQuantity())))
				.reduce(BigDecimal.ZERO, BigDecimal::add));
		Order saved = orderRepository.save(order);

		Map<String, Object> payload = new HashMap<>();
		payload.put("event", "ORDER_CREATED");
		payload.put("orderId", saved.getId());
		payload.put("customerId", saved.getCustomerId());
		payload.put("items", request.getItems());
		payload.put("deliveryDate", saved.getDeliveryDate());
		payload.put("timeSlotStart", saved.getTimeSlotStart());
		payload.put("timeSlotEnd", saved.getTimeSlotEnd());
		payload.put("totalAmount", saved.getTotalAmount());
		kafkaTemplate.send(orderTopic, payload);

		return toResponse(saved);
	}

	@Transactional
	public OrderResponse updateStatus(Long orderId, String status) {
		Order order = orderRepository.findById(orderId).orElseThrow();
		order.setStatus(status);
		Order saved = orderRepository.save(order);

		Map<String, Object> event = new HashMap<>();
		event.put("event", "ORDER_STATUS_UPDATED");
		event.put("orderId", saved.getId());
		event.put("status", saved.getStatus());
		kafkaTemplate.send(orderTopic, event);

		return toResponse(saved);
	}

	public List<String> listTwoHourSlots(LocalDate date) {
		List<String> slots = new ArrayList<>();
		LocalTime time = LocalTime.of(8, 0);
		while (!time.isAfter(LocalTime.of(20, 0))) {
			LocalTime end = time.plusHours(2);
			slots.add(time + "-" + end);
			time = end;
		}
		return slots;
	}

	@Transactional
	public OrderResponse requestReturn(Long orderId) {
		return updateStatus(orderId, "RETURN_REQUESTED");
	}

	@Transactional
	public OrderResponse requestReplacement(Long orderId) {
		return updateStatus(orderId, "REPLACEMENT_REQUESTED");
	}

	private void validateTwoHourSlot(LocalTime start, LocalTime end) {
		if (start == null || end == null) throw new IllegalArgumentException("Time slot required");
		if (!start.plusHours(2).equals(end)) throw new IllegalArgumentException("Slot must be 2 hours");
	}

	private OrderResponse toResponse(Order order) {
		OrderResponse response = new OrderResponse();
		response.setOrderId(order.getId());
		response.setStatus(order.getStatus());
		response.setTotalAmount(order.getTotalAmount());
		response.setDeliveryDate(order.getDeliveryDate());
		response.setTimeSlotStart(order.getTimeSlotStart());
		response.setTimeSlotEnd(order.getTimeSlotEnd());
		response.setItems(order.getItems().stream().map(oi -> {
			OrderResponse.Item item = new OrderResponse.Item();
			item.setSku(oi.getSku());
			item.setQuantity(oi.getQuantity());
			item.setPrice(oi.getPrice());
			return item;
		}).collect(Collectors.toList()));
		return response;
	}
}