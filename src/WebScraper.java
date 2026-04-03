import java.io.*;
import java.net.*;

public class WebScraper {
    public static void main(String[] args) {
        String urlString = "http://books.toscrape.com/";

        try {
            URL url = new URL(urlString);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream())
            );

            FileWriter writer = new FileWriter("products.csv");
            writer.write("Data\n");

            String line;

            while ((line = reader.readLine()) != null) {

                // Extract product title
                if (line.contains("title=\"")) {
                    int start = line.indexOf("title=\"") + 7;
                    int end = line.indexOf("\"", start);
                    String title = line.substring(start, end);

                    writer.write("Product: " + title + "\n");
                }

                // Extract price
                if (line.contains("price_color")) {
                    int start = line.indexOf(">") + 1;
                    int end = line.indexOf("<", start);
                    String price = line.substring(start, end);

                    writer.write("Price: " + price + "\n");
                }

                // Extract rating
                if (line.contains("star-rating")) {
                    String[] parts = line.split(" ");
                    for (String part : parts) {
                        if (part.equals("One") || part.equals("Two") || part.equals("Three")
                                || part.equals("Four") || part.equals("Five")) {

                            writer.write("Rating: " + part + "\n\n");
                        }
                    }
                }
            }
            reader.close();
            writer.close();

            System.out.println("Data saved to products.csv");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
