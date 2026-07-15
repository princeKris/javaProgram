# Java Methods Tasks With Answers

## 1. Gate Message

```java
public class GateMessage {
    static void printGateMessage() {
        System.out.println("Please tap your card");
    }

    public static void main(String[] args) {
        printGateMessage();
    }
}
```

## 2. Fare Method

```java
public class FareMethod {
    static int calculateFare(int stations) {
        return stations * 12;
    }

    public static void main(String[] args) {
        System.out.println("Fare = " + calculateFare(6));
    }
}
```

## 3. Pass Type Overloading

```java
public class PassTypeOverloading {
    static void passType(int days) {
        System.out.println(days + " day pass");
    }

    static void passType(String name) {
        System.out.println(name + " pass");
    }

    public static void main(String[] args) {
        passType(30);
        passType("Student");
    }
}
```

## 4. Total Passengers

```java
public class TotalPassengers {
    static void totalPassengers(int... counts) {
        int total = 0;
        for (int count : counts) {
            total += count;
        }
        System.out.println("Total passengers = " + total);
    }

    public static void main(String[] args) {
        totalPassengers(12, 18, 20);
    }
}
```

