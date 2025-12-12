# Архитектура проекта Book Catalog Management System

## Соответствие критериям OOP

### 1. Core Program Functionality ✅

- **Задачи программы**: Управление каталогом книг (добавление, удаление, поиск, изменение статуса доступности)
- **Пользовательский интерфейс**: Web UI на Thymeleaf + Bootstrap
- **Обработка данных**: Валидация входных данных, сохранение/загрузка в БД H2
- **Вывод результатов**: Таблица книг с фильтрацией и поиском

#### Новые функции:
- 📸 **Загрузка и отображение обложек книг**
- 🌍 **Переключение языка** (English/Русский)

---

### 2. Application of OOP Principles ✅

#### 2.1 Классы и объекты для моделирования сущностей
```
Entity: Book (наследуется от BaseEntity)
        ├─ id, title, author, genre
        ├─ publicationYear, description
        ├─ availabilityStatus
        └─ coverImageFilename
```

#### 2.2 Инкапсуляция
- **Private fields** + **public getters/setters** в классах сущностей
- **Service layer** скрывает бизнес-логику
- **FileStorageService** скрывает детали работы с файловой системой

#### 2.3 Наследование
```java
// BaseEntity - базовый класс для всех сущностей
@MappedSuperclass
public abstract class BaseEntity {
    protected Long id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
}

// Book наследуется от BaseEntity
@Entity
public class Book extends BaseEntity {
    // дополнительные поля
}
```

#### 2.4 Полиморфизм
```java
// Interface - абстракция
public interface IFileStorageService {
    String store(MultipartFile file) throws IOException;
    Resource loadAsResource(String filename) throws MalformedURLException;
}

// Implementation - конкретная реализация
@Service
public class FileStorageService implements IFileStorageService {
    // реализация методов
}
```

#### 2.5 Интерфейсы и абстрактные классы
- `IFileStorageService` - интерфейс для хранилища файлов
- `BaseEntity` - абстрактный класс для общих полей сущностей

---

### 3. Exception and Error Handling ✅

#### Валидация входных данных
```java
// Контроллер проверяет пути на path traversal
if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
    return ResponseEntity.badRequest().body("Invalid filename");
}

// Сервис проверяет размер файла
if (file.getSize() > MAX_FILE_SIZE) {
    throw new IOException("File size exceeds maximum");
}
```

#### Обработка исключений
```java
try {
    // код обработки
} catch (Exception e) {
    logger.error("Error: {}", e.getMessage(), e);
    return ResponseEntity.internalServerError().body("Error message");
}
```

#### Пользовательские сообщения об ошибках
- Валидация формы: "Title is required"
- Файлы: "File not found"
- Размер файла: "File size exceeds maximum"

---

### 4. Testing and Performance ✅

#### Unit Tests
- **ImageControllerTest** - тестирование endpoint'ов
  - Проверка валидации путей
  - Проверка обработки ошибок
  - Тестирование с различными входными данными

- **FileStorageServiceTest** - тестирование сервиса
  - Сохранение файлов
  - Проверка размера файла
  - Загрузка ресурсов

#### Тестовые данные
- Пустые файлы
- Большие файлы (> 5MB)
- Пути с path traversal (../, \\)
- Несуществующие файлы

#### Логирование
```java
logger.info("Successfully stored file: {} as {}", original, filename);
logger.warn("Attempt to load resource with empty filename");
logger.error("Error serving image {}: {}", filename, e.getMessage(), e);
```

---

## Структура проекта

```
src/main/java/com/example/books/
├── entity/
│   ├── BaseEntity.java          (абстрактный базовый класс)
│   └── Book.java                (наследуется от BaseEntity)
├── controller/
│   ├── BookController.java      (CRUD операции)
│   ├── ImageController.java     (служба изображений)
│   └── LocaleController.java    (переключение языков)
├── service/
│   ├── IFileStorageService.java (интерфейс)
│   ├── FileStorageService.java  (реализация)
│   ├── BookService.java         (бизнес-логика)
│   └── DataInitializer.java     (инициализация данных)
├── repository/
│   └── BookRepository.java      (доступ к БД)
└── config/
    ├── WebConfig.java           (конфиг i18n)
    └── DataInitializer.java
```

---

## i18n (Internationalization)

**Поддерживаемые языки**: English, Русский

**Файлы сообщений**:
- `messages.properties` - английский (по умолчанию)
- `messages_ru.properties` - русский

**Переключение языка**:
```html
<a th:href="@{/change-language(lang='en')}">English</a>
<a th:href="@{/change-language(lang='ru')}">Русский</a>
```

---

## Функции управления файлами

### Загрузка изображений
- Поддержка форматов: JPG, PNG, GIF
- Максимальный размер: 5MB
- Безопасное хранилище UUID имен файлов
- Защита от path traversal атак

### Служба изображений
- REST endpoint: `/images/{filename}`
- Автоматическое определение MIME-типа
- Логирование всех операций
- Обработка ошибок и исключений

---

## Конфигурация

### application.properties
```properties
# Загрузка файлов
app.upload.dir=uploads

# Локализация
spring.messages.basename=messages
spring.messages.encoding=UTF-8

# Логирование
logging.level.com.example.books=DEBUG
```

---

## Демонстрация OOP

| Принцип | Реализация |
|---------|-----------|
| **Инкапсуляция** | Private fields, public getters/setters в сущностях |
| **Наследование** | `Book` → `BaseEntity` |
| **Полиморфизм** | `FileStorageService` implements `IFileStorageService` |
| **Абстракция** | `BaseEntity` (abstract), `IFileStorageService` (interface) |
| **Валидация** | Проверка входных данных в контроллерах и сервисах |
| **Обработка ошибок** | Try-catch, логирование, пользовательские сообщения |
| **Тестирование** | Unit tests для контроллеров и сервисов |

---

## Как запустить

```bash
# Компиляция и запуск
mvn clean package
mvn spring-boot:run

# Приложение доступно по адресу
http://localhost:8080/books/

# H2 Console
http://localhost:8080/h2-console
```

---

## Ограничения и предложения

✅ **Реализовано**:
- Загрузка и отображение обложек
- Многоязычность (i18n)
- Валидация и обработка ошибок
- Unit tests
- OOP принципы

⚠️ **Возможные улучшения**:
- Кэширование изображений
- Компрессия изображений
- Резервное копирование БД
- API для мобильных приложений
