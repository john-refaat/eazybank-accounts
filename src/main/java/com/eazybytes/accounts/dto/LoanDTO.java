package com.eazybytes.accounts.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Author: john
 * Date: 12/8/26
 */
@Schema(name = "Loan", description = "Loan details")
public record LoanDTO(
        String loanNumber,
        String phoneNumber,
        String loanType,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal totalLoan,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal amountPaid,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal outstandingAmount
) {}
