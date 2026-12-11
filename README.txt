ActivityLifecycle - лабораторная работа 6

Открыть папку проекта отдельно в Android Studio через File > Open.
Выбрать Gradle JVM 21 (или 17, не 25) и дождаться синхронизации.
Требуется Android SDK Platform 36. Путь SDK находится в local.properties.
Выбрать app и эмулятор/телефон Android API 24+; нажать Run.

Команды выполняются из папки проекта:
bash gradlew assembleDebug
bash gradlew testDebugUnitTest
bash gradlew connectedDebugAndroidTest
bash gradlew lintDebug

Unit-тесты лежат в app/src/test, UI-тесты - app/src/androidTest.
В Android Studio тесты запускаются треугольником у класса или метода.
Для UI-тестов нужен запущенный эмулятор/телефон.
APK: app/build/outputs/apk/debug/app-debug.apk.
Протоколы проверки сохранены в verification, скриншоты - screenshots.
UI-тесты выполнялись непосредственно на Android через AndroidJUnitRunner.
Альтернативный запуск при ошибке загрузки компонентов UTP в Gradle:
bash gradlew assembleDebug assembleDebugAndroidTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w -r ru.kemsu.mobile.lab6.lifecycle.test/androidx.test.runner.AndroidJUnitRunner

Переопределены onCreate, onStart, onResume, onPause, onStop, onRestart, onDestroy.
В Logcat фильтр: tag:ActivityLifecycle. Перед методом указан ID экземпляра Activity.
При повороте создается новый экземпляр, это видно по изменившемуся ID.
Журнал текущего процесса также отображается на экране. Счетчик использует rememberSaveable.
Свернуть кнопкой Home, вернуться значком приложения, повернуть эмулятор.
Фактические последовательности вызовов: verification/lifecycle-logcat.txt.
Отдельных unit-тестов для этого проекта нет; добавлен один настоящий UI-тест.
