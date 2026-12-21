# Zayit · ספרייה למחשב

<!-- code-atlas-live-sync-20261221 -->
## קטלוג חי לענף הנוכחי (`upstream-sync/Zayit-20261222`)

- **מאגר:** `davidpovarsky/Zayit` · **ענף:** `upstream-sync/Zayit-20261222` · **בסיס מסונכרן:** `fc40c1177d54` · **תאריך סנכרון:** `2026-12-21`
- **סה״כ נתיבים במעקב (אחרי ניקיון):** `1,227` · **תיקיות קוד:** `200`
- **קבצי הקטלוג החי:** [תיקיות מימוש](.github/code-atlas/current/MODULES.md) · [עץ מלא](.github/code-atlas/current/TREE.txt) · [מפתח נתיבים](.github/code-atlas/current/paths.tsv) · [הצהרות קוד](.github/code-atlas/current/symbols.tsv)
- **כללי נקיות וראיות:** [`EVIDENCE_ARCHIVE.md`](EVIDENCE_ARCHIVE.md) · [`.github/workflows/evidence-hygiene-guard.yml`](.github/workflows/evidence-hygiene-guard.yml)

### עץ ברמה העליונה (upstream-sync/Zayit-20261222)

```text
  .editorconfig
  .github/  (8)
  .gitignore
  .gitmodules
  .run/  (1)
  AGENTS.md
  CLAUDE.md
  CODE_ATLAS.md
  CONTRIBUTING.md
  EVIDENCE_ARCHIVE.md
  LICENSE
  LINE_SELECTION_README.md
  PROJECT_BOARD.md
  README.MD
  README_HE.md
  SeforimApp/  (869)
  TAB_SYSTEM_README.md
  UPSTREAM_FORK.md
  art/  (46)
  backup/  (7)
  backup-drive/  (13)
  build.gradle.kts
  buildSrc/  (6)
  cataloggen/  (3)
  detekt.yml
  earthwidget/  (41)
  gradle/  (3)
  gradle.properties
  gradlew
  gradlew.bat
  htmlparser/  (6)
  icons/  (68)
  installer/  (9)
  jewel/  (1)
  logger/  (2)
  luach/  (5)
  navigation/  (8)
  network/  (4)
  pagination/  (8)
  releasefetcher/  (6)
  scripts/  (5)
  settings.gradle.kts
  texteffects/  (4)
  website/  (80)
  widgetprocessor/  (3)
```

### התפלגות נתיבים (upstream-sync/Zayit-20261222)

| סוג משוער | כמות | דוגמאות |
|---|---:|---|
| מימוש | 502 | `SeforimApp/addons/quotelinks/disabled/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/quotelinks/InstalledQuoteLinks.kt` · `SeforimApp/addons/quotelinks/enabled/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/quotelinks/InstalledQuoteLinks.kt` |
| משאבים ונכסים | 474 | `.editorconfig` · `.gitignore` |
| מסכים וממשק | 150 | `SeforimApp/addons/siddur/enabled/kotlin/io/github/kdroidfilter/seforimapp/features/siddur/SiddurScreen.kt` · `SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsViewModel.kt` |
| שירותים וליבה | 55 | `SeforimApp/addons/semantic/enabled/kotlin/io/github/kdroidfilter/seforimapp/features/search/semantic/HybridSearchEngine.kt` · `SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/annotations/HighlightStore.kt` |
| תיעוד | 23 | `AGENTS.md` · `CLAUDE.md` |
| בנייה וכלים | 12 | `.github/FUNDING.yml` · `.github/dependabot.yml` |
| מודלים וחוזים | 9 | `SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search/domain/SearchEntityFinder.kt` · `SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/framework/session/SessionModels.kt` |
| בדיקות | 2 | `SeforimApp/addons/quotelinks/test/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/quotelinks/QuoteLinksAddonTest.kt` · `SeforimApp/addons/siddur/test/kotlin/io/github/kdroidfilter/seforimapp/features/siddur/SiddurScreenTest.kt` |
<!-- /code-atlas-live-sync-20261221 -->

[תיקיות מימוש](.github/code-atlas/MODULES.md) · [עץ מלא](.github/code-atlas/TREE.txt) · [מפתח נתיבים](.github/code-atlas/paths.tsv) · [הצהרות נבחרות](.github/code-atlas/symbols.tsv)

