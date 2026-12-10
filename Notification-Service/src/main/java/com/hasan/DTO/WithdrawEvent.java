package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WithdrawEvent {

	private String transactionReference;

	private Long customerId;

	private String accountNumber;

	private BigDecimal amount;
}
