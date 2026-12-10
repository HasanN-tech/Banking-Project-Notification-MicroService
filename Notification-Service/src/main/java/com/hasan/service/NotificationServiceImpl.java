package com.hasan.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hasan.DTO.NotificationRequest;
import com.hasan.DTO.NotificationResponse;
import com.hasan.document.Notification;
import com.hasan.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

	private final NotificationRepository repository;

	private final EmailService emailService;

	@Override
	public NotificationResponse sendEmail(NotificationRequest request) {

		emailService.sendEmail(request.getRecipient(), request.getSubject(), request.getMessage());

		return saveNotification(request);
	}

	@Override
	public NotificationResponse saveNotification(NotificationRequest request) {

		Notification notification = Notification.builder().customerId(request.getCustomerId())
				.referenceId(request.getReferenceId()).eventType(request.getEventType())
				.recipient(request.getRecipient()).subject(request.getSubject()).message(request.getMessage())
				.status("SENT").createdAt(LocalDateTime.now()).build();

		return convertToResponse(repository.save(notification));
	}

	@Override
	public NotificationResponse sendSms(NotificationRequest request) {

//		Notification notification = Notification.builder().customerId(request.getCustomerId())
//				.referenceId(request.getReferenceId()).eventType(request.getEventType())
//				.recipient(request.getRecipient()).subject(request.getSubject()).message(request.getMessage())
//				.status("SENT").createdAt(LocalDateTime.now()).build();
//
//		Notification saved = repository.save(notification);
//
//		return convertToResponse(saved);
		return saveNotification(request);
	}

	@Override
	public List<NotificationResponse> getCustomerNotifications(Long customerId) {

		return repository.findByCustomerId(customerId).stream().map(this::convertToResponse)
				.collect(Collectors.toList());
	}

	private NotificationResponse convertToResponse(Notification notification) {

		return NotificationResponse.builder().notificationId(notification.getId())
				.referenceId(notification.getReferenceId()).status(notification.getStatus())
				.eventType(notification.getEventType()).createdAt(notification.getCreatedAt()).build();
	}
}