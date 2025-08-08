# 📝 Notes Manager (Console-Based Java App)

Welcome to the **Notes Manager**, a minimalist Java console application to create, view, and delete notes from a text file using clean file I/O. This is a compact utility that demonstrates practical Java skills like `FileWriter`, `BufferedReader`, exception handling, and menu-driven CLI design.

---

## ✨ Features

✅ Create and save notes instantly
✅ View all saved notes
✅ Delete a specific note by selecting its number
✅ Delete all notes at once
✅ Uses try-with-resources for safe file handling
✅ Efficient note management using in-memory list

---

## 💡 Technologies Used

* ☕ Java 17 (Core Java)
* 💾 File I/O: FileWriter, BufferedReader
* 🎯 CLI-based Menu-Driven Application
* 🛡️ Exception Handling with Try-Catch

---

## 🗂️ Folder Structure

```
NotesApp/
├── README.md
├── .gitignore
├──  notes.txt
└── src/
    └── Main.java
```

---

## 🚀 How to Run

1. **Compile the program**

```bash
javac -d out src/Main.java
```

2. **Run the program**

```bash
java -cp out Main
```

> 📌 Or open in IntelliJ and run `Main.java` directly.

---

## 🖼️ Sample Output 

### 📒 Notes App — Sample Run


```bash
    Output
    -classpath A:\JetBrains\IntelliJ_Proj\NotesApp\out\production\NotesApp Main

📒 Notes Manager
1. ✍️  Create Note
2. 📖 View Notes
3. 🗑️  Delete Note by Index
4. 🧹 Delete All Notes
5. 🚪 Exit

Enter your choice: 1
Enter your note: "FileReader reads characters from a file directly, while BufferedReader wraps a reader (like FileReader) to read text more efficiently using a buffer. :)"
✅ Note saved successfully.

📒 Notes Manager
1. ✍️  Create Note
2. 📖 View Notes
3. 🗑️  Delete Note by Index
4. 🧹 Delete All Notes
5. 🚪 Exit

Enter your choice: 1
Enter your note: "Try-with-resources is a Java statement that automatically closes resources (like files, streams, or sockets) after the try block ends, without needing a finally block."
✅ Note saved successfully.

📒 Notes Manager
1. ✍️  Create Note
2. 📖 View Notes
3. 🗑️  Delete Note by Index
4. 🧹 Delete All Notes
5. 🚪 Exit

Enter your choice: 2

📄 Your Notes:
1. "FileReader reads characters from a file directly, while BufferedReader wraps a reader (like FileReader) to read text more efficiently using a buffer. :)"
2. "Try-with-resources is a Java statement that automatically closes resources (like files, streams, or sockets) after the try block ends, without needing a finally block."

📒 Notes Manager
1. ✍️  Create Note
2. 📖 View Notes
3. 🗑️  Delete Note by Index
4. 🧹 Delete All Notes
5. 🚪 Exit

Enter your choice: 3

📄 Select a note to delete:
1. "FileReader reads characters from a file directly, while BufferedReader wraps a reader (like FileReader) to read text more efficiently using a buffer. :)"
2. "Try-with-resources is a Java statement that automatically closes resources (like files, streams, or sockets) after the try block ends, without needing a finally block."

Enter the number of the note to delete: 1
🗑️ Note deleted: FileReader reads characters from a file directly, while BufferedReader wraps a reader (like FileReader) to read text more efficiently using a buffer. :)

📒 Notes Manager
1. ✍️  Create Note
2. 📖 View Notes
3. 🗑️  Delete Note by Index
4. 🧹 Delete All Notes
5. 🚪 Exit

Enter your choice: 2

📄 Your Notes:
1. "FileReader reads characters from a file directly, while BufferedReader wraps a reader (like FileReader) to read text more efficiently using a buffer. :)"

📒 Notes Manager
1. ✍️  Create Note
2. 📖 View Notes
3. 🗑️  Delete Note by Index
4. 🧹 Delete All Notes
5. 🚪 Exit

Enter your choice: 5
👋 Exiting Notes App. Goodbye!

Process finished with exit code 0
```

---

## 🧠 How It Works

* **Creating a Note**: Appends to `notes.txt`
* **Viewing Notes**: Reads and lists line-by-line
* **Deleting One Note**: Loads all notes in memory, removes selected, rewrites file
* **Deleting All Notes**: Deletes the file entirely

---

## 🔍 Key Concepts Demonstrated

| Concept              | Used In                                 |
| -------------------- | --------------------------------------- |
| File Handling        | FileWriter, BufferedReader              |
| Exception Handling   | Try-with-resources and try-catch blocks |
| CLI Interaction      | Scanner + Menu-driven UI                |
| Clean Code Practices | Single responsibility, readable methods |
| Memory Efficiency    | List reuse with minimal footprint       |

---

## 🛠️ Future Enhancements

* Add timestamps to notes 🕒
* Edit a note by number ✏️
* Add persistence using a database 📂
* Create GUI version using JavaFX or Swing 🖥️

---

## 👤 Author



### **Isa Shaikh**

Java Developer Intern | Clean Code Enthusiast

[GitHub Profile](https://github.com/IsaShaikh)

---




## 🤝 Contributing



Feel free to fork the repo, improve the structure, or add features. Contributions are welcome!
