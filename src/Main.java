import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
public class Main {

    public static void main(String[] args) {
        MarketData save = new MarketData();
        JsonFileManager jfm = new JsonFileManager();
        FmpParser fp = new FmpParser();
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
        String companies[] = {"AAPL","MSFT","TSLA","NVDA","GOOG","AMZN","WMT","META","JPM","AMD"};
//        for (int i = 0; i < 10; i++){
//            save.saveAll(companies[i]);
//        }
//    save.saveGeneraNews();
//    save.savePresNews();
//    save.saveStockNews();
    }
}