**בחירת גרסה** · המדריך להלן מתייחס לענף ברירת המחדל `master`. לפני עריכה השוו את ענף העבודה ואת מזהה הגרסה. המפה מתעדת את מבנה הפרויקט ואינה מעניקה הרשאות כתיבה.

**davidpovarsky/Zayit** · [עץ הגרסה](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/) · 743 נתיבים

`master` · `90f68149478cf4174e260b6cf7ac75c63f3fed1d`

מקור ההשוואה — [kdroidFilter/Zayit](https://github.com/kdroidFilter/Zayit/tree/3f1901c274500d51de1ba65f08f2778d9f477ac6) · 3f1901c274500d51de1ba65f08f2778d9f477ac6

## משימה לדוגמה · הצגת תוצאת חיפוש בתוך ספר

| תפקיד | מקום בעץ | דוגמה או הצהרה | השוואת הדוגמה |
|---|---|---|---|
| תוצאות חיפוש | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search) | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search/SearchFilter.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search/SearchFilter.kt)  | ללא התאמה במקור |
| מעבר בין יעדים | [`navigation`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/navigation) | [`navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsState.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsState.kt) [TabsState](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsState.kt#L8) | נתיב משותף שהשתנה |
| תוכן ספר | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent) | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/BookContentEvent.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/BookContentEvent.kt) [BookContentEvent](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/BookContentEvent.kt#L11) | נתיב משותף שהשתנה |
| עימוד | [`pagination`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/pagination) | [`pagination/src/commonMain/kotlin/io/github/kdroidfilter/seforimapp/pagination/PagingDefaults.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/pagination/src/commonMain/kotlin/io/github/kdroidfilter/seforimapp/pagination/PagingDefaults.kt) [PagingDefaults](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/pagination/src/commonMain/kotlin/io/github/kdroidfilter/seforimapp/pagination/PagingDefaults.kt#L11) | נתיב משותף שהשתנה |
| בדיקות JVM | [`SeforimApp/src/jvmTest`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest) | [`SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt) [CopyWithSourceTest](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt#L13) | זהה למקור |

בדקו מעבר לעמוד הנכון אחרי שינוי גודל גופן. שמרו את קוד המפתח המקורי גם אם הוא שונה מהענף הציבורי האחרון.

## איפה משלבים שינוי

| תפקיד | מקום בעץ | דוגמה או הצהרה | השוואת הדוגמה |
|---|---|---|---|
| אתחול | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/main.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/main.kt) | ↩ [StartupState](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/main.kt#L81) | נתיב משותף שהשתנה |
| תשתית | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core) | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/MainAppState.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/MainAppState.kt) [MainAppState](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/MainAppState.kt#L17) | נתיב משותף שהשתנה |
| בסיס נתונים | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database) | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseUpdateWindow.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseUpdateWindow.kt) [NucleusApplicationScope](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseUpdateWindow.kt#L14) | נתיב משותף שהשתנה |
| זמנים | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/zmanim`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/zmanim) | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/zmanim/data/Cities.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/zmanim/data/Cities.kt) [Place](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/zmanim/data/Cities.kt#L4) | נתיב משותף שהשתנה |
| לוח עברי | [`hebrewcalendar`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/hebrewcalendar) | [`hebrewcalendar/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/hebrewcalendar/HebrewCalendarTypes.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/hebrewcalendar/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/hebrewcalendar/HebrewCalendarTypes.kt) [HebrewYearMonth](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/hebrewcalendar/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/hebrewcalendar/HebrewCalendarTypes.kt#L19) | ללא התאמה במקור |

הטבלה מתארת סדר בדיקה מומלץ. הדוגמאות בתיקיות הן נקודות עיון. התאימו את השינוי למחלקה או לממשק הקיימים לאחר בדיקת הקריאות והבעלות.

## לפני כתיבה ובדיקות

1. בדקו את הענף ואת השינויים המקומיים. קראו את הוראות המאגר והוראות התיקיות החלות על הקובץ. [`AGENTS.md`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/AGENTS.md)
2. השוו את שורות היעד למקור ולהיסטוריה. שמרו את קוד המקור ואת החוזים הקיימים. הרחבה מקומית שייכת לשכבת הפורק. נתיב חדש או שונה אינו הוכחת בעלות.
3. ודאו שהקובץ נכלל ביעד, בחבילה או ברישום הנכון. [`installer/Cargo.toml`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/installer/Cargo.toml) · [`website/package.json`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/website/package.json)
4. התחילו בבדיקה הקרובה לפעולה, שחזרו את המקרה המקורי והוסיפו מקרה גבול. [`SeforimApp/src/jvmTest`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest) · [`SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt) · [`htmlparser/src/commonTest/kotlin/io/github/kdroidfilter/seforim/htmlparser/HtmlParserTest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/htmlparser/src/commonTest/kotlin/io/github/kdroidfilter/seforim/htmlparser/HtmlParserTest.kt) · [`SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/catalog/CatalogPresetsTest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/catalog/CatalogPresetsTest.kt) · [`SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceE2ETest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceE2ETest.kt)
5. ודאו שההפרש כולל רק את השינוי שלכם. תעדו גרסה, קבצים ובדיקות בפועל.

```sh
git status --short --branch
git rev-parse HEAD
git log -5 --oneline -- "SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search"
git diff --check
```

## עץ ברמה העליונה

```text
  .github/  (8)
  .run/  (1)
  AGENTS.md
  SeforimApp/  (469)
  art/  (26)
  buildSrc/  (2)
  cataloggen/  (3)
  docs/  (1)
  earthwidget/  (29)
  gradle/  (3)
  hebrewcalendar/  (5)
  htmlparser/  (5)
  icons/  (66)
  installer/  (9)
  jewel/  (1)
  logger/  (2)
  navigation/  (8)
  network/  (4)
  pagination/  (8)
  releasefetcher/  (6)
  scripts/  (3)
  texteffects/  (3)
  website/  (61)
```

## אינדקס לפי שמות ונתיבים

| סוג משוער | כמות | דוגמאות |
|---|---:|---|
| בנייה וכלים | 16 | [`detekt.yml`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/detekt.yml) · [`.github/FUNDING.yml`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/.github/FUNDING.yml) |
| תת־מאגר | 2 | [`SeforimLibrary`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimLibrary) · [`SeforimAcronymizer`](https://github.com/davidpovarsky/Zayit/tree/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimAcronymizer) |
| מימוש נוסף | 115 | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/main.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/main.kt) · [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSource.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSource.kt) |
| רכיבי ממשק | 40 | [`website/src/hooks/useTheme.ts`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/website/src/hooks/useTheme.ts) · [`website/src/components/ImageComparison.tsx`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/website/src/components/ImageComparison.tsx) |
| מצב ובקרים | 44 | [`navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsState.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsState.kt) · [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/MainAppState.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/core/MainAppState.kt) |
| שירותים וגישור | 11 | [`network/build.gradle.kts`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/network/build.gradle.kts) · [`network/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/network/KtorConfig.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/network/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/network/KtorConfig.kt) |
| ניווט ופעולות | 11 | [`navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsEvents.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabsEvents.kt) · [`navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabTitleUpdateManager.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/navigation/src/commonMain/kotlin/io/github/kdroidfilter/seforim/tabs/TabTitleUpdateManager.kt) |
| מסכים ותצוגה | 71 | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search/SearchResultScreen.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/search/SearchResultScreen.kt) · [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/BookContentScreen.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/bookcontent/BookContentScreen.kt) |
| אחסון ונתונים | 13 | [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseUpdateWindow.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseUpdateWindow.kt) · [`SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseCleanupUseCase.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/features/database/update/DatabaseCleanupUseCase.kt) |
| מודלים וחוזים | 14 | [`hebrewcalendar/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/hebrewcalendar/HebrewCalendarTypes.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/hebrewcalendar/src/jvmMain/kotlin/io/github/kdroidfilter/seforimapp/hebrewcalendar/HebrewCalendarTypes.kt) · [`earthwidget/src/commonMain/kotlin/io/github/kdroidfilter/seforimapp/earthwidget/EarthRenderingTypes.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/earthwidget/src/commonMain/kotlin/io/github/kdroidfilter/seforimapp/earthwidget/EarthRenderingTypes.kt) |
| בדיקות | 100 | [`SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/core/CopyWithSourceTest.kt) · [`SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/catalog/CatalogPresetsTest.kt`](https://github.com/davidpovarsky/Zayit/blob/90f68149478cf4174e260b6cf7ac75c63f3fed1d/SeforimApp/src/jvmTest/kotlin/io/github/kdroidfilter/seforimapp/catalog/CatalogPresetsTest.kt) |

העץ משקף את גרסת המקור שלפני הוספת המדריך. הסיווג האוטומטי הוא כלי איתור. סימוני ההצהרות נלקחו מסריקה טקסטואלית של קובצי מפתח לפי מזהה Git. היקף הבדיקות במדריך הוא המלצה בלבד.
