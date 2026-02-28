# Personal Expense Tracker (Desktop Application)

## Төслийн танилцуулга

Энэхүү төсөл нь хэрэглэгчдэд орлого болон зарлагын мэдээллээ хадгалах, 
харах, засварлах, устгах боломжийг олгох desktop суурьтай Хувийн 
санхүүгийн бүртгэлийн систем юм.

Төслийг Java хэл дээр хөгжүүлсэн бөгөөд MySQL өгөгдлийн сантай 
JDBC технологи ашиглан холбогдоно.

Төслийн гол зорилго нь Clean Architecture зарчмыг бодитоор хэрэгжүүлэх 
мөн дараах зохиомжийн үлгэрүүдийг (Design Patterns) ашиглахад оршино:

- Singleton Pattern
- Factory Pattern
- DAO (Data Access Object)
- Observer Pattern

---

## Системийн шаардлага

- Java 17 болон түүнээс дээш хувилбар
- MySQL сервер
- Maven
- JDBC драйвер

---

## Архитектурын бүтэц

Төсөл нь Clean Architecture зарчмын дагуу дараах түвшнүүдэд хуваагдсан:

### 1. Core Layer (Домэйн түвшин)

- `entities` – Transaction entity
- `ports` – ITransactionRepository интерфейс

Энэ түвшин нь системийн бизнес логикийг агуулдаг бөгөөд 
өгөгдлийн сантай шууд холбогдохгүй.

### 2. Infrastructure Layer (Өгөгдлийн сангийн түвшин)

- `DatabaseConnection` – Singleton Pattern
- `JdbcTransactionRepository` – DAO хэрэгжилт

Энэ хэсэг нь MySQL өгөгдлийн сантай JDBC ашиглан холбогдож,
CRUD үйлдлүүдийг гүйцэтгэнэ.

### 3. Config Layer

- `RepositoryFactory` – Factory Pattern

Repository объект үүсгэх үүрэгтэй бөгөөд 
UI layer нь Infrastructure layer-ийг шууд мэдэхгүй байх нөхцөлийг хангана.

### 4. UI Layer

- `Main` класс
- `ConsoleBalanceObserver`

Энэ хэсэг нь хэрэглэгчийн интерфэйсийг агуулна.
Одоогоор консолоор ажиллах бөгөөд системтэй харилцах үүрэгтэй.

---

## Өгөгдлийн сан

- Database: MySQL  
- Schema: `expense_tracker`  
- Table: `transactions`

### Table бүтэц:

- `id` – Primary Key (Auto Increment)
- `type` – INCOME / EXPENSE
- `amount`
- `description`
- `date`

---

## Тохиргоо

Өгөгдлийн сангийн холболтын мэдээлэл:

src/main/resources/database.properties файлд хадгалагдана.

Тус файлд MySQL серверийн URL, хэрэглэгчийн нэр, нууц үг зэрэг мэдээлэл 
агуулагдана.

Аюулгүй байдлын үүднээс уг файл нь `.gitignore` дотор орсон бөгөөд 
Git дээр commit хийгдэхгүй.

---

## Системийн боломжууд (CRUD)

- Шинэ гүйлгээ нэмэх (Create)
- Бүх гүйлгээг харах (Read)
- Гүйлгээ засварлах (Update)
- Гүйлгээ устгах (Delete)
- Баланс автоматаар тооцоолох (Observer Pattern ашигласан)

---

## Ашигласан технологи

- Java 17
- Maven
- MySQL
- JDBC
- Eclipse IDE

---

## Дүгнэлт

Энэхүү төсөл нь Clean Architecture зарчмыг хэрэгжүүлсэн,
өгөгдлийн сангийн аюулгүй холболттой, зохиомжийн үлгэрүүдийг 
бодитоор ашигласан desktop суурьтай програм юм.

Архитектурын зөв зохион байгуулалт нь системийг өргөтгөх,
засварлах болон цаашид хөгжүүлэх боломжийг сайжруулсан болно.