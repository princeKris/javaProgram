# Java Arrays and Strings Tasks With Answers

## 1. Highest Passenger Count

```java
public class HighestPassengerCount {
    public static void main(String[] args) {
        int[] passengers = {42, 55, 38, 61};
        int highest = passengers[0];

        for (int count : passengers) {
            if (count > highest) {
                highest = count;
            }
        }

        System.out.println("Highest count = " + highest);
    }
}
```

## 2. Station Array

```java
public class StationArray {
    public static void main(String[] args) {
        String[] stations = {"Airport", "Guindy", "Central"};

        for (String station : stations) {
            System.out.println(station);
        }
    }
}
```

## 3. Route String

```java
public class RouteString {
    public static void main(String[] args) {
        String route = "Blue Line";

        System.out.println("Length = " + route.length());
        System.out.println(route.toUpperCase());
    }
}
```

## 4. StringBuilder

```java
public class RailPassBuilder {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Rail");
        text.append(" Pass");

        System.out.println(text);
    }
}
```

