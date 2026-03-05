# Personal Expense Tracker (Desktop Application)

## Төслийн танилцуулга

Энэхүү төсөл нь хэрэглэгчдэд орлого болон зарлагын мэдээллээ 
хадгалах, харах, засварлах, устгах боломжийг олгох desktop 
суурьтай Хувийн санхүүгийн бүртгэлийн систем юм.

Төсөл нь Java 17 хэл дээр хөгжүүлэгдсэн бөгөөд H2 embedded 
өгөгдлийн сантай JDBC технологиор холбогддог.

Энэхүү төсөл нь Software Construction хичээлийн Lab 3, 4, 5 
даалгавруудыг нэгтгэн Clean Architecture (Ports & Adapters) 
загварын дагуу хэрэгжүүлсэн.


## Архитектурын зарчим

Төсөл нь Clean Architecture / Hexagonal Architecture загварыг 
дагаж, дараах түвшнүүдэд хуваагдсан:

### 1. Domain Layer (Core)

- `Transaction` – домэйн entity
- `BalanceManager` – бизнес логик
- `BalanceObserver` – observer interface

Domain layer нь ямар нэгэн database, framework-ээс хараат бус.


### 2. Ports Layer

- `ITransactionRepository` – өгөгдөл хадгалах гэрээ (interface)

Domain болон Application layer нь зөвхөн энэ interface-ээс 
хамааралтай.

### 3. Application Layer (Use Case)

- `SubmitTransactionService`
- `SubmitTransactionCommand`
- `SubmitTransactionResult`

Use case нь repository-г constructor injection ашиглан авдаг.
Infrastructure layer-ийг шууд мэдэхгүй.

### 4. Infrastructure Layer (Adapters)

- `DatabaseConnection` – Singleton Pattern
- `JdbcTransactionRepository` – DAO implementation (H2)
- `RepositoryFactory` – Factory Pattern

Энэ хэсэг нь техникийн хэрэгжилтийг гүйцэтгэнэ.


### 5. UI Layer

- `Main`
- `ConsoleBalanceObserver`

UI нь зөвхөн Application layer-ийг ашигладаг.


## Ашигласан Design Patterns

- Singleton Pattern (DatabaseConnection)
- Factory Pattern (RepositoryFactory)
- DAO Pattern (JdbcTransactionRepository)
- Observer Pattern (BalanceManager)


## Өгөгдлийн сан

Database: H2 (Embedded File Database)

Configuration:
H2 нь `.mv.db` файл үүсгэж, програм унтарсны дараа 
өгөгдлийг хадгална.

## Unit Testing (Lab 4)

- SubmitTransactionService unit test
- Fake repository ашигласан
- mvn test ашиглан ажиллана

## Build & Run

### Build хийх
mvn clean package

### Test ажиллуулах
mvn test


### Main ажиллуулах

IDE-ээс `Main` class-ийг run хийнэ.


## Ultimate Persistence Test (Lab 5 DoD)

1. Програмыг ажиллуулна
2. Шинэ transaction нэмнэ
3. Програмыг бүрэн зогсооно
4. Дахин ажиллуулна
5. Өмнөх transaction харагдана

Энэ нь H2 embedded file-д өгөгдөл хадгалагдсаныг нотолно.

## Дүгнэлт

Энэхүү төсөл нь:

- Clean Architecture
- Dependency Inversion Principle
- Constructor Injection
- Unit Testing
- H2 Database Integration

зэрэг ойлголтуудыг бодитоор хэрэгжүүлсэн 
бүрэн ажиллагаатай desktop систем юм.