# Java Basics Tasks With Answers

## 1. App Details

```java
public class AppDetails {
    public static void main(String[] args) {
        String appName = "MetroCard";
        int version = 2;
        boolean active = true;

        System.out.println("App: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Active: " + active);
    }
}
```

## 2. Total Fare

```java
public class TotalFare {
    public static void main(String[] args) {
        double baseFare = 18.50;
        int rides = 4;

        System.out.println("Total fare = " + (baseFare * rides));
    }
}
```

## 3. Station Code Input

```java
import java.util.Scanner;

public class StationCodeInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String stationCode = input.next();

        System.out.println("Station code: " + stationCode);
        input.close();
    }
}
```

## 4. Remaining Rides

```java
public class RemainingRides {
    public static void main(String[] args) {
        final int MAX_RIDES = 10;
        int usedRides = 6;

        System.out.println("Remaining rides = " + (MAX_RIDES - usedRides));
    }
}
```

