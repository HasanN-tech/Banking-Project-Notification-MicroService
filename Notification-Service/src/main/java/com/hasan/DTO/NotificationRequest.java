package com.hasan.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest {

	private Long customerId;

	private String referenceId;

	private String eventType;

	private String recipient;

	private String subject;

	private String message;
}