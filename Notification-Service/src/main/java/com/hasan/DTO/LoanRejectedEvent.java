package com.hasan.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanRejectedEvent {

	private String loanNumber;

	private Long customerId;

	private String reason;
}