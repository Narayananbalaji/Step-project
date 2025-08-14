package com.example.notification.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.time.Duration;
import java.util.Map;

@RestController
public class NotificationController {
	private final Sinks.Many<Map> sink;

	public NotificationController(Sinks.Many<Map> sink) {
		this.sink = sink;
	}

	@GetMapping(path = "/api/notifications/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public Flux<Map> stream() {
		return sink.asFlux().replay(0).autoConnect().delayElements(Duration.ofMillis(10));
	}
}