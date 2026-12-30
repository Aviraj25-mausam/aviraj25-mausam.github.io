# Mausam Android home-screen widget

A real widget (city, temperature, icon, high/low, rain chance). Auto-updates about every 30 min
(Android's minimum). Tap it to open the app. Long-press the home screen -> Widgets -> Mausam.

## Steps (needs a computer with Android Studio, free)
1. Make your APK project with PWABuilder -> Android -> download the **source code** (not just the .aab).
   Unzip and open the folder in Android Studio.
2. Find your package name (e.g. `app.github.io.mausam`): it is in `app/build.gradle` as `applicationId`.
3. Copy `kotlin/MausamWidget.kt` and `kotlin/WidgetConfigActivity.kt` into
   `app/src/main/java/<your/package/folders>/`.
   In both, replace `PACKAGE_NAME` on the first line with your package name.
   In `MausamWidget.kt` set `APP_URL` to your GitHub Pages address.
4. In `res/xml/weather_widget_info.xml` replace `PACKAGE_NAME` too.
5. Copy `res/layout/widget_weather.xml` -> `app/src/main/res/layout/`,
   `res/drawable/widget_bg.xml` -> `.../res/drawable/`,
   `res/xml/weather_widget_info.xml` -> `.../res/xml/` (create the folder if missing),
   `res/values/widget_strings.xml` -> `.../res/values/`.
6. Paste `manifest-snippet.xml` into `AndroidManifest.xml` as the comments say.
7. Run on your phone (or Build -> Generate Signed Bundle for the Play Store).

If the build says `R` is not found, add `import PACKAGE_NAME.R` (your package) at the top of MausamWidget.kt.
