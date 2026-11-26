
package com.finance.ui;

import com.finance.adapter.TransactionExporter;
import com.finance.factory.ExpenseTransactionFactory;
import com.finance.factory.IncomeTransactionFactory;
import com.finance.model.Transaction;
import com.finance.service.FinanceService;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

  private final FinanceService service;
  private final TransactionExporter exporter;
  private final Scanner scanner = new Scanner(System.in);

  public ConsoleMenu(
      FinanceService service,
      TransactionExporter exporter) {
    this.service = service;
    this.exporter = exporter;
  }

  public void start() {
    boolean running = true;

    while (running) {
      System.out.println("\n===== PERSONAL FINANCE MANAGER =====");
      System.out.println("1. Add income");
      System.out.println("2. Add expense");
      System.out.println("3. Show transactions");
      System.out.println("4. Show total income");
      System.out.println("5. Show total expenses");
      System.out.println("6. Show balance");
      System.out.println("7. Delete transaction");
      System.out.println("8. Export to CSV");
      System.out.println("0. Exit");
      System.out.print("Choose option: ");

      String choice = scanner.nextLine();

      try {
        switch (choice) {
          case "1" -> addTransaction(true);
          case "2" -> addTransaction(false);
          case "3" -> showTransactions();
          case "4" -> System.out.println(
              "Income: " + service.getTotalIncome());
          case "5" -> System.out.println(
              "Expenses: " + service.getTotalExpenses());
          case "6" -> System.out.println(
              "Balance: " + service.getBalance());
          case "7" -> deleteTransaction();
          case "8" -> exportTransactions();
          case "0" -> {
            running = false;
            System.out.println("Goodbye!");
          }
          default -> System.out.println("Invalid option!");
        }
      } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
      }
    }
  }

  private void addTransaction(boolean income) {
    System.out.print("Enter amount: ");
    BigDecimal amount = new BigDecimal(scanner.nextLine());

    System.out.print("Enter description: ");
    String description = scanner.nextLine();

    var factory = income
        ? new IncomeTransactionFactory()
        : new ExpenseTransactionFactory();

    service.addTransaction(factory, amount, description);

    System.out.println("Transaction added successfully!");
  }

  private void showTransactions() {
    List<Transaction> transactions = service.getAllTransactions();

    if (transactions.isEmpty()) {
      System.out.println("No transactions found.");
      return;
    }

    for (int i = 0; i < transactions.size(); i++) {
      Transaction t = transactions.get(i);

      System.out.println(
          (i + 1) + ". " +
              t.type() + " | " +
              t.amount() + " | " +
              t.description() + " | " +
              t.date() + " | ID: " + t.id()
      );
    }
  }

  private void deleteTransaction() {
    showTransactions();

    List<Transaction> transactions = service.getAllTransactions();

    if (transactions.isEmpty()) {
      return;
    }

    System.out.print("Enter transaction number: ");
    int number = Integer.parseInt(scanner.nextLine());

    if (number < 1 || number > transactions.size()) {
      System.out.println("Invalid transaction number!");
      return;
    }

    boolean deleted = service.deleteTransaction(
        transactions.get(number - 1).id());

    System.out.println(deleted
        ? "Transaction deleted!"
        : "Transaction not found!");
  }

  private void exportTransactions() {
    try {
      exporter.export(
          service.getAllTransactions(),
          "transactions.csv");

      System.out.println("Export completed: transactions.csv");
    } catch (IOException e) {
      System.out.println("Export error: " + e.getMessage());
    }
  }
}
