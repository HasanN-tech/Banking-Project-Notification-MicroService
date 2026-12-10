package com.hasan.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationResponse {

	private String notificationId;

	private String referenceId;

	private String status;

	private String eventType;

	private LocalDateTime createdAt;
}