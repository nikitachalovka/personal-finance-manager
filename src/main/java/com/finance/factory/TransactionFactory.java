
package com.finance.factory;

import com.finance.model.Transaction;
import com.finance.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public abstract class TransactionFactory {

  public abstract TransactionType getType();

  public Transaction create(BigDecimal amount, String description) {
    return new Transaction(
        UUID.randomUUID(),
        getType(),
        amount,
        description,
        LocalDate.now()
    );
  }
}
