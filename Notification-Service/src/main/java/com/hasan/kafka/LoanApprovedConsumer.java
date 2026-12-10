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
public class LoanApprovedConsumer {

	private final NotificationService notificationService;

	private final CustomerClient customerClient;

	@KafkaListener(topics = "loan-approved", groupId = "notification-group")
	public void consume(LoanEvent event) {

		try {

			log.info("Received Loan Approved Event : {}", event.getLoanNumber());

			CustomerResponse customer = customerClient.getCustomer(event.getCustomerId());

			NotificationRequest request = new NotificationRequest();

			request.setCustomerId(event.getCustomerId());

			request.setReferenceId(event.getLoanNumber());

			request.setEventType("LOAN_APPROVED");

			request.setRecipient(customer.getEmail());

			request.setSubject("Loan Approved");

			request.setMessage("Congratulations " + customer.getFirstName() + ", Your Loan " + event.getLoanNumber()
					+ " for Rs." + event.getAmount() + " has been approved.");

			notificationService.sendEmail(request);

			log.info("Notification sent successfully");

		} catch (Exception ex) {

			log.error("Failed to process loan approval event", ex);
		}
	}
}