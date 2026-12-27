# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Damoah Ebenezer
**Student ID:** 22488654
**Repository:** https://github.com/DAMOAHGH/dcit201-assignment1-java-22488654

Needs JDK 17 or newer (Q3 and Q4 use pattern matching with `instanceof`). There are no package statements, and each question compiles and runs on its own.

## Question 1: Encapsulation (Mobile Money Wallet)

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
--- Deposits ---
Esi deposits 2500 -> OK
Esi deposits -5 -> REJECTED
Esi deposits 0 -> REJECTED
--- Withdrawals ---
Esi withdraws 100 with the wrong PIN -> REJECTED
Esi withdraws 300 -> OK
Esi withdraws -10 -> REJECTED
--- Transfers ---
Esi sends 450 to Kofi -> OK
Esi sends 50 to herself -> REJECTED
Esi sends 50 to null -> REJECTED
Kofi withdraws 1000 (he has 450) -> REJECTED
--- Daily limit of 5000.0 ---
Esi has used 750 of her limit and has GHS 10750.0
Esi withdraws 4300 (total would be 5050) -> REJECTED
Esi withdraws 4250 (total exactly 5000) -> OK
Esi withdraws 1 more -> REJECTED
Esi sends 100 to Kofi (transfers count too) -> REJECTED
--- PIN change ---
Change PIN with a wrong old PIN -> REJECTED
Change PIN to 3 digits -> REJECTED
Change PIN to 7777 -> OK
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Final wallets ---
Esi Quartey (024****110): GHS 6500.00   transactions: 5
Kofi Mensimah (050****909): GHS 450.00   transactions: 1
```

### In your README

**Why there is no `setBalance()`.** The balance is money, and money should only move through the methods that check the rules. A setter would let any code skip the PIN check, the daily limit and the transaction count by just writing a number. With only `deposit`, `withdraw` and `transfer`, every change is validated.

**Why there is no `getPin()`.** Nobody outside the wallet needs to read the PIN. The class only has to compare a typed PIN with the stored one, and `isCorrectPin()` does that privately. A getter would give the secret to any code that asks for it.

**What could go wrong if `balance` were public.** Any other class could do `wallet.balance = 999999;`, or set a negative balance, and none of the rules would run. The wallet could no longer guarantee that its money is correct. A `private` field means the only way in is through the checked methods.

## Question 2: Inheritance (Transport Fares)

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Trip length: 20.0 km
1. Reg: GN-2045-24 | Capacity: 18 | Route: Ashaiman - Tema Station
   Fare: GHS 18.50
2. Reg: GS-5532-23 | Capacity: 4 | Air-conditioned
   Fare: GHS 48.00
3. Reg: BA-7781-22 | Capacity: 55 | Company: Metro Mass Transit
   Fare: GHS 90.00
4. Reg: GE-4410-25 | Capacity: 32 | Company: Aayalolo Express | Wi-Fi: available
   Fare: GHS 165.00
Extra: Reg: GS-1200-20 | Capacity: 4 | No A/C
   Fare: GHS 40.00
```

### In your README

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

I temporarily added `getRegistrationNumber()` to `Taxi`, and the compiler said:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`Vehicle` declares `getRegistrationNumber()` as `final`. A `final` method cannot be overridden, so a subclass such as `Taxi` is not allowed to replace it. This keeps the registration number behaving the same for every vehicle type. I removed the test method afterwards.

## Question 3: Polymorphism (Staff Payroll)

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
Payroll for the month:
  S201 | Efua Sarpong | Salaried | GHS 4800.00
  S202 | Joe Annan | Hourly | GHS 3784.00
  S203 | Mavis Opoku | Commission | GHS 3270.00
  S204 | Kelvin Asare | Intern | GHS 1200.00
Total payroll: GHS 13054.00
Efua Sarpong, default bonus: GHS 480.00
Efua Sarpong, 15% bonus: GHS 720.00
Descriptions:
  Efua Sarpong: fixed amount, no hours or sales
  Joe Annan: 168.0 hours worked
  Mavis Opoku: sales of GHS 42000.00
  Kelvin Asare: fixed amount, no hours or sales
Under 160 hours: S205 | Ama Tetteh | Hourly | GHS 2200.00
Exactly 160 hours: S206 | Paa Kwesi | Hourly | GHS 3520.00
```

### In your README

**Compile-time polymorphism.** The two `calculateBonus` methods in `Payroll` are overloaded: same name, different parameter lists. The compiler decides which one to call from the arguments written in the code.

**Run-time polymorphism.** `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. Which version runs is decided while the program is running, from the actual object. This is used by `toString()` and `totalPayroll()`.

**Why each employee prints the right role from an `Employee[]`.** The array type only limits which methods I can call. When `getRole()` is called, Java looks at the real object in that position and runs that class's version, so the `Intern` object says "Intern" and the `HourlyEmployee` object says "Hourly". This is dynamic method dispatch.

## Question 4: Abstraction (Student Notification Service)

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
The long SMS has 219 characters.

SMS -> 0200123456 | Reminder: DCIT 201 lab is toda... | GHS 0.05
SMS -> 0244567890 | Notice to all level 100 studen... | GHS 0.10
Could not send SMS: '024456789' is not a valid recipient
Email -> registry@ug.edu.gh | Your course registration is co... | GHS 0.00
Could not send Email: 'registry@ugedugh' is not a valid recipient
Push -> tok_aB3dE6gH9jK2 | Your timetable has changed. | GHS 0.00
Could not send Push: 'abc_aB3dE6gH9jK2' is not a valid recipient
Total cost: GHS 0.15

Scheduled SMS to 0200123456 at 2026-12-28 09:30
Scheduled SMS to 0244567890 at 2026-12-28 09:30
Scheduled email to registry@ug.edu.gh at 2026-12-28 09:30
```

### In your README

Writing `new Notification("0200123456", "hi")` in `main` gave:

```
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0200123456", "hi");
                         ^
1 error
```

`Notification` is abstract. It declares methods (`getChannel`, `isValidRecipient`, `getCost`) without bodies, so it is incomplete, and Java does not allow an object of an incomplete class. Only concrete subclasses like `SmsNotification` can be created.

**Why `Notification` is an abstract class and `Schedulable` is an interface.** Every notification shares fields (recipient and message) and behaviour (`send()`), so a parent class is the right place for that shared code. Scheduling is just an ability that some notifications have and others do not, and an interface describes an ability. A class can only extend one parent, but it can implement as many interfaces as it needs, and `PushNotification` simply does not implement this one.

## Use of AI tools

NO AI tool was used