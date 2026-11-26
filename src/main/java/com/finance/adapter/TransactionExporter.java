
package com.finance.adapter;

import com.finance.model.Transaction;
import java.io.IOException;
import java.util.List;

public interface TransactionExporter {
  void export(List<Transaction> transactions, String fileName)
      throws IOException;
}
