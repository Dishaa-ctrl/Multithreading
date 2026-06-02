public class Main {
    public static void main(String[] args) {
        // Yahan apne computer ke mutabik folders ka sahi path dein
        // Note: Agar folders pehle se nahi bane hain, toh 'input_files' naam ka folder banakar usme 2-3 .txt files daal dein.
        String inputDir = "input_files";
        String outputDir = "output_files";

        System.out.println("[START] Starting Multithreading File Handling Application...");

        // Manager ka object banakar processing start karein
        FileProcessingManager manager = new FileProcessingManager();
        manager.processDirectory(inputDir, outputDir);

        System.out.println("[END] Main application finished.");
    }
}