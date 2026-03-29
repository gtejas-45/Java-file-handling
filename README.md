# ☕ Java File Handling — Beginner to Pro

> **A complete, hands-on guide to mastering file handling in Java.**
> From your very first `File` object to professional NIO Streams API — with real-world examples, interview prep, and pro tips.

---

## 📋 Table of Contents

| # | Topic | Level |
|---|-------|-------|
| 1 | [What is File Handling?](#1-what-is-file-handling) | 🟢 Beginner |
| 2 | [The `File` Class — Create & Check Files](#2-the-file-class--create--check-files) | 🟢 Beginner |
| 3 | [Writing to a File — `FileWriter`](#3-writing-to-a-file--filewriter) | 🟢 Beginner |
| 4 | [Reading a File — `FileReader`](#4-reading-a-file--filereader) | 🟢 Beginner |
| 5 | [Efficient Reading — `BufferedReader`](#5-efficient-reading--bufferedreader) | 🟡 Intermediate |
| 6 | [Efficient Writing — `BufferedWriter`](#6-efficient-writing--bufferedwriter) | 🟡 Intermediate |
| 7 | [Appending Data to a File](#7-appending-data-to-a-file) | 🟡 Intermediate |
| 8 | [Byte Streams — Binary Files](#8-byte-streams--binary-files) | 🟡 Intermediate |
| 9 | [Modern NIO — `Files` & `Path`](#9-modern-nio--files--path) | 🔴 Advanced |
| 10 | [Streams API with Files](#10-streams-api-with-files) | 🔴 Advanced |
| 11 | [Real-World Use Cases](#11-real-world-use-cases) | 🔴 Advanced |
| 12 | [Exception Handling & Best Practices](#12-exception-handling--best-practices) | 🔴 Pro |
| 13 | [Important Concepts Summary](#13-important-concepts-summary) | 📖 Reference |
| 14 | [Common Mistakes to Avoid](#14-common-mistakes-to-avoid) | ⚠️ Reference |
| 15 | [Interview Questions & Answers](#15-interview-questions--answers) | 🎯 Interview |
| 16 | [Quick Cheat Sheet](#16-quick-cheat-sheet) | 📌 Reference |

---

## 1. What is File Handling?

File handling means **reading from and writing to files** stored on your computer's disk using a program.

Think of it like a physical notebook:
- You can **open** it
- **Write** new things in it
- **Read** what's already there
- **Delete** or **copy** it

Java provides built-in APIs to do all of this programmatically — and you don't need any external library to get started.

### Why is File Handling Important?

| Use Case | Real Example |
|----------|-------------|
| **Storing data permanently** | Save user settings to a config file |
| **Logging** | Write app errors to `error.log` |
| **Reports** | Export student marks to `results.txt` |
| **Data exchange** | Read/write CSV or JSON files |
| **Copying files** | Backup images or documents |

### How Java Organizes File Handling

Java gives you two main packages for file handling:

```
java.io    → Traditional approach (FileReader, FileWriter, BufferedReader, etc.)
java.nio   → Modern approach (Files, Path, Channels — Java 7+)
```

Both work, but **`java.nio` is the recommended choice for new projects** because it's cleaner, safer, and more powerful.

---

## 2. The `File` Class — Create & Check Files

> **Level: 🟢 Beginner**

### What is the `File` Class?

The `File` class (from `java.io`) represents a **file or directory path on your disk**. Think of it as a sticky note that has an address written on it — it doesn't contain the actual file contents, it just knows *where* to find it.

```java
import java.io.File;
```

### Key Methods of the `File` Class

| Method | What it does | Returns |
|--------|-------------|---------|
| `createNewFile()` | Creates a new empty file | `true` if created, `false` if already exists |
| `exists()` | Checks if the file/folder exists | `true` or `false` |
| `delete()` | Deletes the file | `true` if deleted |
| `getName()` | Gets the file name | `String` (e.g., `"test.txt"`) |
| `getAbsolutePath()` | Gets the full path | `String` |
| `length()` | Gets size in bytes | `long` |
| `isFile()` | Is this a file (not a folder)? | `true` or `false` |
| `isDirectory()` | Is this a directory? | `true` or `false` |
| `listFiles()` | Lists files in a directory | `File[]` array |
| `mkdir()` | Creates a directory | `true` if created |

### ✅ Example — Create and Inspect a File

```java
import java.io.File;
import java.io.IOException;

public class FileExample {
    public static void main(String[] args) throws IOException {

        // Step 1: Create a File object — just a reference, nothing on disk yet
        File file = new File("test.txt");

        // Step 2: Create the actual file on disk
        if (file.createNewFile()) {
            System.out.println("✅ File Created: " + file.getName());
        } else {
            System.out.println("⚠️  File Already Exists");
        }

        // Step 3: Inspect the file
        System.out.println("Name        : " + file.getName());
        System.out.println("Path        : " + file.getAbsolutePath());
        System.out.println("Size        : " + file.length() + " bytes");
        System.out.println("Readable    : " + file.canRead());
        System.out.println("Writable    : " + file.canWrite());

        // Step 4: Delete the file
        file.delete();
        System.out.println("File deleted: " + !file.exists());
    }
}
```

**Output:**
```
✅ File Created: test.txt
Name        : test.txt
Path        : /home/user/project/test.txt
Size        : 0 bytes
Readable    : true
Writable    : true
File deleted: true
```

### ✅ Example — Create a Directory and List Files

```java
import java.io.File;

public class DirectoryExample {
    public static void main(String[] args) {

        // Create a folder called "mydata"
        File dir = new File("mydata");
        if (dir.mkdir()) {
            System.out.println("📁 Directory created: " + dir.getName());
        }

        // List all files in the current directory
        File currentDir = new File(".");
        File[] files = currentDir.listFiles();

        System.out.println("\nFiles in current directory:");
        for (File f : files) {
            System.out.println((f.isDirectory() ? "📁 " : "📄 ") + f.getName());
        }
    }
}
```

> 💡 **Key Point:** The `File` class is just a *pointer* to a location. It doesn't open or read the file. For reading/writing, you need `FileReader`, `FileWriter`, or the NIO `Files` class.

---

## 3. Writing to a File — `FileWriter`

> **Level: 🟢 Beginner**

### What is `FileWriter`?

`FileWriter` lets you write **text (characters)** to a file. It's the simplest way to write — think of it as picking up a pen and writing directly.

```java
import java.io.FileWriter;
```

### ✅ Example — Basic Writing

```java
import java.io.FileWriter;

public class WriteExample {
    public static void main(String[] args) throws Exception {

        // Create a FileWriter — opens (or creates) the file
        FileWriter fw = new FileWriter("test.txt");

        // Write text to the file
        fw.write("Hello, Tejas!\n");
        fw.write("Welcome to Java File Handling.\n");

        // ALWAYS close the file — otherwise data may not be saved!
        fw.close();

        System.out.println("✅ Data written successfully!");
    }
}
```

**File contents of `test.txt` after running:**
```
Hello, Tejas!
Welcome to Java File Handling.
```

### ⚠️ Important — Always Call `close()`

If you forget to call `close()`, Java may not **flush** the data from memory to disk. Your file could end up empty or incomplete.

The safer approach is using **try-with-resources** (covered in Section 6), which closes the file automatically.

> 💡 **Real-World Analogy:** `FileWriter` is like writing with a pen — each character goes down one at a time. It works, but it's slow for large amounts of text. That's why `BufferedWriter` (covered next) is preferred for performance.

---

## 4. Reading a File — `FileReader`

> **Level: 🟢 Beginner**

### What is `FileReader`?

`FileReader` reads text from a file — but it reads **one character at a time**. For a small file like `"Hello, Tejas!"`, it will loop 13 times.

```java
import java.io.FileReader;
```

### ✅ Example — Reading Character by Character

```java
import java.io.FileReader;

public class ReadExample {
    public static void main(String[] args) throws Exception {

        // Open the file for reading
        FileReader fr = new FileReader("test.txt");

        // Read one character at a time (-1 means end of file)
        int ch;
        while ((ch = fr.read()) != -1) {
            System.out.print((char) ch);  // cast int back to char
        }

        fr.close();
    }
}
```

**Output:**
```
Hello, Tejas!
Welcome to Java File Handling.
```

### How `read()` Works

- `fr.read()` returns an **integer** (the ASCII/Unicode value of the character)
- It returns **-1** when the end of the file is reached
- You cast it to `(char)` to see the actual character

> 💡 **When to use `FileReader`:** Only for very small files. For anything bigger, `BufferedReader` (Section 5) is dramatically faster and easier to work with.

---

## 5. Efficient Reading — `BufferedReader`

> **Level: 🟡 Intermediate**

### What is `BufferedReader`?

`BufferedReader` wraps a `FileReader` and reads data in **chunks** (a buffer — usually 8KB at a time) instead of one character at a time. It also gives you the very useful `readLine()` method.

```java
import java.io.BufferedReader;
import java.io.FileReader;
```

### FileReader vs. BufferedReader — The Key Difference

| | `FileReader` | `BufferedReader` |
|---|---|---|
| Reads | 1 character at a time | Full line at a time |
| Speed | Slow for large files | Fast (buffered) |
| Convenience | Low | High (`readLine()`) |
| Disk access | Every character = 1 read | Reads large chunks at once |

> 💡 **Real-World Analogy:** Imagine filling a swimming pool with water.  
> `FileReader` = filling it with a teaspoon (one character at a time).  
> `BufferedReader` = filling it with a bucket (one line or chunk at a time).

### ✅ Example — Reading Line by Line

```java
import java.io.*;

public class BufferedRead {
    public static void main(String[] args) throws Exception {

        // Wrap FileReader inside BufferedReader
        BufferedReader br = new BufferedReader(new FileReader("test.txt"));

        String line;
        int lineNumber = 1;

        // readLine() returns null at end of file
        while ((line = br.readLine()) != null) {
            System.out.println("Line " + lineNumber + ": " + line);
            lineNumber++;
        }

        br.close();
    }
}
```

**Output (assuming test.txt has 2 lines):**
```
Line 1: Hello, Tejas!
Line 2: Welcome to Java File Handling.
```

### ✅ Better Example — Using try-with-resources (Recommended)

```java
import java.io.*;

public class SafeBufferedRead {
    public static void main(String[] args) {

        // try-with-resources: file is automatically closed, even if an exception occurs
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        // No need to call br.close() — it's done automatically!
    }
}
```

> ✅ **Always prefer try-with-resources.** It automatically closes the file even if an exception is thrown, preventing resource leaks.

---

## 6. Efficient Writing — `BufferedWriter`

> **Level: 🟡 Intermediate**

### What is `BufferedWriter`?

`BufferedWriter` wraps a `FileWriter` and collects your writes in memory first, then **flushes** them to disk all at once. This is much faster than writing character by character.

```java
import java.io.BufferedWriter;
import java.io.FileWriter;
```

### ✅ Example — Writing Lines Efficiently

```java
import java.io.*;

public class BufferedWrite {
    public static void main(String[] args) {

        // try-with-resources ensures the file is closed automatically
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("test.txt"))) {

            bw.write("Fast Writing Example - Line 1");
            bw.newLine();  // platform-independent newline (\n on Linux, \r\n on Windows)

            bw.write("Fast Writing Example - Line 2");
            bw.newLine();

            bw.write("Fast Writing Example - Line 3");

            System.out.println("✅ Data written with BufferedWriter!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

> 💡 Use `bw.newLine()` instead of writing `"\n"` manually. `newLine()` uses the correct line separator for your operating system.

---

## 7. Appending Data to a File

> **Level: 🟡 Intermediate**

By default, `FileWriter` **overwrites** the file every time. To add data to an existing file without deleting what's already there, pass `true` as the second argument.

```java
// false (default) = overwrite the file
FileWriter fw = new FileWriter("test.txt");

// true = append to the end of the file
FileWriter fw = new FileWriter("test.txt", true);
```

### ✅ Example — Append Mode

```java
import java.io.*;

public class AppendExample {
    public static void main(String[] args) {

        // First write — creates the file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("diary.txt"))) {
            bw.write("Day 1: Started learning Java.");
            bw.newLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Second write — appends to the existing file (note: true flag)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("diary.txt", true))) {
            bw.write("Day 2: Learned about FileWriter and BufferedWriter.");
            bw.newLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("✅ Data appended successfully!");
    }
}
```

**Contents of `diary.txt` after both runs:**
```
Day 1: Started learning Java.
Day 2: Learned about FileWriter and BufferedWriter.
```

> ⚠️ **If you forget the `true` flag**, the second write will erase Day 1 completely!

---

## 8. Byte Streams — Binary Files

> **Level: 🟡 Intermediate**

### When to Use Byte Streams?

`FileReader` and `FileWriter` work with **text** (characters). But what about images, videos, PDFs, or audio files? These are **binary files** — they contain raw bytes that aren't human-readable text.

For these, use:
- `FileInputStream` — reads bytes from a file
- `FileOutputStream` — writes bytes to a file

| | Character Streams | Byte Streams |
|---|---|---|
| **Classes** | `FileReader`, `FileWriter` | `FileInputStream`, `FileOutputStream` |
| **Works on** | Text files (.txt, .csv) | Any file (images, PDFs, videos) |
| **Unit** | Characters (2 bytes each in Java) | Raw bytes (1 byte) |
| **Use when** | Reading/writing text | Copying any file |

### ✅ Example — Copy an Image File

```java
import java.io.*;

public class CopyImage {
    public static void main(String[] args) throws Exception {

        // Source file to copy from
        FileInputStream fis = new FileInputStream("photo.jpg");

        // Destination file to copy to
        FileOutputStream fos = new FileOutputStream("photo_copy.jpg");

        // Read and write in chunks of 1024 bytes (1 KB at a time)
        byte[] buffer = new byte[1024];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);  // write exactly how many bytes were read
        }

        fis.close();
        fos.close();

        System.out.println("✅ Image copied successfully!");
    }
}
```

> 💡 **Why `buffer`?** Reading 1 byte at a time would require thousands of disk operations. Reading in a 1KB buffer reduces disk operations by 1024× — much faster!

### ✅ Better Example — Using try-with-resources

```java
import java.io.*;

public class SafeFileCopy {
    public static void main(String[] args) {

        try (
            FileInputStream fis = new FileInputStream("document.pdf");
            FileOutputStream fos = new FileOutputStream("document_backup.pdf")
        ) {
            byte[] buffer = new byte[4096];  // 4 KB buffer
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            System.out.println("✅ File backed up successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("❌ Source file not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("❌ Error during copy: " + e.getMessage());
        }
    }
}
```

---

## 9. Modern NIO — `Files` & `Path`

> **Level: 🔴 Advanced**

### What is NIO?

Java 7 introduced `java.nio.file` — a **New I/O** API designed to replace the old `java.io` approach. It is:

- ✅ **Cleaner** — one-liners replace 10+ lines of boilerplate
- ✅ **Safer** — better exception messages (tells you *which* file failed)
- ✅ **More powerful** — supports file watching, symbolic links, file attributes
- ✅ **Cross-platform** — handles path separators (`/` vs `\`) automatically

### Old Way vs. New Way

```java
// ❌ OLD WAY — 8+ lines to write a file
FileWriter fw = null;
try {
    fw = new FileWriter("notes.txt");
    BufferedWriter bw = new BufferedWriter(fw);
    bw.write("Hello");
    bw.close();
} catch (IOException e) { e.printStackTrace(); }

// ✅ NEW WAY — 1 line with NIO
Files.writeString(Path.of("notes.txt"), "Hello");
```

### Key NIO Classes

| Class | Purpose |
|-------|---------|
| `Path` | Represents a file/directory path |
| `Paths` | Utility to create `Path` objects |
| `Files` | Utility methods: read, write, copy, delete, etc. |
| `StandardOpenOption` | Options for opening files (APPEND, CREATE, etc.) |
| `StandardCopyOption` | Options for copying (REPLACE_EXISTING, etc.) |

### ✅ Complete NIO Example

```java
import java.nio.file.*;
import java.util.List;

public class NIOExample {
    public static void main(String[] args) throws Exception {

        Path path = Path.of("notes.txt");

        // ✅ Write all content at once
        Files.writeString(path, "Line 1: Hello NIO!\nLine 2: This is modern Java.\n");
        System.out.println("✅ File written");

        // ✅ Read entire file as a single String
        String content = Files.readString(path);
        System.out.println("\n--- Full Content ---");
        System.out.println(content);

        // ✅ Read all lines as a List<String>
        List<String> lines = Files.readAllLines(path);
        System.out.println("Total lines: " + lines.size());
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i + 1) + ": " + lines.get(i));
        }

        // ✅ Append to existing file
        Files.writeString(path, "Line 3: Appended with NIO!\n",
                StandardOpenOption.APPEND);

        // ✅ Copy a file (replaces if destination already exists)
        Files.copy(path, Path.of("notes_backup.txt"),
                StandardCopyOption.REPLACE_EXISTING);
        System.out.println("✅ File copied to notes_backup.txt");

        // ✅ Move/rename a file
        // Files.move(path, Path.of("notes_renamed.txt"));

        // ✅ Get file information
        System.out.println("File size    : " + Files.size(path) + " bytes");
        System.out.println("Is readable  : " + Files.isReadable(path));
        System.out.println("Is writable  : " + Files.isWritable(path));
        System.out.println("Last modified: " + Files.getLastModifiedTime(path));

        // ✅ Safe delete (no exception if file doesn't exist)
        Files.deleteIfExists(Path.of("notes_backup.txt"));
        System.out.println("✅ Backup deleted");
    }
}
```

### ✅ Creating Directories with NIO

```java
import java.nio.file.*;

public class NIODirectories {
    public static void main(String[] args) throws Exception {

        // Create a single directory
        Files.createDirectory(Path.of("output"));

        // Create nested directories (like mkdir -p)
        Files.createDirectories(Path.of("output/2024/reports"));

        System.out.println("✅ Directories created!");
    }
}
```

---

## 10. Streams API with Files

> **Level: 🔴 Advanced**

### What is `Files.lines()`?

`Files.lines()` opens a file and gives you a **Java Stream of Strings**, where each String is one line. You can then use powerful Stream operations like `filter`, `map`, `count`, `collect`, and more.

This is the most expressive and modern way to process file content.

```java
import java.nio.file.*;
import java.util.stream.Stream;
```

### ✅ Example — Filter Lines Containing a Keyword

```java
import java.nio.file.*;
import java.util.stream.Stream;

public class StreamExample {
    public static void main(String[] args) throws Exception {

        // try-with-resources is essential — Streams hold an open file handle
        try (Stream<String> lines = Files.lines(Path.of("server.log"))) {

            lines
                .filter(line -> line.contains("ERROR"))  // keep only ERROR lines
                .forEach(System.out::println);            // print them

        }
    }
}
```

### ✅ Example — Count Lines

```java
try (Stream<String> lines = Files.lines(Path.of("data.txt"))) {
    long count = lines.count();
    System.out.println("Total lines: " + count);
}
```

### ✅ Example — Transform Content

```java
try (Stream<String> lines = Files.lines(Path.of("names.txt"))) {
    lines
        .map(String::toUpperCase)          // convert each line to uppercase
        .filter(line -> !line.isEmpty())   // skip blank lines
        .forEach(System.out::println);
}
```

### ✅ Example — Collect Filtered Lines to a List

```java
import java.util.List;
import java.util.stream.Collectors;

try (Stream<String> lines = Files.lines(Path.of("products.txt"))) {
    List<String> expensiveItems = lines
        .filter(line -> line.contains("PREMIUM"))
        .collect(Collectors.toList());

    System.out.println("Premium products found: " + expensiveItems.size());
}
```

> 💡 **Why use Streams API?** It turns multi-line file processing logic into clean, readable one-liners. No explicit loops, no index variables, no temporary lists.

---

## 11. Real-World Use Cases

> **Level: 🔴 Advanced**

### 📊 Use Case 1 — Log File Analyzer

A classic production scenario: you have a huge `application.log` file and you want to count how many ERROR lines it has.

```java
import java.nio.file.*;
import java.util.stream.*;

public class LogAnalyzer {
    public static void main(String[] args) throws Exception {

        Path logFile = Path.of("application.log");

        // Count total errors
        long errorCount = Files.lines(logFile)
                               .filter(line -> line.contains("ERROR"))
                               .count();

        // Count warnings
        long warnCount = Files.lines(logFile)
                              .filter(line -> line.contains("WARN"))
                              .count();

        // Get the last 5 error lines
        System.out.println("=== Log Analysis Report ===");
        System.out.println("Total ERRORs : " + errorCount);
        System.out.println("Total WARNs  : " + warnCount);

        System.out.println("\nLast error messages:");
        Files.lines(logFile)
             .filter(line -> line.contains("ERROR"))
             .skip(Math.max(0, errorCount - 5))  // skip to last 5
             .forEach(System.out::println);
    }
}
```

**Sample `application.log`:**
```
2024-01-01 10:00 INFO  Server started
2024-01-01 10:05 ERROR NullPointerException in UserService
2024-01-01 10:06 WARN  Slow query detected
2024-01-01 10:07 ERROR Connection timeout to database
```

**Output:**
```
=== Log Analysis Report ===
Total ERRORs : 2
Total WARNs  : 1
```

---

### 📘 Use Case 2 — Student Record System

Save and retrieve student data from a flat text file.

```java
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class StudentRecords {

    static final String FILE = "students.txt";

    // Save a new student record (append mode)
    public static void saveStudent(String name, int marks, String grade) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(name + "," + marks + "," + grade);
            bw.newLine();
            System.out.println("✅ Saved: " + name);
        } catch (IOException e) {
            System.out.println("❌ Save error: " + e.getMessage());
        }
    }

    // Read and display all students
    public static void readAllStudents() {
        System.out.println("\n========== Student Report ==========");
        System.out.printf("%-20s %-10s %-10s%n", "Name", "Marks", "Grade");
        System.out.println("------------------------------------");

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                System.out.printf("%-20s %-10s %-10s%n",
                    parts[0], parts[1], parts[2]);
            }
        } catch (IOException e) {
            System.out.println("❌ Read error: " + e.getMessage());
        }
    }

    // Find students who scored above a threshold
    public static void findTopStudents(int threshold) throws Exception {
        System.out.println("\n=== Students scoring above " + threshold + " ===");
        Files.lines(Path.of(FILE))
             .filter(line -> Integer.parseInt(line.split(",")[1]) > threshold)
             .forEach(line -> {
                 String[] p = line.split(",");
                 System.out.println("⭐ " + p[0] + " — " + p[1] + " marks");
             });
    }

    public static void main(String[] args) throws Exception {
        saveStudent("Riya Sharma",  92, "A");
        saveStudent("Arjun Mehta", 78, "B");
        saveStudent("Priya Patel", 85, "A");
        saveStudent("Rahul Singh", 62, "C");

        readAllStudents();
        findTopStudents(80);
    }
}
```

**Output:**
```
✅ Saved: Riya Sharma
✅ Saved: Arjun Mehta
✅ Saved: Priya Patel
✅ Saved: Rahul Singh

========== Student Report ==========
Name                 Marks      Grade
------------------------------------
Riya Sharma          92         A
Arjun Mehta          78         B
Priya Patel          85         A
Rahul Singh          62         C

=== Students scoring above 80 ===
⭐ Riya Sharma — 92 marks
⭐ Priya Patel — 85 marks
```

---

### 📝 Use Case 3 — App Configuration Reader

```java
import java.nio.file.*;
import java.util.*;

public class ConfigReader {
    public static Map<String, String> loadConfig(String filename) throws Exception {
        Map<String, String> config = new HashMap<>();

        Files.lines(Path.of(filename))
             .filter(line -> !line.startsWith("#") && line.contains("="))  // skip comments
             .forEach(line -> {
                 String[] parts = line.split("=", 2);
                 config.put(parts[0].trim(), parts[1].trim());
             });

        return config;
    }

    public static void main(String[] args) throws Exception {
        // config.properties file:
        // # Application Config
        // db.host=localhost
        // db.port=5432
        // app.name=MyApp

        Map<String, String> config = loadConfig("config.properties");
        System.out.println("DB Host : " + config.get("db.host"));
        System.out.println("DB Port : " + config.get("db.port"));
        System.out.println("App Name: " + config.get("app.name"));
    }
}
```

---

## 12. Exception Handling & Best Practices

> **Level: 🔴 Pro**

### Rule 1 — ALWAYS Use try-with-resources

```java
// ❌ WRONG — resource not closed if an exception occurs
public static void badExample() throws IOException {
    BufferedReader br = new BufferedReader(new FileReader("file.txt"));
    String line = br.readLine();  // if this throws, br is NEVER closed!
    br.close();                   // this line is never reached
}

// ✅ CORRECT — file is closed automatically, even if an exception occurs
public static void goodExample() {
    try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
        String line = br.readLine();
        System.out.println(line);
    } catch (IOException e) {
        System.err.println("Error: " + e.getMessage());
    }
}
```

### Rule 2 — Check if File Exists Before Reading

```java
public static String readSafely(String filename) {
    Path path = Path.of(filename);

    if (!Files.exists(path)) {
        System.out.println("⚠️  File not found: " + filename);
        return null;
    }

    try {
        return Files.readString(path);
    } catch (IOException e) {
        System.err.println("❌ Cannot read file: " + e.getMessage());
        return null;
    }
}
```

### Rule 3 — Use Specific Catch Blocks

```java
try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
    // ...
} catch (FileNotFoundException e) {
    // File doesn't exist at all
    System.err.println("File not found: " + e.getMessage());
} catch (IOException e) {
    // File exists but something went wrong while reading
    System.err.println("Read error: " + e.getMessage());
}
```

### Rule 4 — Use Buffered Streams for Large Files

```java
// ❌ SLOW — reads/writes one byte at a time
FileInputStream fis = new FileInputStream("large.csv");

// ✅ FAST — reads 8KB chunks at a time
BufferedInputStream bis = new BufferedInputStream(new FileInputStream("large.csv"));
```

### Rule 5 — Don't Load Very Large Files into Memory

```java
// ❌ DANGEROUS for a 5GB log file — loads everything into RAM
String content = Files.readString(Path.of("huge.log"));

// ✅ SAFE — processes one line at a time
try (Stream<String> lines = Files.lines(Path.of("huge.log"))) {
    lines.filter(l -> l.contains("CRITICAL")).forEach(System.out::println);
}
```

### ✅ Professional Template

```java
import java.io.*;
import java.nio.file.*;

public class ProFileTemplate {

    /**
     * Safely reads a file and returns content as String.
     * Returns null if file doesn't exist or can't be read.
     */
    public static String readFile(String filename) {
        Path path = Path.of(filename);
        if (!Files.exists(path)) {
            System.err.println("File not found: " + filename);
            return null;
        }
        try {
            return Files.readString(path);
        } catch (IOException e) {
            System.err.println("Error reading " + filename + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Safely writes content to a file.
     * Returns true if successful, false otherwise.
     */
    public static boolean writeFile(String filename, String content) {
        try {
            Files.writeString(Path.of(filename), content);
            return true;
        } catch (IOException e) {
            System.err.println("Error writing " + filename + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Safely appends content to a file.
     */
    public static boolean appendToFile(String filename, String content) {
        try {
            Files.writeString(Path.of(filename), content,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            System.err.println("Error appending to " + filename + ": " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        writeFile("output.txt", "Hello from ProFileTemplate!\n");
        appendToFile("output.txt", "Second line appended.\n");
        String data = readFile("output.txt");
        System.out.println("File contents:\n" + data);
    }
}
```

---

## 13. Important Concepts Summary

| Class / API | Package | Purpose | When to Use |
|------------|---------|---------|-------------|
| `File` | `java.io` | Represent file paths, create/delete/check | Check if file exists, create/delete files |
| `FileReader` | `java.io` | Read text character by character | Small text files |
| `FileWriter` | `java.io` | Write text character by character | Small text writes |
| `BufferedReader` | `java.io` | Read text line by line, efficiently | Any text file reading |
| `BufferedWriter` | `java.io` | Write text efficiently with buffering | Any text file writing |
| `FileInputStream` | `java.io` | Read raw bytes | Binary files (images, PDFs) |
| `FileOutputStream` | `java.io` | Write raw bytes | Binary files |
| `Path` / `Paths` | `java.nio.file` | Modern, cross-platform file paths | Modern projects |
| `Files` | `java.nio.file` | One-liner read/write/copy/delete | Modern projects |
| `Files.lines()` | `java.nio.file` | Stream lines from a file | Large file processing |

---

## 14. Common Mistakes to Avoid

### ❌ Mistake 1 — Not Closing the File
```java
// ❌ BAD — if an exception occurs, close() is never called
FileWriter fw = new FileWriter("file.txt");
fw.write("data");
fw.close();  // skipped if write() throws!

// ✅ GOOD — always use try-with-resources
try (FileWriter fw = new FileWriter("file.txt")) {
    fw.write("data");
}
```

### ❌ Mistake 2 — Using the Wrong Stream Type
```java
// ❌ BAD — using FileReader for an image corrupts it
FileReader fr = new FileReader("photo.jpg");  // WRONG!

// ✅ GOOD
FileInputStream fis = new FileInputStream("photo.jpg");
```

### ❌ Mistake 3 — Loading a Huge File into Memory
```java
// ❌ BAD — crashes with OutOfMemoryError on a 10GB file
String all = Files.readString(Path.of("bigfile.log"));

// ✅ GOOD — stream it line by line
Files.lines(Path.of("bigfile.log")).forEach(System.out::println);
```

### ❌ Mistake 4 — Not Handling Exceptions
```java
// ❌ BAD — crashes the entire program if file is missing
public static void main(String[] args) throws Exception {
    String data = Files.readString(Path.of("missing.txt"));  // throws uncaught exception
}

// ✅ GOOD — handle it gracefully
try {
    String data = Files.readString(Path.of("missing.txt"));
} catch (IOException e) {
    System.err.println("File not found: " + e.getMessage());
}
```

### ❌ Mistake 5 — Forgetting the Append Flag
```java
// ❌ BAD — overwrites all previous content!
FileWriter fw = new FileWriter("log.txt");
fw.write("New entry");

// ✅ GOOD — appends to the existing content
FileWriter fw = new FileWriter("log.txt", true);
fw.write("New entry");
```

---

## 15. Interview Questions & Answers

> **Most frequently asked Java File Handling interview questions**

---

### ❓ Q1 — What is the difference between `FileReader` and `BufferedReader`?

**Answer:**

| | `FileReader` | `BufferedReader` |
|---|---|---|
| **Reads** | One character at a time | One line at a time (`readLine()`) |
| **Speed** | Slow — every character hits the disk | Fast — reads large chunks into a buffer |
| **Use case** | Rarely used alone | The standard for reading text files |
| **Memory** | Minimal | Uses a small internal buffer (default 8KB) |

`BufferedReader` wraps `FileReader`:
```java
BufferedReader br = new BufferedReader(new FileReader("file.txt"));
```

---

### ❓ Q2 — What is the difference between Byte Streams and Character Streams?

**Answer:**

| | Byte Streams | Character Streams |
|---|---|---|
| **Classes** | `FileInputStream`, `FileOutputStream` | `FileReader`, `FileWriter` |
| **Unit** | 1 byte (8 bits) | 1 character (16 bits in Java — Unicode) |
| **Use for** | Images, videos, PDFs, any binary file | Text files (.txt, .csv, .log) |
| **Encoding** | No encoding handling | Handles character encoding (UTF-8, etc.) |

> Use character streams for text. Use byte streams for everything else.

---

### ❓ Q3 — What is NIO and why is it better than traditional `java.io`?

**Answer:**

NIO stands for **New I/O**, introduced in Java 7 (`java.nio.file` package).

**Why it's better:**

| Feature | `java.io` | `java.nio` |
|---------|----------|-----------|
| Write a file | 8+ lines | 1 line (`Files.writeString`) |
| Read all lines | Loop + BufferedReader | `Files.readAllLines()` |
| Copy a file | Manual byte loop | `Files.copy()` |
| Error messages | Generic | Tells you exactly which file failed |
| Cross-platform paths | `File.separator` hacks | `Path` handles it automatically |
| File watching | Not supported | `WatchService` API |

---

### ❓ Q4 — What is try-with-resources and why should you use it?

**Answer:**

Try-with-resources (Java 7+) is a special `try` statement that automatically closes any resource (like a file) when the block finishes — whether normally or due to an exception.

```java
// Resource is automatically closed — no explicit close() needed
try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
    String line = br.readLine();
}
```

Without it, if an exception occurs before `close()`, the file handle is **leaked** — the OS keeps the file locked until your program terminates. This can cause data corruption and resource exhaustion in production systems.

---

### ❓ Q5 — What is the difference between `FileWriter` in overwrite mode vs. append mode?

**Answer:**
```java
// Overwrite mode (default) — deletes all existing content
new FileWriter("file.txt")         // or: new FileWriter("file.txt", false)

// Append mode — adds to the end of existing content
new FileWriter("file.txt", true)
```

In `NIO`:
```java
Files.writeString(path, content);                          // overwrite
Files.writeString(path, content, StandardOpenOption.APPEND); // append
```

---

### ❓ Q6 — How do you read a large file without running out of memory?

**Answer:**

Never use `Files.readString()` or `Files.readAllLines()` on large files — they load the entire file into memory.

Instead, use `Files.lines()` which returns a **lazy Stream**:
```java
try (Stream<String> lines = Files.lines(Path.of("huge.log"))) {
    lines.filter(l -> l.contains("ERROR"))
         .forEach(System.out::println);
}
// Only one line is in memory at a time
```

Or use `BufferedReader`:
```java
try (BufferedReader br = new BufferedReader(new FileReader("huge.log"))) {
    String line;
    while ((line = br.readLine()) != null) {
        // process one line at a time
    }
}
```

---

### ❓ Q7 — What is the difference between `Path` and `File`?

**Answer:**

| | `File` (legacy) | `Path` (modern) |
|---|---|---|
| Package | `java.io` | `java.nio.file` |
| Create | `new File("path")` | `Path.of("path")` |
| Operations | Methods on the object | `Files` utility class |
| Exception details | Generic `IOException` | Specific messages |
| Symlinks | Not supported | Fully supported |
| Watch for changes | Not supported | `WatchService` |

Prefer `Path` + `Files` for all new code.

---

### ❓ Q8 — Why use Streams API with files?

**Answer:**

The Streams API (`Files.lines()`) lets you process file data using **functional-style operations** — no explicit loops needed.

```java
// Count lines matching a pattern — one readable expression
long count = Files.lines(Path.of("log.txt"))
                  .filter(l -> l.contains("ERROR"))
                  .count();
```

Benefits:
- **Readable** — intent is clear at a glance
- **Lazy** — lines are read only as needed (memory-efficient)
- **Composable** — chain filter, map, sort, collect, etc.
- **Parallel** — add `.parallel()` for multi-core processing on huge files

---

## 16. Quick Cheat Sheet

| Task | Old `java.io` Way | Modern NIO Way |
|------|------------------|---------------|
| Write text to file | `new BufferedWriter(new FileWriter("f.txt"))` | `Files.writeString(Path.of("f.txt"), content)` |
| Read all text | `BufferedReader` + loop | `Files.readString(Path.of("f.txt"))` |
| Read line by line | `br.readLine()` in a loop | `Files.readAllLines(path)` or `Files.lines(path)` |
| Append to file | `new FileWriter("f.txt", true)` | `Files.writeString(path, s, StandardOpenOption.APPEND)` |
| Copy a file | Manual byte loop | `Files.copy(src, dest, StandardCopyOption.REPLACE_EXISTING)` |
| Delete a file | `new File("f.txt").delete()` | `Files.deleteIfExists(Path.of("f.txt"))` |
| Check if exists | `new File("f.txt").exists()` | `Files.exists(Path.of("f.txt"))` |
| Create directory | `new File("dir").mkdir()` | `Files.createDirectories(Path.of("a/b/c"))` |
| Get file size | `new File("f.txt").length()` | `Files.size(Path.of("f.txt"))` |
| Copy binary file | `FileInputStream` + `FileOutputStream` + buffer | `Files.copy(src, dest)` |
| Filter file lines | `BufferedReader` + if-statement | `Files.lines(path).filter(...)` |
| Count lines | `BufferedReader` + counter | `Files.lines(path).count()` |

---

> 🎯 **Mentor's Final Advice**
>
> To truly master Java file handling, practice these steps in order:
> 1. ✅ Create a file and write data to it
> 2. ✅ Read it back and display it
> 3. ✅ Append new data without erasing existing content
> 4. ✅ Copy a binary file (image or PDF)
> 5. ✅ Rewrite everything using `java.nio.file`
> 6. ✅ Build a mini project: log analyzer or student record system
>
> The difference between a beginner and a professional is not just knowing the APIs — it's knowing **when to use which one**, **how to handle errors gracefully**, and **how to avoid loading large files into memory**.
>
> Keep coding. Keep building. 🚀