# AGENTS.md

Guidance for AI coding agents working in this Java repository.
Goal: write clean, maintainable Java using Object-Oriented Design (OOD) patterns the way a professional developer would.

> **Abbreviations used in this file**
> - **OOD** = Object-Oriented Design: planning software as cooperating objects.
> - **GoF** = Gang of Four: the four authors of the book *Design Patterns* (1994) that defined 23 classic patterns.
> - **SOLID** = five design principles (Single responsibility, Open/closed, Liskov substitution, Interface segregation, Dependency inversion).
> - **DRY** = Don't Repeat Yourself: each piece of knowledge lives in one place.
> - **KISS** = Keep It Simple, Stupid: prefer the simplest design that works.
> - **YAGNI** = You Aren't Gonna Need It: don't build features "just in case".
> - **DI** = Dependency Injection: pass an object's collaborators in from outside instead of creating them inside.
> - **DTO** = Data Transfer Object: a simple object that only carries data.
> - **API** = Application Programming Interface: the public methods other code uses.
> - **JDK** = Java Development Kit.
> - **UML** = Unified Modeling Language: diagrams for classes and their relationships.

---

## 1. Core Rules

1. **Principles first, patterns second.** Apply SOLID, DRY, KISS, and YAGNI before reaching for a pattern.
   *Example:* If a method has two `if` branches choosing behavior, a plain method may be enough. Do not add a Strategy pattern until there are three or more variants or the variants are expected to grow.
2. **Never force a pattern.** A pattern must solve a real, present problem. State the problem in a comment or the PR (Pull Request) description.
3. **Prefer composition over inheritance.** Hold a collaborator in a field instead of extending a class.
   *Example:* Give `Car` an `Engine` field rather than making `Car extends Engine`.
4. **Program to interfaces.** Declare variables as the interface type.
   *Example:* `List<String> names = new ArrayList<>();` not `ArrayList<String> names = ...`.
5. **Keep changes small and focused.** One pattern or refactor per change. Do not rewrite unrelated code.

---

## 2. SOLID Quick Reference

| Principle | Meaning | Example |
|---|---|---|
| **S**ingle Responsibility | A class has one reason to change. | `InvoicePrinter` prints; `InvoiceCalculator` calculates. Never one `Invoice` class doing both. |
| **O**pen/Closed | Open to extension, closed to modification. | Add a new `PayPalPayment` class instead of editing a giant `switch` in `PaymentService`. |
| **L**iskov Substitution | A subclass must work wherever its parent works. | If `Bird` has `fly()`, a `Penguin extends Bird` that throws on `fly()` breaks this rule. Split into `FlyingBird`. |
| **I**nterface Segregation | Many small interfaces beat one large one. | Use `Readable` and `Writable`, not one `FileOperations` with 12 methods. |
| **D**ependency Inversion | Depend on abstractions, not concrete classes. | `OrderService` depends on `PaymentGateway` (interface), not `StripeGateway` (class). |

---

## 3. Pattern Selection Guide

Pick the pattern from the problem, not the other way around.

| Problem you have | Pattern | Category |
|---|---|---|
| Many `if/else` or `switch` choosing an algorithm | Strategy | Behavioral |
| Object creation logic is complex or varies by type | Factory Method / Abstract Factory | Creational |
| Constructor has many optional parameters | Builder | Creational |
| Exactly one shared instance is required | Singleton (use sparingly) | Creational |
| Add behavior to an object without subclassing | Decorator | Structural |
| Incompatible interfaces must work together | Adapter | Structural |
| Hide a complex subsystem behind a simple API | Facade | Structural |
| One object must notify many others of changes | Observer | Behavioral |
| Undo/redo, queues, or logging of operations | Command | Behavioral |
| Behavior changes with an object's state | State | Behavioral |
| Same skeleton, different steps | Template Method | Behavioral |
| Tree structures treated uniformly | Composite | Structural |

---

## 4. Pattern Examples (Java)

Follow these shapes when implementing patterns.

### 4.1 Strategy: swap algorithms at runtime
**Use when:** behavior varies and you want to avoid a growing `switch`.

```java
public interface DiscountStrategy {
    double apply(double price);
}

public class StudentDiscount implements DiscountStrategy {
    @Override public double apply(double price) { return price * 0.90; }
}

public class NoDiscount implements DiscountStrategy {
    @Override public double apply(double price) { return price; }
}

public class Checkout {
    private final DiscountStrategy discount;

    public Checkout(DiscountStrategy discount) { // DI via constructor
        this.discount = discount;
    }

    public double total(double price) { return discount.apply(price); }
}

// Usage
double total = new Checkout(new StudentDiscount()).total(100.0); // 90.0
```

