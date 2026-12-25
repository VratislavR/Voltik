# Voltík

Android aplikácia s elektro kalkulačkami, diagnostikou, tabuľkami, učivom a kvízom pre študentov stredných odborných elektro škôl (SOŠ/SPŠ).
Zadarmo, bez reklám, bez účtu a úplne offline. Aplikácia nezbiera žiadne osobné údaje.

| Kalkulačky | Výpočet s postupom | Diagnostika | Kvíz |
|---|---|---|---|
| ![](docs/screenshots/01-kalkulacky.png) | ![](docs/screenshots/02-ohmov-zakon.png) | ![](docs/screenshots/04-diagnostika.png) | ![](docs/screenshots/07-kviz.png) |

## Funkcie

| Záložka | Obsah |
|---|---|
| **Kalkulačky** | 12 × základy obvodov (Ohmov zákon z ľubovoľných dvoch hodnôt, R/C/L sériovo a paralelne, návrh z radu E, delič napätia a prúdu, pomer rezistorov, skutočný zdroj, Wheatstonov mostík, Y↔Δ, odpor vodiča) a 11 × elektroinštalácie (prúd a istič, prierez podľa STN 33 2000-5-52, úbytok napätia 3 %/5 %, prúd v N, IB ≤ In ≤ Iz, ističe B/C/D, motor, zapojenie Y/Δ, spotreba a cena, vypínací čas, moment a sklz) |
| **Diagnostika** | 5 interaktívnych máp ÁNO/NIE: rezistor, dióda, vypadáva istič, vypadáva chránič, nefunguje zásuvka |
| **Tabuľky** | dekódery: farebný kód rezistora (aj hodnota → farby), SMD kód (aj EIA-96), kódy kondenzátorov, kódy cievok, krytie IP; tabuľky: rady E6–E192, farby vodičov, sústavy TN/TT/IT, triedy ochrany, kúpeľňa, radenie vypínačov, zásuvka |
| **Učivo** | Elektro ťahák (13 kapitol), Bezpečnosť a prvá pomoc |
| **Kvíz** | 3 testy, spolu 44 otázok s vysvetlením (2 × Elektroinštalácia bez tajomstiev, revízie) |

Každá kalkulačka počíta hneď pri písaní, prijíma predpony (`4k7`, `100n`, `2,2M`), ukáže **postup výpočtu krok za krokom** a výsledok vie zdieľať ako text. Všade je vyhľadávanie (bez diakritiky), obľúbené a naposledy použité; svetlá aj tmavá téma.


## Inštalácia
1. Otvor [Releases](../../releases) a stiahni najnovší súbor `Voltik-vX.Y.Z.apk`.
2. V telefóne povoľ inštaláciu z neznámych zdrojov pre prehliadač alebo správcu súborov a APK otvor.
3. Vyžaduje Android 8.0 alebo novší.

> APK je podpísané debug kľúčom z GitHub Actions. Ak inštalácia novšej verzie zlyhá, najprv odinštaluj starú (obľúbené a výsledky kvízu sa stratia).

## Zostavenie
Aplikácia sa zostavuje **iba v GitHub Actions** (`.github/workflows/android.yml`), lokálne netreba JDK ani Android SDK.
- **push na `main` a pull request:** unit testy, lint (zlyhá len na chybách) a debug APK. APK a reporty sú v artefaktoch behu.
- **tag `vX.Y.Z`:** po úspešnom builde vznikne GitHub Release s APK `Voltik-vX.Y.Z.apk`.

Postup vydania: zvýš `versionCode` a `versionName` v `app/build.gradle.kts`, počkaj na zelené CI, potom
`git tag -a vX.Y.Z -m "Voltík X.Y.Z"` a `git push origin vX.Y.Z`.

Ak máš JDK 21 a Android SDK, lokálne to isté spraví `./gradlew testDebugUnitTest lintDebug assembleDebug`.

## Technológie
| Čo | Verzia |
|---|---|
| Kotlin + Jetpack Compose + Material 3 | Kotlin 2.5.0, Compose BOM 2026.12.00 |
| Android Gradle Plugin / Gradle | 9.5.3 / 9.9.3 |
| minSdk / targetSdk / compileSdk | 26 / 37 / 37.2 |
| Testy | JUnit 4, Robolectric 4.18.1 (náhľady obrazoviek) |
| CI | GitHub Actions: checkout v7, setup-java v6 (Temurin 21), setup-gradle v6, upload-artifact v7, download-artifact v8 |

## Architektúra
Jeden modul `app`, balíky podľa funkcie, bez databázy a sieťových volaní:

| Balík | Obsah |
|---|---|
| `core` | čísla po slovensky (desatinná čiarka, predpony 4k7, 100n), rady E |
| `calc` | dátovo riadené kalkulačky: polia, režimy, výpočet → výsledky + postup krok za krokom |
| `content` | tabuľky, diagnostické mapy ÁNO/NIE, kvíz, jednoduchý Markdown (ťahák v `assets/tahak.md`) |
| `Catalog.kt` | zoznam všetkého obsahu pre záložky a vyhľadávanie; obľúbené a história v SharedPreferences |
| `ui` | Compose obrazovky (zoznam, kalkulačka, dokument, mapa, kvíz), téma v `ui/theme` |

Novú kalkulačku pridáš ako `Calculator` v `calc/` a zaradíš ju do zoznamu `all`. Na obrazovku sa dostane automaticky.

## Autor
[VratislavR](https://github.com/VratislavR). Obsah máp, ťaháku a kvízu vychádza z autorových e-bookov (Elektronika v mapách, Elektroinštalácia bez tajomstiev, Revízny technik, Elektro ťahák).

## Licencia
Zdrojový kód je pod licenciou [MIT](LICENSE). Texty z e-bookov (diagnostické mapy, ťahák, otázky kvízu) sú autorským dielom autora a MIT licencia sa na ne nevzťahuje.

Logo a značka doktorelektro patria autorovi a licencia MIT sa na ne nevzťahuje.

Písmo [Space Grotesk](https://github.com/floriankarsten/space-grotesk) je pod licenciou SIL Open Font License 1.1, jej text je v `app/src/main/assets/licenses/OFL-SpaceGrotesk.txt`.

## Dokumentácia

- [docs/VYSKUM-DOPLNKY.md](docs/VYSKUM-DOPLNKY.md): výskum, čo ešte doplniť (30 položiek A/B/C)
- [docs/DESIGN.md](docs/DESIGN.md): dizajnový systém (farby, kontrast, typografia, prístupnosť)
- [docs/ROZSAH-APLIKACIE.md](docs/ROZSAH-APLIKACIE.md) — **čo finálna aplikácia bude a nebude obsahovať**
- [docs/ZADANIE.md](docs/ZADANIE.md) — zadanie, otvorené rozhodnutia, ďalšie kroky
- [docs/FUNKCIE.md](docs/FUNKCIE.md) — zoznam kandidátskych nástrojov (backlog)
- [docs/ANALYZA-ELECTRODOC.md](docs/ANALYZA-ELECTRODOC.md) — rozbor vizuálu a obsahu ElectroDocu zo screenshotov
- [docs/NAVRHY-KALKULACIEK.md](docs/NAVRHY-KALKULACIEK.md) — 114 očíslovaných návrhov (weby, ťaháky, e-booky) na výber
