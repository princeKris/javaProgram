# Java Advanced OOP Practice Tasks

Unique Java theme: ticket machines and transport devices.

1. Create parent class `Machine` with `start()`, and child class `TicketMachine` with `printTicket()`.
   Example output:
   ```text
   Machine started
   Ticket printed
   ```

2. Override `calculateCharge()` in child class `ExpressRide`.
   Example output:
   ```text
   Express charge = 80
   ```

3. Create interface `Scannable` with method `scan()`. Implement it in class `QrTicket`.
   Example output:
   ```text
   QR ticket scanned
   ```

4. Use `super` in child class `SmartGate` to call parent `open()` after printing child message.
   Example output:
   ```text
   Smart gate checking
   Gate opened
   ```

