# Voltík

Android aplikácia s elektro kalkulačkami, tabuľkami a pomôckami pre študentov stredných odborných elektro škôl (SOŠ).
Inšpirácia: ElectroDoc. Vlastný obsah a dizajn, zameraný na slovenské učivo a normy.

Stav: **predpríprava** — kostra projektu (Kotlin + Jetpack Compose + Material 3), zatiaľ bez nástrojov.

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
gradlew assembleDebug
```

## Dokumentácia

- [docs/ROZSAH-APLIKACIE.md](docs/ROZSAH-APLIKACIE.md) — **čo finálna aplikácia bude a nebude obsahovať**
- [docs/ZADANIE.md](docs/ZADANIE.md) — zadanie, otvorené rozhodnutia, ďalšie kroky
- [docs/FUNKCIE.md](docs/FUNKCIE.md) — zoznam kandidátskych nástrojov (backlog)
- [docs/ANALYZA-ELECTRODOC.md](docs/ANALYZA-ELECTRODOC.md) — rozbor vizuálu a obsahu ElectroDocu zo screenshotov
- [docs/NAVRHY-KALKULACIEK.md](docs/NAVRHY-KALKULACIEK.md) — 114 očíslovaných návrhov (weby, ťaháky, e-booky) na výber
