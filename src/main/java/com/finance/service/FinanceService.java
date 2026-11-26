
package com.finance.service;

import com.finance.factory.TransactionFactory;
import com.finance.model.Transaction;
import com.finance.model.TransactionType;
import com.finance.repository.TransactionRepository;
import com.finance.strategy.BalanceStrategy;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class FinanceService {

  private final TransactionRepository repository;
  private final BalanceStrategy balanceStrategy;

  public FinanceService(
      TransactionRepository repository,
      BalanceStrategy balanceStrategy) {

    this.repository = repository;
    this.balanceStrategy = balanceStrategy;
  }

  public Transaction addTransaction(
      TransactionFactory factory,
      BigDecimal amount,
      String description) {

    Transaction transaction = factory.create(amount, description);
    repository.save(transaction);

    return transaction;
  }

  public List<Transaction> getAllTransactions() {
    return repository.findAll();
  }

  public boolean deleteTransaction(UUID id) {
    return repository.deleteById(id);
  }

  public BigDecimal getBalance() {
    return balanceStrategy.calculate(
        repository.findAll());
  }

  public BigDecimal getTotalIncome() {
    return repository.findAll().stream()
        .filter(t -> t.type() == TransactionType.INCOME)
        .map(Transaction::amount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  public BigDecimal getTotalExpenses() {
    return repository.findAll().stream()
        .filter(t -> t.type() == TransactionType.EXPENSE)
        .map(Transaction::amount)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }
}
