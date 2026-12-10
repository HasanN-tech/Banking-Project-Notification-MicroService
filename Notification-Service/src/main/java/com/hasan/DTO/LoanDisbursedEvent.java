package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanDisbursedEvent {

	private String loanNumber;

	private Long customerId;

	private BigDecimal amount;
}