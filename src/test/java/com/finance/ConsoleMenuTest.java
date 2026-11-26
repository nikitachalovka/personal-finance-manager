
package com.finance.ui;

import com.finance.adapter.TransactionExporter;
import com.finance.repository.InMemoryTransactionRepository;
import com.finance.service.FinanceService;
import com.finance.strategy.StandardBalanceStrategy;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleMenuTest {

  private String runMenu(String input) {
    return runMenu(input, (transactions, fileName) -> {});
  }

  private String runMenu(
      String input,
      TransactionExporter exporter) {

    var oldIn = System.in;
    var oldOut = System.out;

    var output = new ByteArrayOutputStream();

    try {
      System.setIn(new ByteArrayInputStream(
          input.getBytes(StandardCharsets.UTF_8)));

      System.setOut(new PrintStream(output));

      var repository = new InMemoryTransactionRepository();

      var service = new FinanceService(
          repository,
          new StandardBalanceStrategy());

      var menu = new ConsoleMenu(service, exporter);

      menu.start();

      return output.toString(StandardCharsets.UTF_8);

    } finally {
      System.setIn(oldIn);
      System.setOut(oldOut);
    }
  }

  @Test
  void shouldExitMenu() {
    String output = runMenu("0\n");

    assertTrue(output.contains("Goodbye!"));
  }

  @Test
  void shouldHandleInvalidOption() {
    String output = runMenu("99\n0\n");

    assertTrue(output.contains("Invalid option!"));
  }

  @Test
  void shouldAddIncomeAndExpense() {
    String output = runMenu(
        "1\n10000\nSalary\n" +
            "2\n3500\nFood\n" +
            "4\n5\n6\n0\n");

    assertTrue(output.contains("Transaction added successfully!"));
    assertTrue(output.contains("Income: 10000"));
    assertTrue(output.contains("Expenses: 3500"));
    assertTrue(output.contains("Balance: 6500"));
  }

  @Test
  void shouldShowEmptyTransactions() {
    String output = runMenu("3\n0\n");

    assertTrue(output.contains("No transactions found."));
  }

  @Test
  void shouldDeleteTransaction() {
    String output = runMenu(
        "1\n1000\nSalary\n" +
            "7\n1\n" +
            "0\n");

    assertTrue(output.contains("Transaction deleted!"));
  }

  @Test
  void shouldHandleInvalidTransactionNumber() {
    String output = runMenu(
        "1\n1000\nSalary\n" +
            "7\n99\n" +
            "0\n");

    assertTrue(output.contains("Invalid transaction number!"));
  }

  @Test
  void shouldExportTransactions() {
    String output = runMenu("8\n0\n");

    assertTrue(output.contains(
        "Export completed: transactions.csv"));
  }

  @Test
  void shouldHandleExportError() {
    TransactionExporter failingExporter =
        (transactions, fileName) -> {
          throw new IOException("Test error");
        };

    String output = runMenu("8\n0\n", failingExporter);

    assertTrue(output.contains("Export error: Test error"));
  }

  @Test
  void shouldHandleInvalidAmount() {
    String output = runMenu(
        "1\nabc\nSalary\n0\n");

    assertTrue(output.contains("Error:"));
  }
}
