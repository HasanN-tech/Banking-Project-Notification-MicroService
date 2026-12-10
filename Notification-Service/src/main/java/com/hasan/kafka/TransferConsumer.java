package com.hasan.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.hasan.DTO.NotificationRequest;
import com.hasan.DTO.TransactionEvent;
import com.hasan.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransferConsumer {

	private final NotificationService service;

	@KafkaListener(topics = "money-transfer", groupId = "notification-group")
	public void consume(TransactionEvent event) {

		NotificationRequest request = new NotificationRequest();

		request.setReferenceId(event.getTransactionReference());

		request.setEventType("MONEY_TRANSFER");

		request.setRecipient("test@gmail.com");

		request.setSubject("Money Transfer");

		request.setMessage("Amount Rs." + event.getAmount() + " transferred successfully.");

		service.sendEmail(request);
	}
}