
package com.finance.factory;

import com.finance.model.TransactionType;

public class IncomeTransactionFactory extends TransactionFactory {

  @Override
  public TransactionType getType() {
    return TransactionType.INCOME;
  }
}
