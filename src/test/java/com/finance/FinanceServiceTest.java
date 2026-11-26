
package com.finance;

import com.finance.factory.ExpenseTransactionFactory;
import com.finance.factory.IncomeTransactionFactory;
import com.finance.repository.InMemoryTransactionRepository;
import com.finance.service.FinanceService;
import com.finance.strategy.StandardBalanceStrategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FinanceServiceTest {

  private FinanceService service;

  @BeforeEach
  void setUp() {
    service = new FinanceService(
        new InMemoryTransactionRepository(),
        new StandardBalanceStrategy()
    );
  }

  @Test
  void shouldAddIncome() {
    service.addTransaction(
        new IncomeTransactionFactory(),
        new BigDecimal("1000"),
        "Salary"
    );

    assertEquals(
        new BigDecimal("1000"),
        service.getTotalIncome()
    );
  }

  @Test
  void shouldAddExpense() {
    service.addTransaction(
        new ExpenseTransactionFactory(),
        new BigDecimal("200"),
        "Food"
    );

    assertEquals(
        new BigDecimal("200"),
        service.getTotalExpenses()
    );
  }

  @Test
  void shouldCalculateCorrectBalance() {
    service.addTransaction(
        new IncomeTransactionFactory(),
        new BigDecimal("1500"),
        "Salary"
    );

    service.addTransaction(
        new ExpenseTransactionFactory(),
        new BigDecimal("500"),
        "Rent"
    );

    assertEquals(
        new BigDecimal("1000"),
        service.getBalance()
    );
  }

  @Test
  void shouldDeleteTransaction() {
    var transaction = service.addTransaction(
        new IncomeTransactionFactory(),
        new BigDecimal("100"),
        "Gift"
    );

    assertTrue(service.deleteTransaction(transaction.id()));

    assertEquals(BigDecimal.ZERO, service.getBalance());
  }

  @Test
  void shouldRejectNegativeAmount() {
    assertThrows(
        IllegalArgumentException.class,
        () -> service.addTransaction(
            new IncomeTransactionFactory(),
            new BigDecimal("-100"),
            "Invalid income"
        )
    );
  }

  @Test
  void shouldReturnZeroBalanceWhenNoTransactions() {
    assertEquals(BigDecimal.ZERO, service.getBalance());
  }
}
