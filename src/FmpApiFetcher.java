import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class FmpApiFetcher {
    private final String apiKey;
    private static final String BASE_URL = "https://financialmodelingprep.com/stable";
    

    public FmpApiFetcher() {
            this.apiKey = "GINaiLgvJsPZn4A6XaVCSo2DDsJWgENV";
    }
    
    public boolean hasValidApiKey() {
        return this.apiKey != null && !this.apiKey.equals("Use your API Key") && !this.apiKey.trim().isEmpty();
    }
    

    public String fetchIncomeStatement(String symbol) {
        String endpoint = BASE_URL + "/income-statement?symbol=" + symbol + "&apikey=" + apiKey;
        return makeHttpRequest(endpoint);
    }
    

    public String fetchBalanceSheet(String symbol) {
        String endpoint = BASE_URL + "/balance-sheet-statement?symbol=" + symbol + "&apikey=" + apiKey;
        return makeHttpRequest(endpoint);
    }
    

    public String fetchCashFlow(String symbol) {
        String endpoint = BASE_URL + "/cash-flow-statement?symbol=" + symbol + "&apikey=" + apiKey;
        return makeHttpRequest(endpoint);
    }
    public String fetchGeneralNews(){
    String endpoint = BASE_URL + "/news/general-latest?page=0&limit=20&apikey=" + apiKey;
    return makeHttpRequest(endpoint);
    }
    
    public String fetchPresNews(){
    String endpoint = BASE_URL + "/news/press-releases-latest?page=0&limit=20&apikey=" + apiKey;
    return makeHttpRequest(endpoint);
    }
    
    public String fetchStockNews(){
    String endpoint = BASE_URL + "/news/stock-releases-latest?page=0&limit=20&apikey=" + apiKey;
    return makeHttpRequest(endpoint);
    }
   
    private String makeHttpRequest(String urlString) {
        StringBuilder response = new StringBuilder();
        HttpURLConnection connection = null;
        
        try {
            URL url = new URL(urlString);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            
            int responseCode = connection.getResponseCode();
            
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
                );
                
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
            } else {
                System.err.println("HTTP Error: " + responseCode + " for URL: " + urlString);
                return null;
            }
            
        } catch (Exception e) {
            System.err.println("Error fetching data from API: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        
        return response.toString();
    }
}

