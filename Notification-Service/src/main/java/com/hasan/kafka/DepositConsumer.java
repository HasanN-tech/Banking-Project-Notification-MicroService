package com.hasan.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.hasan.DTO.NotificationRequest;
import com.hasan.DTO.TransactionEvent;
import com.hasan.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class DepositConsumer {

	private final NotificationService service;

	@KafkaListener(topics = "money-deposit", groupId = "notification-group")
	public void consume(TransactionEvent event) {

		log.info("Deposit Event Received : {}", event);

		NotificationRequest request = new NotificationRequest();

		request.setReferenceId(event.getTransactionReference());

		request.setEventType("MONEY_DEPOSITED");

		request.setRecipient("test@gmail.com"); // temporary

		request.setSubject("Money Deposited");

		request.setMessage("Amount Rs." + event.getAmount() + " credited successfully.");

		service.sendEmail(request);
	}
}