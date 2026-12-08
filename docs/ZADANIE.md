# Zadanie aplikácie: Voltík

## Problém a cieľ
- Študenti SOŠ elektro potrebujú rýchlo vypočítať typické úlohy (Ohmov zákon, deliče, farebné kódy, prierezy vodičov…) a nájsť tabuľky a značky bez hľadania po internete.
- Úspech = študent nájde a použije nástroj do 10 sekúnd; aplikácia funguje bez internetu.

## Používatelia a prostredie
- Študenti 1.–4. ročníka SOŠ elektro (15–19 rokov), sekundárne učitelia odborných predmetov a majstri odbornej výchovy.
- Použitie: trieda, dielňa, laboratórium, domáce úlohy; jedna ruka, niekedy špinavé ruky v dielni.
- Skúsenosť s technológiami: vysoká, ale málo trpezlivosti — žiadne zbytočné kroky.

## Hlavné úlohy (top 3–5)
1. Vypočítať veličinu z ostatných (Ohmov zákon, výkon, delič, sériové/paralelné zapojenie).
2. Prečítať/zakódovať súčiastku (farebný kód rezistora, SMD kód, kód kondenzátora).
3. Vyhľadať tabuľku/značku (rady E, schematické značky, IP kódy, prierezy vodičov).
4. *(doplní zadávateľ)*

## Technické požiadavky
- Zariadenia: telefón (primárne), tablet (list-detail rozloženie).
- Minimálny Android: 8.0 (minSdk 26) — pokrýva staršie telefóny študentov. **[POTVRDIŤ]**
- Offline: áno, všetky výpočty a tabuľky bez internetu.
- Integrácie: žiadne (bez kamery, GPS, prihlásenia). Prípadne neskôr export/zdieľanie výsledku.
- Dáta: len lokálne (obľúbené nástroje, posledné vstupy). Žiadne osobné údaje → jednoduchý Data safety formulár.

## Obchod
- Distribúcia: Google Play. **[POTVRDIŤ: zadarmo / reklamy / pro verzia / pre školu]**
- Termín a MVP: **[DOPLNÍ ZADÁVATEĽ — zoznam nástrojov pre prvú verziu]**

## Otvorené rozhodnutia
- [ ] Konečný názov aplikácie (README.md) a ID balíka.
- [x] Rozsah aplikácie: návrh v docs/ROZSAH-APLIKACIE.md (čaká na schválenie).
- [ ] minSdk 26 — OK?
- [x] Jazyky: len slovenčina (návrh).
- [x] Monetizácia: zadarmo, bez reklám (návrh).

## Ďalšie kroky (podľa postupu android-app-studio)
1. Doplniť zadanie a MVP zoznam nástrojov.
2. UX: informačná architektúra (kategórie → nástroj, vyhľadávanie, obľúbené), toky, špecifikácia obrazoviek.
3. Dizajnový systém (farby, typografia M3) → `ui/theme/`, `docs/DESIGN.md`.
4. Náhľady kľúčových obrazoviek a ich posúdenie.
5. Implementácia nástroj po nástroji, s unit testom vzorcov.
