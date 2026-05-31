public class MarketData {
     private final FmpApiFetcher fetcher = new FmpApiFetcher();

    // Save Income Statement
    public void saveIncomeStatement(String symbol) {
        try {
            String json = fetcher.fetchIncomeStatement(symbol);
            if (json != null) {
                JsonFileManager.saveJson(symbol + "_income.json", json);
                System.out.println("Saved: " + symbol + "_income.json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Save Balance Sheet
    public void saveBalanceSheet(String symbol) {
        try {
            String json = fetcher.fetchBalanceSheet(symbol);
            if (json != null) {
                JsonFileManager.saveJson(symbol + "_balance.json", json);
                System.out.println("Saved: " + symbol + "_balance.json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Save Cash Flow
    public void saveCashFlow(String symbol) {
        try {
            String json = fetcher.fetchCashFlow(symbol);
            if (json != null) {
                JsonFileManager.saveJson(symbol + "_cashflow.json", json);
                System.out.println("Saved: " + symbol + "_cashflow.json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void saveGeneraNews() {
        try {
            String json = fetcher.fetchGeneralNews();
            if (json != null) {
                JsonFileManager.saveJson("GeneraNews.json", json);
                System.out.println("Saved: GeneraNews.json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void savePresNews() {
        try {
            String json = fetcher.fetchPresNews();
            if (json != null) {
                JsonFileManager.saveJson("PresNews.json", json);
                System.out.println("PresNews.json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void saveStockNews() {
        try {
            String json = fetcher.fetchStockNews();
            if (json != null) {
                JsonFileManager.saveJson("StockNews.json", json);
                System.out.println("StockNews.json");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void saveAll(String symbol) {
        saveIncomeStatement(symbol);
        saveBalanceSheet(symbol);
        saveCashFlow(symbol);
}
}
