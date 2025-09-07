package com.example.dtp.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.Instant;

public record TransactionEvent(
        @NotBlank String txnId,
        @NotBlank String accountId,
        @NotNull BigDecimal amount,
        @NotBlank String currency,
        @NotNull Instant timestamp,
        String merchant,
        String category
) {}
