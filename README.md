# Language Learning Application

Додаток для вивчення іноземних мов з JavaFX та інтеграцією Firebase (Автентифікація + База даних).

## Крок 1. Запуск проєкту

1. Завантажте всі файли проєкту у папку на вашому комп'ютері.
2. Відкрийте цю папку у **IntelliJ IDEA**.
3. Дочекайтеся, поки Maven завантажить всі залежності (JavaFX, Firebase, JUnit).
4. Щоб запустити застосунок, виконайте Maven команду:
   ```bash
   mvn clean javafx:run
   ```

## Крок 2. Налаштування Firebase та імпорт даних

Ваш проєкт використовує Firebase для авторизації через Google та збереження бази даних курсів та результатів користувачів. Щоб він працював:

1. **Створіть проєкт Firebase:**
   - Перейдіть на [Firebase Console](https://console.firebase.google.com/).
   - Додайте новий проєкт.

2. **Отримайте ключ доступу (Service Account JSON):**
   - У налаштуваннях (Project settings) перейдіть на вкладку "Service accounts".
   - Натисніть "Generate new private key".
   - Перейменуйте завантажений файл на `firebase-service-account.json`.
   - Покладіть цей файл у папку `src/main/resources/` вашого проєкту.

3. **Імпорт даних бази (Курсів та тестів):**
   - У лівому меню Firebase виберіть `Realtime Database` та натисніть "Create Database".
   - Виберіть регіон та почніть у **Test mode** (щоб дозволити читання і запис).
   - У вікні бази даних натисніть на три крапки (`⋮`) справа вгорі над даними і виберіть **"Import JSON"**.
   - Виберіть файл `database-seed.json`, який лежить у корені вашого проєкту.
   - *Важливо:* Перейдіть у клас `src/main/java/com/languageapp/service/FirebaseService.java` та замініть `https://your-project-id.firebaseio.com` на реальний URL вашої бази даних Firebase.

4. **Увімкніть Google Auth:**
   - У лівому меню виберіть `Authentication` -> `Sign-in method`.
   - Додайте і увімкніть провайдер **Google**.

## Крок 3. Завантаження на ваш GitHub

1. Створіть новий порожній репозиторій на GitHub.
2. Ініціалізуйте git, закомітьте зміни та відправте їх у ваш репозиторій.
