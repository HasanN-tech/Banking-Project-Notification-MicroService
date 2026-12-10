package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanApprovedEvent {

	private String loanNumber;

	private Long customerId;

	private BigDecimal loanAmount;
}
