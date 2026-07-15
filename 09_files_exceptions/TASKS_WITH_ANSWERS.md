# Java Files and Exceptions Tasks With Answers

## 1. Number Format Exception

```java
public class ParseStationNumber {
    public static void main(String[] args) {
        try {
            int number = Integer.parseInt("A12");
            System.out.println(number);
        } catch (NumberFormatException error) {
            System.out.println("Invalid number format");
        }
    }
}
```

## 2. Platform Validation

```java
public class PlatformValidation {
    public static void main(String[] args) {
        int platform = 0;

        try {
            if (platform < 1) {
                throw new IllegalArgumentException("Platform must start from 1");
            }
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
```

## 3. Write Gate Log

```java
import java.io.FileWriter;
import java.io.IOException;

public class WriteGateLog {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("gate_log.txt")) {
            writer.write("Gate opened at Central");
            System.out.println("Log written");
        } catch (IOException error) {
            System.out.println("File error");
        }
    }
}
```

## 4. Read Gate Log

```java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadGateLog {
    public static void main(String[] args) {
        try (Scanner reader = new Scanner(new File("gate_log.txt"))) {
            if (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException error) {
            System.out.println("File not found");
        }
    }
}
```

