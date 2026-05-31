
public class IncomeStatement {
    private String date;
    private long revenue;
    private long netIncome;
    private long grossProfit;
    private long operatingIncome;

    // Getters and Setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public long getRevenue() { return revenue; }
    public void setRevenue(long revenue) { this.revenue = revenue; }

    public long getNetIncome() { return netIncome; }
    public void setNetIncome(long netIncome) { this.netIncome = netIncome; }

    public long getGrossProfit() { return grossProfit; }
    public void setGrossProfit(long grossProfit) { this.grossProfit = grossProfit; }

    public long getOperatingIncome() { return operatingIncome; }
    public void setOperatingIncome(long operatingIncome) { this.operatingIncome = operatingIncome; }
}
