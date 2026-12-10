package com.hasan.service;

import java.util.List;

import com.hasan.DTO.NotificationRequest;
import com.hasan.DTO.NotificationResponse;

public interface NotificationService {

	NotificationResponse sendEmail(NotificationRequest request);

	NotificationResponse sendSms(NotificationRequest request);

	NotificationResponse saveNotification(NotificationRequest request);

	List<NotificationResponse> getCustomerNotifications(Long customerId);
}