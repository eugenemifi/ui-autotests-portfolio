# UI Autotests Portfolio (Selenium + TestNG + Appium)

Тестовый проект для сдачи задания **“Автотесты сайта + Автотесты Android-приложения Wikipedia”**.

- **Веб**: Selenium WebDriver + TestNG + WebDriverManager  
- **Мобайл**: Appium Java Client + TestNG (эмулятор Android / реальное устройство)  
- **Язык**: Java 11+  
- **Сборка**: Maven

---

## Что покрыто тестами

### Веб (сайт)
В качестве публичного сайта выбран **Wikipedia** (без авторизации, стабильные локаторы).

Сценарии (4+):
1. Открытие главной страницы wikipedia.org и проверка ключевых элементов (поиск).
2. Переход на английскую версию (клик по “English”) и проверка, что открылась правильная страница.
3. Поиск статьи на en.wikipedia.org и проверка заголовка открытой статьи.
4. Навигация по оглавлению статьи (переход к секции) и проверка, что секция присутствует.

### Android (приложение Wikipedia)
Сценарии (3):
1. Пропуск onboarding (если показан) и проверка, что доступен главный экран/поиск.
2. Поиск статьи и проверка заголовка открытой статьи.
3. Поиск по несуществующему запросу и проверка состояния “нет результатов”.

---

## Требования к окружению

### Общее
- JDK **11+**
- Maven **3.6+**

### Для веб-тестов
- Установленный браузер **Chrome** (по умолчанию) или Firefox/Edge
- Драйверы вручную **не нужны** (WebDriverManager скачает сам)

### Для мобильных тестов
- Android Studio + Android SDK
- Запущенный **Android Emulator** (или подключённый девайс)
- Установленный **Appium Server** (рекомендуется Appium 2)
- Установленное приложение **Wikipedia**:
  - через Google Play, или
  - через APK (официальный источник)

---

## Запуск

### 1) Веб-тесты (по умолчанию)
```bash
mvn test
```

Если хотите явно указать suite:
```bash
mvn -DsuiteXmlFile=src/test/resources/testng-web.xml test
```

Полезные параметры:
```bash
mvn -Dweb.headless=false test
mvn -Dweb.browser=firefox test
```

### 2) Мобильные тесты (Wikipedia Android app)
1) Запустите эмулятор (или подключите устройство)
```bash
adb devices
```

2) Запустите Appium Server  
Обычно:
```bash
appium
```

3) Запустите тесты:
```bash
mvn -DsuiteXmlFile=src/test/resources/testng-mobile.xml test
```

Частые параметры (если отличается окружение):
```bash
mvn -DsuiteXmlFile=src/test/resources/testng-mobile.xml test   -Dappium.serverUrl=http://127.0.0.1:4723/   -Dappium.deviceName=emulator-5554   -Dappium.platformVersion=11.0
```

Если хотите устанавливать APK на каждый запуск (опционально), задайте абсолютный путь:
```bash
mvn -DsuiteXmlFile=src/test/resources/testng-mobile.xml test   -Dappium.app=/absolute/path/to/wikipedia.apk
```

> Если ваш Appium сервер использует basePath `/wd/hub`, просто поменяйте URL:
> `-Dappium.serverUrl=http://127.0.0.1:4723/wd/hub`

---

## Конфигурация

Основной конфиг: `src/test/resources/config.properties`

Любое значение можно переопределить через JVM system properties:
- `-Dweb.baseUrl=...`
- `-Dweb.browser=...`
- `-Dweb.headless=...`
- `-Dappium.serverUrl=...`
- `-Dappium.deviceName=...`
- `-Dappium.app=...`

---

## Отчёты и артефакты
- Отчёты TestNG/Surefire: `target/surefire-reports/`
- Скриншоты при падениях: `target/screenshots/`

---

## Структура проекта (Page Object Model)
- `...web.pages` — Page Object для сайта
- `...mobile.screens` — Page Object (Screen Objects) для приложения
- `...web.tests` и `...mobile.tests` — тесты
- `...config` — конфиги
- `...driver` — фабрики драйверов
