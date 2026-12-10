package com.hasan.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hasan.DTO.NotificationRequest;
import com.hasan.DTO.NotificationResponse;
import com.hasan.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

	private final NotificationService service;

	@PostMapping("/email")
	public ResponseEntity<NotificationResponse> sendEmail(@RequestBody NotificationRequest request){
		return new ResponseEntity<NotificationResponse>(service.sendEmail(request),HttpStatus.CREATED);
	}
	
	@PostMapping("/sms")
	public ResponseEntity<NotificationResponse> sendSMS(@RequestBody NotificationRequest request){
		return new ResponseEntity<NotificationResponse>(service.sendSms(request),HttpStatus.CREATED);
	}
	
	@PostMapping("/notify")
	public ResponseEntity<NotificationResponse> sendNotification(@RequestBody NotificationRequest request){
		return new ResponseEntity<NotificationResponse>(service.saveNotification(request),HttpStatus.CREATED);
	}
	
	@GetMapping("/customer/{customerId}")
	public List<NotificationResponse> getCustomerNotifications(@PathVariable Long customerId) {
		return service.getCustomerNotifications(customerId);
	}
}