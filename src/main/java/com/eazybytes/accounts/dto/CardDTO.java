package com.eazybytes.accounts.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Author: john
 * Date: 12/8/26
 */
@Schema(name = "Card", description = "Card details")
public record CardDTO(
        String cardNumber,
        String phoneNumber,
        String cardType,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal totalLimit,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal amountUsed,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal availableAmount
) {}

