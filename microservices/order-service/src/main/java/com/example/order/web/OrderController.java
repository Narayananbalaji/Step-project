package com.example.order.web;

import com.example.order.dto.CreateOrderRequest;
import com.example.order.dto.OrderResponse;
import com.example.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@PostMapping
	public ResponseEntity<OrderResponse> create(@RequestBody CreateOrderRequest request) {
		return ResponseEntity.ok(orderService.createOrder(request));
	}

	@PostMapping("/{orderId}/status/{status}")
	public ResponseEntity<OrderResponse> updateStatus(@PathVariable Long orderId, @PathVariable String status) {
		return ResponseEntity.ok(orderService.updateStatus(orderId, status));
	}

	@GetMapping("/slots")
	public ResponseEntity<List<String>> slots(@RequestParam String date) {
		return ResponseEntity.ok(orderService.listTwoHourSlots(LocalDate.parse(date)));
	}

	@PostMapping("/{orderId}/return")
	public ResponseEntity<OrderResponse> requestReturn(@PathVariable Long orderId) {
		return ResponseEntity.ok(orderService.requestReturn(orderId));
	}

	@PostMapping("/{orderId}/replacement")
	public ResponseEntity<OrderResponse> requestReplacement(@PathVariable Long orderId) {
		return ResponseEntity.ok(orderService.requestReplacement(orderId));
	}
}