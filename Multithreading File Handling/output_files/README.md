# Multithreading File Handling Application

## Description
This is a Java-based multithreaded application that scans an input directory for .txt files and processes them concurrently using a fixed thread pool (ExecutorService). Each file's content is converted to uppercase and written to an output directory using efficient I/O operations (BufferedReader and BufferedWriter).

## Features
- *Multithreading:* Uses a thread pool size of 4 to process multiple files simultaneously.
- *Efficient I/O:* Implements BufferedReader and BufferedWriter with try-with-resources for safe resource management.
- *Graceful Shutdown:* Ensures threads finish their tasks before the program closes.

## Setup & How to Run
1. Clone or download this repository.
2. Open the project in an IDE like IntelliJ IDEA.
3. Create a folder named input_files in the project root directory and add some sample .txt files into it.
4. Run the Main.java file.
5. The processed files will be available in the automatically generated output_files folder.