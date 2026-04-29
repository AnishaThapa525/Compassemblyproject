import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

 public class VIX_Analysis {

        // create a class so that we can store it as objects in our arraylist
        static class VIXFile {

            String date;
            double value;

            // constructor that stores date and value
            VIXFile(String date, double value) {
                this.date = date;
                this.value = value;
            }
        }

        // a function to read files
        public static ArrayList<VIXFile> readCSV(String filePath) throws IOException {
            ArrayList<VIXFile> list = new ArrayList<>();

            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line = br.readLine();

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String date = parts[0].trim();
                double value = Double.parseDouble(parts[1].trim());
                list.add(new VIXFile(date, value));
            }

            br.close();
            return list;
        }

        public static void main(String[] args) throws IOException {
            // read both files and store them in a arraylist separately
            ArrayList<VIXFile> spxData = readCSV("spx_data.csv");
            ArrayList<VIXFile> vixData = readCSV("vix_data.csv");

            System.out.println("\n=== VIX Data ===");
            for (VIXFile record : vixData) {
                System.out.println("Date: " + record.date + " | Value: " + record.value);
            }
        }
    }
