
package com.finance.factory;

import com.finance.model.TransactionType;

public class ExpenseTransactionFactory extends TransactionFactory {

  @Override
  public TransactionType getType() {
    return TransactionType.EXPENSE;
  }
}
