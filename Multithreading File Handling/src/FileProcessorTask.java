import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Worker thread task responsible for processing an individual file.
 * Uses BufferedReader and BufferedWriter for efficient I/O operations.
 */
public class FileProcessorTask implements Runnable {
    private final File inputFile;
    private final File outputFile;

    // Constructor to initialize input and output files
    public FileProcessorTask(File inputFile, File outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[LOG] " + threadName + " started processing: " + inputFile.getName());

        // Try-with-resources: Isse files kaam khatam hone ke baad apne aap close ho jayengi
        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))
        ) {
            String line;
            int lineCount = 0;

            // File ko line by line read aur write karne ka loop
            while ((line = reader.readLine()) != null) {
                // Text ko uppercase me convert karein
                String processedLine = line.toUpperCase();

                // Output file me write karein aur new line add karein
                writer.write(processedLine);
                writer.newLine();

                lineCount++;
            }

            System.out.println("[LOG] " + threadName + " finished processing: " + inputFile.getName() + " (" + lineCount + " lines)");

        } catch (IOException e) {
            System.err.println("[ERROR] Error processing file " + inputFile.getName() + ": " + e.getMessage());
        }
    }
}