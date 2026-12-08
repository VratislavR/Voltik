# Voltík

Android aplikácia s elektro kalkulačkami, tabuľkami a pomôckami pre študentov stredných odborných elektro škôl (SOŠ).
Inšpirácia: ElectroDoc. Vlastný obsah a dizajn, zameraný na slovenské učivo a normy.

Stav: **verzia 0.1.0 (prvá funkčná)**. Bez reklám, bez účtu, úplne offline.

| Kalkulačky | Výpočet s postupom | Diagnostika | Kvíz |
|---|---|---|---|
| ![](docs/screenshots/01-kalkulacky.png) | ![](docs/screenshots/02-ohmov-zakon.png) | ![](docs/screenshots/04-diagnostika.png) | ![](docs/screenshots/07-kviz.png) |

## Čo už aplikácia obsahuje (0.1.0)

| Záložka | Obsah |
|---|---|
| **Kalkulačky** | 12 × základy obvodov (Ohmov zákon z ľubovoľných dvoch hodnôt, R/C/L sériovo a paralelne, návrh z radu E, delič napätia a prúdu, pomer rezistorov, skutočný zdroj, Wheatstonov mostík, Y↔Δ, odpor vodiča) a 11 × elektroinštalácie (prúd a istič, prierez podľa STN 33 2000-5-52, úbytok napätia 3 %/5 %, prúd v N, IB ≤ In ≤ Iz, ističe B/C/D, motor, zapojenie Y/Δ, spotreba a cena, vypínací čas, moment a sklz) |
| **Diagnostika** | 5 interaktívnych máp ÁNO/NIE: rezistor, dióda, vypadáva istič, vypadáva chránič, nefunguje zásuvka |
| **Tabuľky** | dekódery: farebný kód rezistora (aj hodnota → farby), SMD kód (aj EIA-96), kódy kondenzátorov, kódy cievok, krytie IP; tabuľky: rady E6–E192, farby vodičov, sústavy TN/TT/IT, triedy ochrany, kúpeľňa, radenie vypínačov, zásuvka |
| **Učivo** | Elektro ťahák (13 kapitol), Bezpečnosť a prvá pomoc |
| **Kvíz** | 3 testy, spolu 44 otázok s vysvetlením (2 × Elektroinštalácia bez tajomstiev, revízie) |

Každá kalkulačka počíta hneď pri písaní, prijíma predpony (`4k7`, `100n`, `2,2M`), ukáže **postup výpočtu krok za krokom** a výsledok vie zdieľať ako text. Všade je vyhľadávanie (bez diakritiky), obľúbené a naposledy použité; svetlá aj tmavá téma.

## Návrhy názvu

| Názov | Prečo | Riziko |
|---|---|---|
| **Voltík** (pracovný) | krátky, slovenský, priateľský pre študentov, ľahko sa pamätá | over voľnosť na Google Play a doménu |
| ElektroŠprt | vtipný, študentský | „šprt“ môže pôsobiť negatívne |
| Ohmík | jasná elektro asociácia (Ohmov zákon) | podobné názvy existujú |
| ElektroTahák | presne vystihuje použitie | „tahák“ = podvádzanie, škola nemusí odporúčať |
| SOŠ Elektro Kit | popisný, dobre sa vyhľadáva | generický, ťažko sa odlíši |

Premenovanie je teraz lacné (`app_name`, `namespace`, `applicationId`, balík `sk.voltik`), po prvom vydaní na Play sa `applicationId` už meniť nedá.

## Technológie

| Čo | Verzia (overené 2026-12-06) |
|---|---|
| Android Gradle Plugin | 9.5.3 |
| Gradle (wrapper) | 9.9.3 |
| Kotlin (vstavaný v AGP 9) | 2.5.0 |
| Compose BOM | 2026.12.00 |
| minSdk / targetSdk / compileSdk | 26 / 37 / 37 |

## Spustenie

1. Otvor priečinok v Android Studio (aktuálna stabilná verzia).
2. Nechaj Gradle synchronizovať (stiahne Gradle 9.9.3 a SDK API 37).
3. Spusti konfiguráciu `app` na emulátore alebo telefóne.

```
gradlew assembleDebug            # APK na skúšku
gradlew testDebugUnitTest        # unit testy + náhľady obrazoviek do docs/screenshots
gradlew lintDebug
```

## GitHub Actions a vydanie

Workflow `.github/workflows/android.yml` pri každom pushi na `main` spustí testy, lint a zostaví podpísané release APK (artefakt `Voltik-<verzia>`).
Vydanie: tag `v0.2.0` alebo ručné spustenie s vyplnenou verziou → GitHub Release s APK a poznámkami z `CHANGELOG.md`. Základná verzia je v súbore `VERSION`.

### Podpisovanie
Kľúč nikdy nepatrí do repozitára. V GitHube nastav *Settings → Secrets and variables → Actions*:
`KEYSTORE_BASE64` (výstup `base64 -w0 voltik.jks`), `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.
Bez nich sa APK podpíše dočasným debug kľúčom, ktorý je pri každom behu iný. Takú verziu treba pred inštaláciou novšej odinštalovať.

## Dokumentácia

- [docs/VYSKUM-DOPLNKY.md](docs/VYSKUM-DOPLNKY.md): výskum, čo ešte doplniť (30 položiek A/B/C)
- [docs/DESIGN.md](docs/DESIGN.md): dizajnový systém (farby, kontrast, typografia, prístupnosť)
- [docs/ROZSAH-APLIKACIE.md](docs/ROZSAH-APLIKACIE.md) — **čo finálna aplikácia bude a nebude obsahovať**
- [docs/ZADANIE.md](docs/ZADANIE.md) — zadanie, otvorené rozhodnutia, ďalšie kroky
- [docs/FUNKCIE.md](docs/FUNKCIE.md) — zoznam kandidátskych nástrojov (backlog)
- [docs/ANALYZA-ELECTRODOC.md](docs/ANALYZA-ELECTRODOC.md) — rozbor vizuálu a obsahu ElectroDocu zo screenshotov
- [docs/NAVRHY-KALKULACIEK.md](docs/NAVRHY-KALKULACIEK.md) — 114 očíslovaných návrhov (weby, ťaháky, e-booky) na výber
