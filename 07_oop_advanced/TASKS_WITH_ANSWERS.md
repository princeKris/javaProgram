# Java Advanced OOP Tasks With Answers

## 1. Machine Inheritance

```java
class Machine {
    void start() {
        System.out.println("Machine started");
    }
}

public class TicketMachine extends Machine {
    void printTicket() {
        System.out.println("Ticket printed");
    }

    public static void main(String[] args) {
        TicketMachine machine = new TicketMachine();
        machine.start();
        machine.printTicket();
    }
}
```

## 2. Override Charge

```java
class RideCharge {
    void calculateCharge() {
        System.out.println("Normal charge = 40");
    }
}

public class ExpressRide extends RideCharge {
    @Override
    void calculateCharge() {
        System.out.println("Express charge = 80");
    }

    public static void main(String[] args) {
        ExpressRide ride = new ExpressRide();
        ride.calculateCharge();
    }
}
```

## 3. Scannable Interface

```java
interface Scannable {
    void scan();
}

public class QrTicket implements Scannable {
    public void scan() {
        System.out.println("QR ticket scanned");
    }

    public static void main(String[] args) {
        QrTicket ticket = new QrTicket();
        ticket.scan();
    }
}
```

## 4. super Keyword

```java
class Gate {
    void open() {
        System.out.println("Gate opened");
    }
}

public class SmartGate extends Gate {
    void open() {
        System.out.println("Smart gate checking");
        super.open();
    }

    public static void main(String[] args) {
        SmartGate gate = new SmartGate();
        gate.open();
    }
}
```

