
package com.finance.repository;

import com.finance.model.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InMemoryTransactionRepository
    implements TransactionRepository {

  private final List<Transaction> transactions = new ArrayList<>();

  @Override
  public void save(Transaction transaction) {
    transactions.add(transaction);
  }

  @Override
  public List<Transaction> findAll() {
    return new ArrayList<>(transactions);
  }

  @Override
  public boolean deleteById(UUID id) {
    return transactions.removeIf(
        transaction -> transaction.id().equals(id)
    );
  }
}
