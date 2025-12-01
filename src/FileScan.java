import javax.swing.*;
import java.io.*;
import java.util.Scanner;

public class FileScan {
    public static void main(String[] args) {
        try {
            File file;

            // -------------------------------------------------------
            // 1. Check for command line argument (LAB 14 REQUIREMENT)
            // -------------------------------------------------------
            if (args.length > 0) {
                file = new File(args[0]);
                if (!file.exists()) {
                    System.out.println("ERROR: File not found: " + args[0]);
                    return;
                }
                System.out.println("Processing file (via CMD argument): " + file.getName());
            } else {
                // -------------------------------------------------------
                // 2. If no argument → optionally open JFileChooser
                // -------------------------------------------------------
                boolean openChooser = true; // set to false to skip JFileChooser

                if (openChooser) {
                    JFileChooser chooser = new JFileChooser("src");
                    int result = chooser.showOpenDialog(null);
                    if (result == JFileChooser.APPROVE_OPTION) {
                        file = chooser.getSelectedFile();
                        System.out.println("Processing file (via JFileChooser): " + file.getName());
                    } else {
                        System.out.println("No file selected. Exiting.");
                        return;
                    }
                } else {
                    System.out.println("FileChooser skipped.");
                    return; // no file to process
                }
            }

            // -------------------------------------------------------
            // 3. Scan the selected file
            // -------------------------------------------------------
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);  // echo contents

                lineCount++;

                if (!line.trim().isEmpty()) {
                    wordCount += line.trim().split("\\s+").length;
                }

                charCount += line.length();
            }

            scanner.close();

            // -------------------------------------------------------
            // 4. Output summary
            // -------------------------------------------------------
            System.out.println("\n--- File Summary ---");
            System.out.println("File name: " + file.getName());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);
            System.out.println("---------------------------");

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
