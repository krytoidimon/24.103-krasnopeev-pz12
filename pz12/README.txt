ПЗ-12. Многоэкранное приложение «Каталог фильмов» (Jetpack Compose + Navigation)
Проект: pz12ButakovPR24103

Как открыть
1. Распаковать архив.
2. Android Studio -> File -> Open -> выбрать папку pz12ButakovPR24103.
3. Дождаться Gradle Sync (нужен интернет), выбрать эмулятор/телефон и нажать Run.

Что реализовано
- Тематика: фильмы (12 штук, MovieRepository.kt).
- Каталог: LazyColumn с карточками (HomeScreen.kt, MovieCard.kt), позиция скролла хранится
  через rememberLazyListState().
- Клик по карточке -> экран деталей, id передаётся типобезопасным маршрутом DetailRoute(movieId)
  и читается через backStackEntry.toRoute() (MovieAppNavHost.kt, Routes.kt).
- Иконка «Избранное» в TopAppBar -> экран избранного (с бейджем количества).
- Добавление/удаление из избранного: сердечко на карточке, на экране деталей, кнопка «В избранное».
- Сортировка (название / год / рейтинг) и поиск по названию.
- Системная кнопка «Назад» работает через back stack NavController.
- Логотип приложения: AndroidManifest.xml -> @mipmap/ic_launcher.

Сохранение в git (Задание 1.5)
  git init
  git add .
  git commit -m "ПЗ-12: каталог фильмов"
  git branch -M main
  git remote add origin <ссылка на ваш репозиторий на github.com>
  git push -u origin main
