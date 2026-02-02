# 📱 Wikipedia Hybrid Automation Framework

Фреймворк для автоматизированного тестирования Wikipedia. Реализован полный цикл проверок как для **веб-версии** (Selenium), так и для **мобильного приложения** (Appium).

## 🛠 Технологический стек
* **Java 17** (Amazon Corretto / OpenJDK)
* **Maven** — управление зависимостями и запуск тестов
* **Selenium 4.10.0** — автоматизация Web (Chrome)
* **Appium 2.x** — автоматизация Android (UiAutomator2)
* **TestNG** — фреймворк для написания тестов
* **Page Object Model (POM)** — архитектурный паттерн

## 📋 Требования для запуска
1. **Android SDK**: установлены `Platform Tools` и настроена переменная `ANDROID_HOME`.
2. **Appium Server**: установлен глобально через npm (`npm install -g appium`).
3. **Драйвер**: установлен UiAutomator2 (`appium driver install uiautomator2`).
4. **Chrome**: актуальная версия браузера на ПК.

## 🚀 Инструкция по запуску

### 1. Подготовка окружения
* Запустите Android-эмулятор (рекомендуется Pixel 5, API 33).
* В отдельном терминале запустите Appium сервер:
  ```bash
  appium -p 4723
  ```

### 2. Запуск тестов
Выполните команды в корне проекта:
* **Запустить все тесты (Web + Mobile):**
  ```bash
  mvn clean test
  ```
* **Запустить только мобильные тесты:**
  ```bash
  mvn test -Dtest=WikiMobileTests
  ```
* **Запустить только веб-тесты:**
  ```bash
  mvn test -Dtest=WikiWebTests
  ```

## 📂 Отчетность и скриншоты
Результаты успешных прогонов зафиксированы в папке `img/`:
* `All_Success.png` — Подтверждение прохождения всех 5 тестов (BUILD SUCCESS).
* `WikiMobileTests.png` — Скриншот работы мобильного поиска.
* `WikiWebTests.png` — Скриншот работы веб-версии.

## 🏗 Структура проекта
* `src/main/java/.../pages` — Объекты страниц (локаторы и бизнес-логика).
* `src/main/java/.../utils` — Конфигурация драйверов (DriverFactory).
* `app-alpha-universal-release.apk` — Тестовый дистрибутив приложения.

---
**Автор:** Евгений Полухин
