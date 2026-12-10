package com.hasan.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.hasan.DTO.NotificationRequest;
import com.hasan.DTO.TransactionEvent;
import com.hasan.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WithdrawConsumer {

	private final NotificationService service;

	@KafkaListener(topics = "money-withdraw", groupId = "notification-group")
	public void consume(TransactionEvent event) {

		NotificationRequest request = new NotificationRequest();

		request.setReferenceId(event.getTransactionReference());

		request.setEventType("MONEY_WITHDRAWN");

		request.setRecipient("test@gmail.com");

		request.setSubject("Money Withdrawn");

		request.setMessage("Amount Rs." + event.getAmount() + " debited successfully.");

		service.sendEmail(request);
	}
}