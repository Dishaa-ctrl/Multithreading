import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FileProcessingManager {
    private static final int THREAD_POOL_SIZE = 4;

    public void processDirectory(String inputDirPath, String outputDirPath) {
        File inputDir = new File(inputDirPath);
        File outputDir = new File(outputDirPath);

        // 1. Ensure directories exist
        if (!inputDir.exists() || !inputDir.isDirectory()) {
            System.err.println("[ERROR] Input directory does not exist: " + inputDirPath);
            return;
        }

        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        // 2. Filter for .txt files
        File[] files = inputDir.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("[LOG] No .txt files found to process in " + inputDirPath);
            return;
        }

        // 3. Initialize Fixed Thread Pool
        ExecutorService executor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
        System.out.println("[LOG] Initialized thread pool with " + THREAD_POOL_SIZE + " threads.");

        // 4. Submit tasks for each file
        for (File file : files) {
            // Output directory ke andar same name se file create karne ke liye path set kiya
            File outputFile = new File(outputDir, file.getName());

            // Har file ke liye ek naya Task submit ho raha hai
            executor.submit(new FileProcessorTask(file, outputFile));
        }

        // 5. Shutdown the executor gracefully
        executor.shutdown();
        System.out.println("[LOG] All tasks submitted. Waiting for threads to finish...");

        try {
            // Threads ko apna kaam poora karne ke liye max 10 minutes ka time dein
            if (!executor.awaitTermination(10, TimeUnit.MINUTES)) {
                executor.shutdownNow();
            }
            System.out.println("[LOG] Execution completed! All files processed.");
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            System.err.println("[ERROR] Execution was interrupted: " + e.getMessage());
        }
    }
}