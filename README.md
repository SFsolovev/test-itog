# test-itog — UI-автотесты сайта и Android-приложения

Итоговый проект: автоматизированные UI-тесты для веб-сайта [demoqa.com](https://demoqa.com)
(Selenium WebDriver + TestNG) и Android-приложения Wikipedia (Appium + TestNG).

## Стек

| | |
|---|---|
| Язык | Java 21 (совместимо с Java 11+) |
| Сборка | Maven |
| Web | Selenium WebDriver 4.27, WebDriverManager 5.9 |
| Mobile | Appium Java Client 9.3, Appium Server 4.x, драйвер UiAutomator2 |
| Тесты | TestNG 7.10 |
| Подход | Page Object, только явные ожидания (WebDriverWait), DataProvider |

Все библиотеки подключаются через Maven (`pom.xml`), отдельно ничего скачивать не нужно.

## Тестовые сценарии

### Web — demoqa.com (13 тестов)

| Сценарий | Класс | Что проверяется |
|---|---|---|
| Отображение элементов | `HomePageTest` | Главная открывается, заголовок вкладки, 6 карточек разделов |
| Навигация | `NavigationTest` | Клик по каждой карточке открывает нужный раздел (DataProvider, 6 разделов) |
| Форма | `TextBoxTest` | Заполнение формы Text Box → данные в результате; неверный email подсвечивается |
| Поиск | `WebTablesTest` | Поиск в таблице по имени, фамилии, отделу (DataProvider); пустая выдача |

### Mobile — Wikipedia для Android (3 теста)

| Сценарий | Что проверяется |
|---|---|
| Поиск | Поиск «Appium» — первый результат содержит ключевое слово |
| Статья | Открытие статьи из поиска, проверка заголовка и описания |
| Прокрутка | Прокрутка статьи до раздела «References» и проверка его наличия |

Перед каждым мобильным тестом данные приложения очищаются, экраны приветствия
и всплывающие подсказки закрываются автоматически.

## Структура проекта

```
src/test/java/
├── pages/
│   ├── web/      BasePage, HomePage, TextBoxPage, WebTablesPage
│   └── mobile/   BaseScreen, OnboardingScreen, HomeScreen, SearchScreen, ArticleScreen
├── tests/
│   ├── web/      BaseTest, HomePageTest, NavigationTest, TextBoxTest, WebTablesTest
│   └── mobile/   BaseMobileTest, WikipediaTest
└── utils/        Config (настройки), DriverFactory (создание WebDriver / AndroidDriver)
src/test/resources/
├── config.properties    настройки (URL, браузер, таймауты, Appium)
├── testng-web.xml       набор веб-тестов
└── testng-mobile.xml    набор мобильных тестов
```

- Локаторы и действия с элементами — в классах `pages`, в тестах только сценарий и проверки.
- Неявные ожидания отключены, `Thread.sleep` не используется.
- Каждый тест запускает свой браузер / свою Appium-сессию — тесты независимы.

## Требуемое окружение

**Общее:** JDK 11+ (`java -version`), Maven 3.8+ (`mvn -version`) или IntelliJ IDEA.

**Для веб-тестов:** Google Chrome (или Firefox / Edge). Драйвер браузера скачивается автоматически (WebDriverManager).

**Для мобильных тестов:**
- Android Studio с Android SDK; эмулятор (проверено на Pixel 6, API 34)
- Переменные окружения: `ANDROID_HOME` = путь к SDK, `JAVA_HOME` = путь к JDK;
  в `Path` добавлены `%ANDROID_HOME%\platform-tools` и `%ANDROID_HOME%\emulator`
- Node.js LTS и Appium:
  ```bash
  npm install -g appium
  appium driver install uiautomator2
  appium driver doctor uiautomator2   # проверка окружения
  ```
- Приложение Wikipedia (стабильная версия, пакет `org.wikipedia`) с официального сервера:
  https://releases.wikimedia.org/mobile/android/wikipedia/stable/

## Настройки — `src/test/resources/config.properties`

| Параметр | По умолчанию | Описание |
|---|---|---|
| `baseUrl` | `https://demoqa.com` | Адрес сайта |
| `browser` | `chrome` | `chrome` / `firefox` / `edge` |
| `headless` | `false` | Запуск браузера без окна |
| `timeout` | `10` | Таймаут явных ожиданий (веб), сек |
| `appiumUrl` | `http://127.0.0.1:4723` | Адрес Appium Server |
| `deviceName` | `emulator-5554` | Имя устройства из `adb devices` |
| `appPackage` / `appActivity` | `org.wikipedia` / `org.wikipedia.main.MainActivity` | Приложение |
| `mobileTimeout` | `20` | Таймаут явных ожиданий (mobile), сек |

Любой параметр можно переопределить при запуске: `-Dимя=значение`.

## Запуск веб-тестов

```bash
mvn clean test
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
```
Или в IDEA: правый клик по `src/test/resources/testng-web.xml` → Run.

## Запуск мобильных тестов

1. Запустить эмулятор и проверить подключение:
   ```bash
   adb devices
   # emulator-5554   device
   ```
2. Установить Wikipedia (один раз):
   ```bash
   adb install путь/к/wikipedia.apk
   ```
3. В отдельном терминале запустить Appium Server и не закрывать его:
   ```bash
   appium
   ```
4. Запустить тесты:
   ```bash
   mvn clean test -Dsuite=mobile
   ```
   Или в IDEA: правый клик по `src/test/resources/testng-mobile.xml` → Run.

Перед запуском закройте сессию Appium Inspector, если она открыта.

## Отчёты

- Итог в консоли: `Tests run: N, Failures: 0, Errors: 0, Skipped: 0`
- HTML-отчёт TestNG после `mvn test`: `target/surefire-reports/index.html`

## Проверено на

- Windows 11, Java 21, Chrome 158
- Appium 4.1.0, UiAutomator2 10.8.6
- Эмулятор Pixel 6, Android 14 (API 34)
- Wikipedia для Android, версия: wikipedia-50624-r-2026-12-11.apk