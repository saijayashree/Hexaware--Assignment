
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Custom BufferedReader to display closing order
class AuditedBufferedReader extends BufferedReader {

    AuditedBufferedReader(Path path) throws IOException {
        super(Files.newBufferedReader(path));
    }

    @Override
    public void close() throws IOException {
        super.close();
        System.out.println("BufferedReader closed.");
    }
}

// Custom AutoCloseable audit writer
class AuditWriter implements AutoCloseable {

    private BufferedWriter writer;

    AuditWriter(Path path) throws IOException {
        writer = Files.newBufferedWriter(path);
    }

    void write(String message) throws IOException {
        writer.write(message);
        writer.newLine();
    }

    @Override
    public void close() throws IOException {
        writer.close();
        System.out.println("AuditWriter closed.");
    }
}

public class task2 {

    public static void main(String[] args) {

        Path inputFile = Path.of("payments.csv");
        Path auditFile = Path.of("payment_audit.txt");

        int count = 0;

        try (
            AuditedBufferedReader reader =
                new AuditedBufferedReader(inputFile);

            AuditWriter audit =
                new AuditWriter(auditFile)
        ) {

            String line;

            while ((line = reader.readLine()) != null) {

                audit.write("Processed: " + line);
                count++;
            }

            System.out.println("Total lines processed: " + count);

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
