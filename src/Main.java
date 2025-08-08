import java.io.*;
import java.util.*;

public class Main {
    private static final String FILE_NAME = "notes.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> createNote();
                case "2" -> viewNotes();
                case "3" -> deleteNoteByIndex();
                case "4" -> deleteAllNotes();
                case "5" -> {
                    System.out.println("👋 Exiting Notes App. Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n📒 Notes Manager");
        System.out.println("1. ✍️  Create Note");
        System.out.println("2. 📖 View Notes");
        System.out.println("3. 🗑️  Delete Note by Index");
        System.out.println("4. 🧹 Delete All Notes");
        System.out.println("5. 🚪 Exit");
        System.out.print("Enter your choice: ");
    }

    private static void createNote() {
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(note + System.lineSeparator());
            System.out.println("✅ Note saved successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error writing to file: " + e.getMessage());
        }
    }

    private static List<String> readAllNotes() {
        List<String> notes = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                notes.add(line);
            }
        } catch (FileNotFoundException e) {
            // file not found is okay, treat as empty list
        } catch (IOException e) {
            System.err.println("❌ Error reading the file: " + e.getMessage());
        }
        return notes;
    }

    private static void viewNotes() {
        List<String> notes = readAllNotes();
        if (notes.isEmpty()) {
            System.out.println("⚠️ No notes found.");
            return;
        }

        System.out.println("\n📄 Your Notes:");
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }
    }

    private static void deleteNoteByIndex() {
        List<String> notes = readAllNotes();
        if (notes.isEmpty()) {
            System.out.println("⚠️ No notes to delete.");
            return;
        }

        System.out.println("\n📄 Select a note to delete:");
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }

        System.out.print("Enter the number of the note to delete: ");
        String input = scanner.nextLine();

        try {
            int index = Integer.parseInt(input) - 1;
            if (index < 0 || index >= notes.size()) {
                System.out.println("❌ Invalid note number.");
                return;
            }

            String removedNote = notes.remove(index);
            try (FileWriter fw = new FileWriter(FILE_NAME)) {
                for (String note : notes) {
                    fw.write(note + System.lineSeparator());
                }
                System.out.println("🗑️ Note deleted: " + removedNote);
            } catch (IOException e) {
                System.err.println("❌ Error updating file: " + e.getMessage());
            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter a valid number.");
        }
    }

    private static void deleteAllNotes() {
        File file = new File(FILE_NAME);
        if (file.exists() && file.delete()) {
            System.out.println("🧹 All notes deleted successfully.");
        } else {
            System.out.println("⚠️ No notes to delete or unable to delete the file.");
        }
    }
}
