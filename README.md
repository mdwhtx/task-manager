# Task Manager — практические работы 28–30

Консольное приложение Java 17+, данные в памяти. Команды: `add TITLE`, `list`, `done ID`, `delete ID`, `search QUERY`, `help`, `exit`. Финальная версия выполняет поиск без учета регистра. Интерфейс англоязычный.

## Запуск

- Готовый JAR: `java -jar task-manager-1.0.0.jar` (файл в корне архива проекта).
- В IntelliJ IDEA открыть `pom.xml` как Maven-проект, выбрать JDK 17 или новее, запустить `edu.tasks.Main`.
- Maven (при наличии сети для загрузки плагинов): `mvn clean package`, затем `java -jar target/task-manager-1.0.0.jar`. Фаза test выполняет `TaskServiceTest` через Antrun; тест без сторонних библиотек.
- Linux/macOS/Git Bash с JDK: `bash scripts/build-local.sh` (локальная сборка без Maven). `python scripts/qa.py` — повтор 10 сценариев; для него нужен Python и `pip install pexpect` (Linux/macOS/WSL).

## ПР 28 — SonarLint / Checkstyle

Фактически проведен анализ `javac -Xlint:all`, результат 8 предупреждений → 0. Это не SonarLint. Полные журналы и реальные скриншоты в `evidence`. Для выполнения обязательной проверки в IDEA:

1. Открыть проект по pom.xml. Установить SonarLint (SonarQube for IDE) через Settings → Plugins.
2. Создать две отдельные копии проекта. В первой заменить папку `src/main/java` содержимым `versions/before-lint` (в ней папка `edu`). Во второй — содержимым `versions/after-lint`. Не добавлять версии к общим source roots.
3. Запустить анализ Java-файлов плагином, раскрыть список замечаний, сделать скриншот окна IDEA. Сравнить результаты до и после. Если SonarLint найдет другие замечания, исправить не менее трех из реально найденных, обновить таблицу отчета и сделать повторный скриншот. Не переносить числа javac как результаты SonarLint.
4. Checkstyle: `mvn -Pcheckstyle checkstyle:check` (настройки `checkstyle.xml`). Профиль подготовлен, выполнение не проверено. В версии before/after-lint есть неиспользуемый импорт Locale; его можно удалить, если Checkstyle укажет на него. В финальной версии Locale используется.
5. Воспроизведение локального анализа: `bash scripts/lint-local.sh versions/before-lint`, затем `bash scripts/lint-local.sh versions/after-lint`.

## ПР 29 — GitHub Actions

Workflow `.github/workflows/build.yml` готов, но не публиковался и не запускался в GitHub; Maven также не был доступен в локальной среде. Локально реально проверены успех, ошибка теста, повторный успех. Для облачных запусков нужен GitHub-аккаунт.

В Git Bash (Windows) или терминале Linux/macOS, в корне проекта, создать пустой GitHub-репозиторий без README, затем:

```bash
git init -b main
git add .
git commit -m "Initial Java CI"
git remote add origin https://github.com/ВАШ_ЛОГИН/ВАШ_РЕПОЗИТОРИЙ.git
git push -u origin main
```

При необходимости перед коммитом настроить `git config user.name "Имя"` и `git config user.email "email"`.

Открыть GitHub → Actions → Java CI → первый запуск → build. Дождаться окончания и сделать снимок списка шагов и статуса. Затем внести намеренную ошибку:

```bash
cp versions/TaskServiceTest.failing.java.txt src/test/java/edu/tasks/TaskServiceTest.java
git add src/test/java/edu/tasks/TaskServiceTest.java
git commit -m "Demonstrate failing test"
git push
```

Открыть второй запуск, раскрыть шаг Test, снять ошибку. Восстановить тест:

```bash
cp versions/TaskServiceTest.correct.java.txt src/test/java/edu/tasks/TaskServiceTest.java
git add src/test/java/edu/tasks/TaskServiceTest.java
git commit -m "Fix expected task id"
git push
```

Открыть третий запуск, снять успешный результат. Добавить эти три скриншота в отчет №29. Если сборка Maven завершится ошибкой, проверить журнал соответствующего шага и исправить причину; локальный тест не доказывает облачную сборку.

## ПР 30 — QA

Два цикла сценариев: 9/10 до исправления, 10/10 после. `versions/before-qa-fix` — исходная версия с учебным дефектом поиска. Для повторной проверки использовать отдельную копию проекта и заменить `src/main/java` ее содержимым, пересобрать. В финальной версии исправление в `TaskService.search` уже внесено. `evidence/qa-before.json` и `evidence/qa-after.json` содержат результаты по каждому кейсу. Скриншоты — фактические снимки виртуального терминала xterm. Автотест: `src/test/java/edu/tasks/TaskServiceTest.java`.

## Что находится в архиве

- `src/` — финальный проект, `pom.xml` и `.github/workflows/` — Maven и CI;
- `versions/` — версии для статической проверки, QA и намеренно проваленного теста;
- `scripts/` — локальные сценарии сборки, статического анализа, QA;
- `evidence/` — фактические скриншоты и журналы;
- `task-manager-1.0.0.jar` — реально собранный локально JAR.
