package com.hasan.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.hasan.DTO.CustomerResponse;
import com.hasan.DTO.LoanEvent;
import com.hasan.DTO.NotificationRequest;
import com.hasan.client.CustomerClient;
import com.hasan.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class LoanDisbursedConsumer {

	private final NotificationService notificationService;

	private final CustomerClient customerClient;

	@KafkaListener(topics = "loan-disbursed", groupId = "notification-group")
	public void consume(LoanEvent event) {

		try {

			CustomerResponse customer = customerClient.getCustomer(event.getCustomerId());

			NotificationRequest request = new NotificationRequest();

			request.setCustomerId(event.getCustomerId());

			request.setReferenceId(event.getLoanNumber());

			request.setEventType("LOAN_DISBURSED");

			request.setRecipient(customer.getEmail());

			request.setSubject("Loan Disbursed");

			request.setMessage("Loan Amount Rs." + event.getAmount() + " credited successfully.");

			notificationService.sendEmail(request);

		} catch (Exception ex) {

			log.error("Loan Disbursement Notification Failed", ex);
		}
	}
}