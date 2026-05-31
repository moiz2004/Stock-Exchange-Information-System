public class BalanceSheet {
    private String date;
    private long totalAssets;
    private long totalLiabilities;
    private long totalEquity;
    private long cashAndCashEquivalents;

    // Getters and Setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public long getTotalAssets() { return totalAssets; }
    public void setTotalAssets(long totalAssets) { this.totalAssets = totalAssets; }

    public long getTotalLiabilities() { return totalLiabilities; }
    public void setTotalLiabilities(long totalLiabilities) { this.totalLiabilities = totalLiabilities; }

    public long getTotalEquity() { return totalEquity; }
    public void setTotalEquity(long totalEquity) { this.totalEquity = totalEquity; }

    public long getCashAndCashEquivalents() { return cashAndCashEquivalents; }
    public void setCashAndCashEquivalents(long cashAndCashEquivalents) { this.cashAndCashEquivalents = cashAndCashEquivalents; }

}
