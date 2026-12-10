package com.hasan.document;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "notification")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    private String id;

    private String referenceId;

    private Long customerId;

    private String eventType;

    private String notificationType;

    private String recipient;

    private String subject;

    private String message;

    private String status;

    private LocalDateTime createdAt;
}