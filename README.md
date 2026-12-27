# DCIT 201 Assignment 1

**Name:** GIFTY NARTEY  
**Student ID:** 11074596  
**Repository:** https://github.com/GiftyNartey/dcit201-assignment1-java-11074596-.git

## How to run

Requires Java 16 or later. From the top folder:

```
cd q1-encapsulation
javac *.java
java WalletTest
cd ..
```
```
cd q2-inheritance
javac *.java
java VehicleTest
cd ..
```
```
cd q3-polymorphism
javac *.java
java PayrollTest
cd ..
```
```
cd q4-abstraction
javac *.java
java NotificationTest
cd ..
```

## Q1: Encapsulation

```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 1000: true
Transfer 500 to Kofi: true
Transfer to self: false
Transfer to null: false
Withdraw more than balance: false
Withdraw past daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 6500.00 | transactions: 3
Kofi Boateng (020****543): GHS 500.00 | transactions: 1
```

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. There is no `getPin()` because other code never needs to read the PIN; the wallet checks it itself. If `balance` were public, any code could set it to any value, including a negative one, and skip the PIN, the daily limit and the transaction count.

## Q2: Inheritance

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
Reg: GT-2222-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-3333-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4444-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GE-5555-25 | Capacity: 35 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

```
Vehicle
├── Trotro
├─ ─ Taxi
└── IntercityBus
    └── VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may override it.

## Q3: Polymorphism

```
S001 | Abena Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Addo | Commission | GHS 2500.00
I004 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Abena Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Addo sold GHS 20000.00
Kwame Asante is on a fixed amount
```

Compile-time polymorphism: the two `calculateBonus` methods are overloaded, and the compiler picks one from the arguments.

Run-time polymorphism: `calculatePay()` and `getRole()` are overridden. Although the array type is `Employee[]`, Java chooses the method from the actual object at run time (dynamic dispatch), so `toString()` shows each object's own role and pay.

## Q4: Abstraction

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc12345: New assignment posted. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder. Reminder. Reminder. ... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

Trying `new Notification("a", "b")` gives:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract, so it cannot be instantiated: it has methods with no body. It is an abstract class because all channels share fields, a constructor, getters and `send()`. `Schedulable` is an interface because it is only a capability that some channels have (SMS and email, not push).

## AI statement

I used Claude. It assisted me to write the code and draft the README.
