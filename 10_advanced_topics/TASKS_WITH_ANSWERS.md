# Java Advanced Topics Tasks With Answers

## 1. AppMode Enum

```java
enum AppMode {
    ONLINE, OFFLINE, MAINTENANCE
}

public class AppModeTask {
    public static void main(String[] args) {
        AppMode mode = AppMode.MAINTENANCE;
        System.out.println(mode);
    }
}
```

## 2. Generic Locker

```java
class Locker<T> {
    T item;

    Locker(T item) {
        this.item = item;
    }

    void show() {
        System.out.println(item);
    }
}

public class LockerTask {
    public static void main(String[] args) {
        Locker<String> locker = new Locker<>("Helmet");
        locker.show();
    }
}
```

## 3. Lambda Seconds

```java
interface TimeConverter {
    int toSeconds(int minutes);
}

public class LambdaSeconds {
    public static void main(String[] args) {
        TimeConverter converter = minutes -> minutes * 60;
        System.out.println("Seconds = " + converter.toSeconds(15));
    }
}
```

## 4. Stream Names

```java
import java.util.Arrays;
import java.util.List;

public class StreamNames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Anu", "Arun", "Bala");

        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);
    }
}
```

