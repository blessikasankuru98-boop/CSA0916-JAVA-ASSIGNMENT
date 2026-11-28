
import java.io.*;

public class FilePerformance {

    public static void main(String[] args) throws Exception {

        int[] sizes = {1000, 10000, 100000};

        for (int size : sizes) {

            File file = new File("records.txt");

            BufferedWriter writer =
                new BufferedWriter(new FileWriter(file));

            for (int i = 1; i <= size; i++) {
                writer.write("Student" + i);
                writer.newLine();
            }

            writer.close();

            long start = System.nanoTime();

            FileInputStream input =
                new FileInputStream(file);

            while (input.read() != -1) {
            }

            input.close();

            long unbufferedTime =
                System.nanoTime() - start;

            start = System.nanoTime();

            BufferedInputStream buffered =
                new BufferedInputStream(
                    new FileInputStream(file));

            while (buffered.read() != -1) {
            }

            buffered.close();

            long bufferedTime =
                System.nanoTime() - start;

            start = System.nanoTime();

            BufferedReader reader =
                new BufferedReader(new FileReader(file));

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                if (line.equals("Student" + size)) {
                    found = true;
                    break;
                }
            }

            reader.close();

            long searchTime =
                System.nanoTime() - start;

            System.out.println("-------------------------");
            System.out.println("Records: " + size);
            System.out.println("Unbuffered Time: "
                + unbufferedTime / 1000000.0 + " ms");
            System.out.println("Buffered Time: "
                + bufferedTime / 1000000.0 + " ms");
            System.out.println("Search Time: "
                + searchTime / 1000000.0 + " ms");
            System.out.println("Record Found: " + found);
        }
    }
}
