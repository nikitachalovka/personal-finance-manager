
package com.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record Transaction(
    UUID id,
    TransactionType type,
    BigDecimal amount,
    String description,
    LocalDate date
) {
  public Transaction {
    if (id == null || type == null || amount == null
        || description == null || date == null) {
      throw new IllegalArgumentException("Fields cannot be null");
    }

    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException(
          "Amount must be greater than zero");
    }

    if (description.isBlank()) {
      throw new IllegalArgumentException(
          "Description cannot be empty");
    }
  }
}
