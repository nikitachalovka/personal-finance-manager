
package com.finance.strategy;

import com.finance.model.Transaction;
import java.math.BigDecimal;
import java.util.List;

public interface BalanceStrategy {
  BigDecimal calculate(List<Transaction> transactions);
}
