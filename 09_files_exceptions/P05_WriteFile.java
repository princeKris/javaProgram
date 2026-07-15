// Topic: Write file
// Definition: File writing saves data into a file.
// Explanation: FileWriter can write text into a file.

import java.io.FileWriter;
import java.io.IOException;

public class P05_WriteFile {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("java_notes.txt")) {
            writer.write("Learning Java file handling");
            System.out.println("File written");
        } catch (IOException error) {
            System.out.println("File error");
        }
    }
}

