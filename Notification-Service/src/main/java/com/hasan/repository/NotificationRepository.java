package com.hasan.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.hasan.document.Notification;

@Repository
public interface NotificationRepository extends MongoRepository<Notification, String> {

	List<Notification> findByCustomerId(Long customerId);

	List<Notification> findByReferenceId(String referenceId);

}