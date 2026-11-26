
package com.finance.adapter;

import com.finance.model.Transaction;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvExportAdapter implements TransactionExporter {

  @Override
  public void export(List<Transaction> transactions, String fileName)
      throws IOException {

    StringBuilder csv = new StringBuilder();
    csv.append("ID,TYPE,AMOUNT,DESCRIPTION,DATE\n");

    for (Transaction t : transactions) {
      String description = t.description()
          .replace("\"", "\"\"");

      csv.append(t.id()).append(",")
          .append(t.type()).append(",")
          .append(t.amount()).append(",")
          .append("\"").append(description).append("\"").append(",")
          .append(t.date()).append("\n");
    }

    Files.writeString(Path.of(fileName), csv.toString());
  }
}
