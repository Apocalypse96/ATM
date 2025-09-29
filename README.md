# ATM System (Java) – OOP, SOLID, and State Pattern

## Problem Statement
Design and implement an ATM system that adheres to OOP and SOLID principles, using the State pattern to model the ATM lifecycle. The ATM should support the following user operations:
- Insert card and enter PIN
- Balance inquiry
- Cash withdrawal
- Cash deposit
- Eject card / cancel

The system should enforce validation rules (e.g., incorrect PIN, insufficient funds, ATM cash limits) and separate concerns via interfaces for pluggable hardware/services (card reader, cash dispenser, bank service, I/O devices).

## Design Overview
- **OOP modeling**: Core entities include `ATM` (context), `Account`, `Card`, and transaction flows.
- **SOLID**:
  - **S**ingle Responsibility: States handle user interaction flow; services handle persistence/hardware; domain models hold data.
  - **O**pen/Closed: New states/services can be added via interfaces without modifying existing code.
  - **L**iskov Substitution: All state implementations respect the `ATMState` contract.
  - **I**nterface Segregation: Small focused interfaces (`BankService`, `CardReader`, `CashDispenser`, `Screen`, `Keypad`, `ReceiptPrinter`).
  - **D**ependency Inversion: `ATM` depends on abstractions (interfaces), not concrete implementations.
- **State Pattern**: `ATM` delegates behavior to its current `ATMState`:
  - `IdleState` → waiting for card
  - `HasCardState` → card inserted, awaiting PIN
  - `AuthenticatedState` → authenticated, allow transactions
  - `OutOfServiceState` → unavailable (e.g., no cash)

## UML – Class Diagram (Mermaid)
```mermaid
classDiagram
    class ATM {
      - ATMState state
      - BankService bankService
      - CardReader cardReader
      - CashDispenser cashDispenser
      - Screen screen
      - Keypad keypad
      - ReceiptPrinter receiptPrinter
      - int cashReserve
      + setState(ATMState)
      + insertCard(Card)
      + ejectCard()
      + enterPin(String)
      + selectBalance()
      + withdraw(int)
      + deposit(int)
    }

    class ATMState {
      <<interface>>
      + onEnter()
      + insertCard(Card)
      + ejectCard()
      + enterPin(String)
      + selectBalance()
      + withdraw(int)
      + deposit(int)
    }

    class IdleState
    class HasCardState
    class AuthenticatedState
    class OutOfServiceState

    class Account {
      - String accountNumber
      - String pinHash
      - int balance
      + credit(int)
      + debit(int)
    }

    class Card {
      - String cardNumber
      - String linkedAccountNumber
    }

    class BankService {
      <<interface>>
      + validatePin(String,String) bool
      + getAccount(String) Account
      + updateAccount(Account)
    }

    class CardReader {
      <<interface>>
      + retain(Card)
      + eject(Card)
    }

    class CashDispenser {
      <<interface>>
      + canDispense(int) bool
      + dispense(int)
    }

    class Screen {
      <<interface>>
      + show(String)
    }

    class Keypad {
      <<interface>>
      + readInput() String
    }

    class ReceiptPrinter {
      <<interface>>
      + print(String)
    }

    ATM --> ATMState
    ATMState <|.. IdleState
    ATMState <|.. HasCardState
    ATMState <|.. AuthenticatedState
    ATMState <|.. OutOfServiceState

    ATM --> BankService
    ATM --> CardReader
    ATM --> CashDispenser
    ATM --> Screen
    ATM --> Keypad
    ATM --> ReceiptPrinter

    BankService --> Account
    Card --> Account
```

## UML – State Transitions (Mermaid)
```mermaid
stateDiagram-v2
    [*] --> Idle
    Idle --> HasCard: insertCard
    HasCard --> Idle: ejectCard / invalidPIN (optionally retain)
    HasCard --> Authenticated: enterPin(valid)
    Authenticated --> Idle: ejectCard
    Authenticated --> OutOfService: atmOutOfCash
    Idle --> OutOfService: initNoCash
    OutOfService --> Idle: refillCash
```

## Key Design Choices
- **Non-interactive demo**: `Main` simulates a sequence of actions; I/O abstractions still exist for extensibility.
- **Integer currency units**: amounts are in cents to avoid floating-point issues.
- **In-memory bank**: `InMemoryBankService` simulates persistence for demonstration.

## How to Run
- Ensure Java 17+ is installed.
- Compile:
```bash
javac -d out $(find src -name "*.java")
```
- Run:
```bash
java -cp out Main
```

## Notes
- For production, plug real implementations behind the interfaces (e.g., hardware SDKs, DB).
- The design is intentionally clean and extensible for additional states and transactions.
