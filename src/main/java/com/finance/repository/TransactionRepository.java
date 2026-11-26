
package com.finance.repository;

import com.finance.model.Transaction;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository {

  void save(Transaction transaction);

  List<Transaction> findAll();

  boolean deleteById(UUID id);
}