### 4.2 Factory Method: hide object creation
**Use when:** the caller should not know which concrete class is created.

```java
public interface Notification { void send(String message); }

public class EmailNotification implements Notification {
    @Override public void send(String message) { /* send email */ }
}

public class SmsNotification implements Notification {
    @Override public void send(String message) { /* send SMS */ }
}

public final class NotificationFactory {
    private NotificationFactory() {}

    public static Notification create(String type) {
        return switch (type) {
            case "EMAIL" -> new EmailNotification();
            case "SMS"   -> new SmsNotification();
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}
```
SMS = Short Message Service.

### 4.3 Builder: readable construction
**Use when:** a class has 4+ fields, several optional.

```java
public final class User {
    private final String name;
    private final String email;
    private final int age;

    private User(Builder b) { this.name = b.name; this.email = b.email; this.age = b.age; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String name; private String email; private int age;
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder age(int age) { this.age = age; return this; }
        public User build() { return new User(this); }
    }
}

// Usage
User u = User.builder().name("Ann").email("ann@example.com").age(30).build();
```
On Java 16+ prefer a `record` for simple immutable data; use Builder only when construction is complex.

### 4.4 Singleton: one instance (use sparingly)
**Prefer** DI-managed single instances (for example, Spring beans). If a manual Singleton is unavoidable, use the enum form (thread-safe by the JVM, Java Virtual Machine).

```java
public enum AppConfig {
    INSTANCE;
    private final Properties props = new Properties();
    public String get(String key) { return props.getProperty(key); }
}
```

### 4.5 Observer: notify subscribers
**Use when:** many objects react to one object's changes.

```java
public interface PriceListener { void onPriceChanged(double newPrice); }

public class Stock {
    private final List<PriceListener> listeners = new ArrayList<>();
    public void subscribe(PriceListener l) { listeners.add(l); }
    public void setPrice(double price) {
        listeners.forEach(l -> l.onPriceChanged(price));
    }
}

// Usage
Stock s = new Stock();
s.subscribe(p -> System.out.println("Alert: " + p));
s.setPrice(42.5); // prints "Alert: 42.5"
```

### 4.6 Decorator: add behavior by wrapping
```java
public interface Coffee { double cost(); }

public class BasicCoffee implements Coffee {
    @Override public double cost() { return 2.0; }
}

public class MilkDecorator implements Coffee {
    private final Coffee inner;
    public MilkDecorator(Coffee inner) { this.inner = inner; }
    @Override public double cost() { return inner.cost() + 0.5; }
}

// Usage
Coffee c = new MilkDecorator(new BasicCoffee()); // cost() = 2.5
```

### 4.7 Adapter: make interfaces fit
```java
public interface MediaPlayer { void play(String file); }

public class LegacyAudioLib { public void playMp3(String path) { /* ... */ } }

public class LegacyAudioAdapter implements MediaPlayer {
    private final LegacyAudioLib lib = new LegacyAudioLib();
    @Override public void play(String file) { lib.playMp3(file); }
}
```
MP3 = MPEG Audio Layer III, a compressed audio format.

### 4.8 Facade: one simple entry point
```java
public class OrderFacade {
    private final InventoryService inventory;
    private final PaymentService payment;
    private final ShippingService shipping;

    public OrderFacade(InventoryService i, PaymentService p, ShippingService s) {
        this.inventory = i; this.payment = p; this.shipping = s;
    }

    public void placeOrder(Order order) {
        inventory.reserve(order);
        payment.charge(order);
        shipping.schedule(order);
    }
}
```

### 4.9 Command: operations as objects (undo/redo)
```java
public interface Command { void execute(); void undo(); }

public class AddTextCommand implements Command {
    private final StringBuilder doc; private final String text;
    public AddTextCommand(StringBuilder doc, String text) { this.doc = doc; this.text = text; }
    @Override public void execute() { doc.append(text); }
    @Override public void undo() { doc.setLength(doc.length() - text.length()); }
}
```

