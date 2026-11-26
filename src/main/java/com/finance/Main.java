
package com.finance;

import com.finance.adapter.CsvExportAdapter;
import com.finance.repository.InMemoryTransactionRepository;
import com.finance.service.FinanceService;
import com.finance.strategy.StandardBalanceStrategy;
import com.finance.ui.ConsoleMenu;

public class Main {

  public static void main(String[] args) {

    var repository = new InMemoryTransactionRepository();

    var strategy = new StandardBalanceStrategy();

    var service = new FinanceService(
        repository,
        strategy
    );

    var exporter = new CsvExportAdapter();

    var menu = new ConsoleMenu(service, exporter);

    menu.start();
  }
}
