# Java OOP Basics Tasks With Answers

## 1. MetroCard Object

```java
public class MetroCard {
    String cardId = "MC101";
    int balance = 300;

    public static void main(String[] args) {
        MetroCard card = new MetroCard();
        System.out.println(card.cardId);
        System.out.println(card.balance);
    }
}
```

## 2. Gate Display Method

```java
public class GateDisplay {
    void showWelcome() {
        System.out.println("Welcome passenger");
    }

    public static void main(String[] args) {
        GateDisplay display = new GateDisplay();
        display.showWelcome();
    }
}
```

## 3. Ride Constructor

```java
public class Ride {
    String from;
    String to;

    Ride(String from, String to) {
        this.from = from;
        this.to = to;
    }

    public static void main(String[] args) {
        Ride ride = new Ride("Alandur", "Central");
        System.out.println(ride.from + " to " + ride.to);
    }
}
```

## 4. CardWallet Encapsulation

```java
public class CardWallet {
    private int balance;

    public void recharge(int amount) {
        balance += amount;
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        CardWallet wallet = new CardWallet();
        wallet.recharge(500);
        System.out.println("Balance = " + wallet.getBalance());
    }
}
```