### 4.10 Template Method: fixed steps, flexible parts
```java
public abstract class ReportGenerator {
    public final void generate() {   // final: the order cannot change
        loadData();
        format();
        export();
    }
    protected abstract void loadData();
    protected abstract void format();
    protected void export() { System.out.println("Exported"); } // default step
}
```

---

## 5. Anti-Patterns (Avoid These)

| Anti-pattern | What it is | Example fix |
|---|---|---|
| **God Class** | One class that knows and does everything. | Split `AppManager` into `UserService`, `OrderService`, `ReportService`. |
| **Overused Singleton** | Global state hidden in static access. | Inject the object through the constructor. |
| **Anemic Domain Model** | Objects with only getters/setters, logic elsewhere. | Move `calculateTotal()` into `Order` itself. |
| **Pattern Overload** | Adding patterns "to look professional". | Delete the Factory if only one class is ever created (YAGNI). |
| **Deep Inheritance** | Chains like `A > B > C > D > E`. | Use composition or interfaces. |
| **Primitive Obsession** | Using `String` or `int` for every concept. | Create `Email` or `Money` value types. |

---

## 6. Code Style and Conventions

- **Naming:** classes `PascalCase`, methods and variables `camelCase`, constants `UPPER_SNAKE_CASE`, packages lowercase.
- **Pattern names in class names** only where it helps: `PaymentStrategy`, `UserBuilder`, `NotificationFactory`.
- **Immutability:** make fields `final` by default; prefer `record` for plain data (Java 16+).
- **Null safety:** return `Optional<T>` instead of `null` for "maybe empty" results; validate with `Objects.requireNonNull`.
- **Exceptions:** throw specific exceptions with a clear message; never swallow with an empty `catch`.
- **Access:** keep fields `private`; expose the smallest possible public API.
- **Comments:** explain *why*, not *what*. Add Javadoc (Java documentation comments `/** ... */`) to every public class and method.
- **Package layout (suggested):**
  ```
  com.company.app
  ├── domain       // entities, value objects, business rules
  ├── service      // use cases / application logic
  ├── repository   // data access interfaces
  ├── infra        // implementations (database, external APIs)
  └── web          // controllers / entry points
  ```

---

## 7. Testing Rules

- Use **JUnit 5** (Java unit testing framework) with **Mockito** (mocking library).
- Test behavior through the public API, not private methods.
- Design for testability: constructor injection lets you pass a fake.

```java
@Test
void studentDiscountReducesPriceByTenPercent() {
    Checkout checkout = new Checkout(new StudentDiscount());
    assertEquals(90.0, checkout.total(100.0), 0.001);
}
```

- Name tests by behavior: `shouldRejectOrderWhenStockIsZero`.
- Every new pattern implementation needs at least one test per concrete variant.
- Run the full test suite before declaring work complete.

---

## 8. Agent Workflow

When given a task, follow these steps:

1. **Read first.** Inspect existing code and conventions before editing. Match the project's style.
2. **Identify the problem.** Say in one sentence what is hard (for example, "payment type logic is a growing `switch`").
3. **Choose the simplest fix.** Apply the Pattern Selection Guide (Section 3). If no pattern is needed, say so and write plain code.
4. **Implement in small steps.** Interface first, then implementations, then wiring.
5. **Add or update tests.**
6. **Build and test.** Run the project's commands (see Section 9) and fix failures.
7. **Summarize.** Explain what changed, which pattern was used, and why, with a short usage example.

### Do
- Ask for clarification when requirements are ambiguous.
- Keep public APIs backward compatible unless told otherwise.
- Mention trade-offs (for example, "Decorator adds flexibility but more small classes").

### Do Not
- Do not add new dependencies without approval.
- Do not rename or move many files in one change.
- Do not commit secrets (passwords, API keys, tokens).
- Do not leave `TODO` placeholders or dead code.

---

## 9. Build and Run Commands

Adjust to the project's build tool.

```bash
# Maven
mvn clean verify        # compile + run tests
mvn test                # tests only

# Gradle
./gradlew clean build   # compile + run tests
./gradlew test          # tests only
```

---

## 10. Pre-Merge Checklist

- [ ] Problem is clearly stated, and the pattern (if any) solves it
- [ ] SOLID principles respected; no God Class created
- [ ] Depends on interfaces; dependencies injected
- [ ] Fields are `private` and `final` where possible
- [ ] Public classes and methods have Javadoc
- [ ] Tests added and passing
- [ ] No unused imports, dead code, or commented-out code
- [ ] No new anti-patterns introduced