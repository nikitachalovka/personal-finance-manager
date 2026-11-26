
package com.finance.strategy;

import com.finance.model.Transaction;
import com.finance.model.TransactionType;

import java.math.BigDecimal;
import java.util.List;

public class StandardBalanceStrategy implements BalanceStrategy {

  @Override
  public BigDecimal calculate(List<Transaction> transactions) {

    BigDecimal income = transactions.stream()
        .filter(t -> t.type() == TransactionType.INCOME)
        .map(Transaction::amount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    BigDecimal expenses = transactions.stream()
        .filter(t -> t.type() == TransactionType.EXPENSE)
        .map(Transaction::amount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    return income.subtract(expenses);
  }
}
