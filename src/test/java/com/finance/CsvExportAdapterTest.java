
package com.finance.adapter;

import com.finance.model.Transaction;
import com.finance.model.TransactionType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CsvExportAdapterTest {

  @TempDir
  Path tempDir;

  private final CsvExportAdapter adapter =
      new CsvExportAdapter();

  @Test
  void shouldExportEmptyTransactionList() throws Exception {
    Path file = tempDir.resolve("empty.csv");

    adapter.export(List.of(), file.toString());

    String content = Files.readString(file);

    assertEquals(
        "ID,TYPE,AMOUNT,DESCRIPTION,DATE\n",
        content
    );
  }

  @Test
  void shouldExportTransactionCorrectly() throws Exception {
    Path file = tempDir.resolve("transactions.csv");

    Transaction transaction = new Transaction(
        UUID.randomUUID(),
        TransactionType.INCOME,
        new BigDecimal("1500.00"),
        "Salary",
        LocalDate.of(2026, 11, 26)
    );

    adapter.export(List.of(transaction), file.toString());

    String content = Files.readString(file);

    assertTrue(content.contains("INCOME"));
    assertTrue(content.contains("1500.00"));
    assertTrue(content.contains("\"Salary\""));
    assertTrue(content.contains("2026-11-26"));
  }

  @Test
  void shouldEscapeQuotesInDescription() throws Exception {
    Path file = tempDir.resolve("quotes.csv");

    Transaction transaction = new Transaction(
        UUID.randomUUID(),
        TransactionType.EXPENSE,
        new BigDecimal("100"),
        "Food \"and\" drinks",
        LocalDate.of(2026, 11, 26)
    );

    adapter.export(List.of(transaction), file.toString());

    String content = Files.readString(file);

    assertTrue(content.contains("\"Food \"\"and\"\" drinks\""));
  }
}
