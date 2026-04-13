import java.io.*;
import java.nio.file.*;
import java.util.*;

public class InteractiveFileManager {

    private static final String FILE_NAME = "demo.txt";
    private static final Scanner sc = new Scanner(System.in);

    // --- Core Operations ---

    /** Overwrites file with new content */
    public static void writeToFile(String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            writer.write(content);
            System.out.println("✅ File written successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error writing file: " + e.getMessage());
        }
    }

    /** Appends content to file */
    public static void appendToFile(String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(content);
            writer.newLine();
            System.out.println("➕ Content appended successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error appending to file: " + e.getMessage());
        }
    }

    /** Reads file line by line (streaming for large files) */
    public static void readFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("📖 File contents:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("❌ Error reading file: " + e.getMessage());
        }
    }

    /** Modifies file by replacing all occurrences of a word */
    public static void modifyFile(String oldWord, String newWord) {
        File tempFile = new File("temp.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line.replace(oldWord, newWord));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("❌ Error modifying file: " + e.getMessage());
            return;
        }

        try {
            Files.delete(Paths.get(FILE_NAME));
            Files.move(tempFile.toPath(), Paths.get(FILE_NAME));
            System.out.println("✏️ File modified successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error replacing file: " + e.getMessage());
        }
    }

    // --- Interactive Menu ---

    private static void showMenu() {
        System.out.println("\n=== File Manager Menu ===");
        System.out.println("1. Write to file (overwrite)");
        System.out.println("2. Append to file");
        System.out.println("3. Read file");
        System.out.println("4. Modify file (replace word)");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter content to write: ");
                    writeToFile(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Enter content to append: ");
                    appendToFile(sc.nextLine());
                    break;

                case 3:
                    readFile();
                    break;

                case 4:
                    System.out.print("Enter word to replace: ");
                    String oldWord = sc.nextLine();
                    System.out.print("Enter new word: ");
                    String newWord = sc.nextLine();
                    modifyFile(oldWord, newWord);
                    break;

                case 5:
                    System.out.println("👋 Exiting program. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠️ Invalid choice. Please try again.");
            }
        }
    }
}
