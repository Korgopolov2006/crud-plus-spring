# Журнал студентов

Система управления студентами, группами и курсами с расширенным функционалом.

## 🚀 Возможности

### Основной функционал
- **Управление студентами**: добавление, редактирование, удаление
- **Управление группами**: создание и управление учебными группами
- **Управление курсами**: создание и управление учебными курсами
- **Связи между сущностями**: студенты могут быть привязаны к группам и курсам

### Расширенные возможности
- **🔍 Поиск**: поиск по различным параметрам (имя, фамилия, email, телефон)
- **📊 Фильтрация**: фильтрация по 3 критериям:
  - По группе
  - По курсу  
  - По статусу (активные/удаленные)
- **📄 Пагинация**: разбиение на страницы с минимальным размером 10 элементов
- **🗑️ Удаление**:
  - Логическое удаление (записи помечаются как удаленные)
  - Физическое удаление (полное удаление из базы данных)
  - Множественное удаление (выбор нескольких записей)
- **🔄 Восстановление**: восстановление логически удаленных записей

## 🛠️ Технологии

- **Java 17**
- **Spring Boot 3.3.3**
- **Spring Data JPA**
- **H2 Database** (в памяти)
- **Thymeleaf** (шаблонизатор)
- **Maven** (система сборки)

## 📋 Требования

- Java 17 или выше
- Maven 3.6 или выше

## 🚀 Запуск приложения

1. **Клонирование репозитория**:
   ```bash
   git clone <repository-url>
   cd journal
   ```

2. **Сборка проекта**:
   ```bash
   mvn clean install
   ```

3. **Запуск приложения**:
   ```bash
   mvn spring-boot:run
   ```

4. **Открытие в браузере**:
   - Главная страница: http://localhost:8080
   - Студенты: http://localhost:8080/students
   - Группы: http://localhost:8080/groups
   - Курсы: http://localhost:8080/courses
   - H2 Console: http://localhost:8080/h2-console

## 🗄️ База данных

Приложение использует H2 базу данных в памяти. При каждом перезапуске данные сбрасываются.

### Подключение к H2 Console:
- URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## 📁 Структура проекта

```
src/main/java/com/mpt/journal/
├── controller/          # Контроллеры (REST API)
│   ├── StudentController.java
│   ├── GroupController.java
│   ├── CourseController.java
│   └── HomeController.java
├── entity/              # JPA сущности
│   ├── StudentEntity.java
│   ├── GroupEntity.java
│   └── CourseEntity.java
├── repository/          # Репозитории (доступ к данным)
│   ├── StudentRepository.java
│   ├── GroupRepository.java
│   └── CourseRepository.java
├── service/             # Бизнес-логика
│   ├── StudentService.java
│   ├── StudentServiceImpl.java
│   ├── GroupService.java
│   ├── GroupServiceImpl.java
│   ├── CourseService.java
│   └── CourseServiceImpl.java
└── JournalApplication.java

src/main/resources/
├── templates/           # HTML шаблоны
│   ├── index.html
│   ├── studentList.html
│   ├── groupList.html
│   └── courseList.html
└── application.properties
```

## 🎯 Основные функции

### Студенты
- Просмотр списка с пагинацией
- Поиск по имени, фамилии, email, телефону
- Фильтрация по группе и курсу
- Добавление нового студента
- Редактирование существующего студента
- Логическое/физическое удаление
- Множественное удаление
- Восстановление удаленных записей

### Группы
- Просмотр списка групп
- Поиск по названию группы
- Добавление новой группы
- Редактирование группы
- Удаление групп
- Множественное удаление

### Курсы
- Просмотр списка курсов
- Поиск по названию курса
- Фильтрация по количеству кредитов
- Добавление нового курса
- Редактирование курса
- Удаление курсов
- Множественное удаление

## 🔧 Настройка

Основные настройки находятся в `application.properties`:

```properties
# База данных H2
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=password

# JPA настройки
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Сервер
server.port=8080
```

## 📝 API Endpoints

### Студенты
- `GET /students` - список студентов с пагинацией и фильтрацией
- `POST /students/add` - добавление студента
- `POST /students/update` - обновление студента
- `POST /students/delete` - удаление студента
- `POST /students/bulk-delete` - множественное удаление
- `POST /students/restore` - восстановление студента

### Группы
- `GET /groups` - список групп
- `POST /groups/add` - добавление группы
- `POST /groups/update` - обновление группы
- `POST /groups/delete` - удаление группы
- `POST /groups/bulk-delete` - множественное удаление
- `POST /groups/restore` - восстановление группы

### Курсы
- `GET /courses` - список курсов
- `POST /courses/add` - добавление курса
- `POST /courses/update` - обновление курса
- `POST /courses/delete` - удаление курса
- `POST /courses/bulk-delete` - множественное удаление
- `POST /courses/restore` - восстановление курса

## 🐛 Устранение неполадок

1. **Ошибка порта**: Если порт 8080 занят, измените `server.port` в `application.properties`
2. **Ошибки компиляции**: Убедитесь, что используется Java 17
3. **Проблемы с базой данных**: Проверьте настройки H2 в `application.properties`

## 📄 Лицензия

Этот проект создан в учебных целях.
