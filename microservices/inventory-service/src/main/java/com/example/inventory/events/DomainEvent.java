package com.example.inventory.events;

import java.time.Instant;
import java.util.Map;

public class DomainEvent {
	private String id;
	private String type;
	private Instant timestamp;
	private Map<String, Object> data;

	public DomainEvent() {}

	public DomainEvent(String id, String type, Instant timestamp, Map<String, Object> data) {
		this.id = id;
		this.type = type;
		this.timestamp = timestamp;
		this.data = data;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Instant getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}

	public Map<String, Object> getData() {
		return data;
	}

	public void setData(Map<String, Object> data) {
		this.data = data;
	}
}