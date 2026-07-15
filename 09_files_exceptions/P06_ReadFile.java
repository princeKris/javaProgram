// Topic: Read file
// Definition: File reading loads data from a file.
// Explanation: Scanner can read file content line by line.

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class P06_ReadFile {
    public static void main(String[] args) {
        try (Scanner reader = new Scanner(new File("java_notes.txt"))) {
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException error) {
            System.out.println("File not found");
        }
    }
}

