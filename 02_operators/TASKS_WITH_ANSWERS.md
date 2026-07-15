# Java Operators Tasks With Answers

## 1. Full Rides

```java
public class FullRides {
    public static void main(String[] args) {
        int cardBalance = 250;
        int rideCost = 35;

        System.out.println("Full rides = " + (cardBalance / rideCost));
    }
}
```

## 2. Entry Allowed

```java
public class EntryAllowed {
    public static void main(String[] args) {
        int balance = 80;

        System.out.println("Entry allowed: " + (balance >= 50));
    }
}
```

## 3. Scan Approval

```java
public class ScanApproval {
    public static void main(String[] args) {
        boolean gateOpen = true;
        boolean cardValid = false;

        System.out.println("Scan approved: " + (gateOpen && cardValid));
    }
}
```

## 4. Reward Points

```java
public class RewardPoints {
    public static void main(String[] args) {
        int rewardPoints = 12;
        rewardPoints += 8;
        rewardPoints *= 2;

        System.out.println("Reward points = " + rewardPoints);
    }
}
```

