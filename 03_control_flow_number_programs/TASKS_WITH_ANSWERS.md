# Java Control Flow and Number Programs Tasks With Answers

## 1. Senior Fare

```java
public class SeniorFare {
    public static void main(String[] args) {
        int passengerAge = 64;

        if (passengerAge >= 60) {
            System.out.println("Senior fare");
        } else {
            System.out.println("Regular fare");
        }
    }
}
```

## 2. Zone Switch

```java
public class ZoneSwitch {
    public static void main(String[] args) {
        int zone = 2;

        switch (zone) {
            case 2:
                System.out.println("Central Zone");
                break;
            default:
                System.out.println("Other Zone");
        }
    }
}
```

## 3. Platform Countdown

```java
public class PlatformCountdown {
    public static void main(String[] args) {
        for (int platform = 5; platform >= 1; platform--) {
            System.out.print(platform + " ");
        }
    }
}
```

## 4. Palindrome Ticket

```java
public class PalindromeTicket {
    public static void main(String[] args) {
        int ticketNumber = 24642;
        int original = ticketNumber;
        int reverse = 0;

        while (ticketNumber > 0) {
            reverse = reverse * 10 + ticketNumber % 10;
            ticketNumber /= 10;
        }

        System.out.println(original == reverse ? "Palindrome ticket" : "Not palindrome ticket");
    }
}
```

