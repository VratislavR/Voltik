# Dizajnový systém Voltíka

## Smer
Návrh z `ui-ux-pro-max` (indigo + oranžová, claymorphism, font Baloo 2) bol pre 15 až 19-ročných príliš detský a fungoval len vo svetlej téme. Preto sme ho upravili:
- **Vecný Material 3** bez dekorácií, aby sa obsah dal rýchlo čítať v dielni aj na hodine.
- **Modrá** (elektrina, dôvera) ako primárna farba, **jantárová** (energia, upozornenie) ako sekundárna. Jantárovou sú označené obľúbené položky a upozornenia.
- **Zelená (tertiary)** znamená *vyhovuje*, **červená (error)** *nevyhovuje*. Farba nikdy nie je jediný signál: vždy je pri nej aj ikona ✔/✖ a text.
- Písmo je systémové Roboto (M3 typografická škála), dobre čitateľné a bez ďalšej závislosti.
- **Dynamické farby (Android 12+) sú zámerne vypnuté**, aby farby výsledkov mali vždy overený kontrast.

## Farby (`ui/theme/Color.kt`)
| Rola | Svetlá | Tmavá |
|---|---|---|
| primary / onPrimary | #1B4F9C / #FFFFFF | #ADC6FF / #002E69 |
| secondary (obľúbené, upozornenia) | #775A00 | #F8BD2A |
| tertiary (vyhovuje) | #006E26 | #6DDD81 |
| error (nevyhovuje) | #BA1A1A | #FFB4AB |
| surface / onSurface | #FAF9FD / #1A1B20 | #121318 / #E3E2E9 |

**Kontrast (WCAG):** text na podklade má 6,1 : 1 až 16,4 : 1. Verdikt na karte výsledku má najmenej 5,0 : 1. Všetko spĺňa minimum 4,5 : 1.

## Rozostupy a tvary
`Spacing`: 4 / 8 / 16 / 24 dp. Tvary sú predvolené M3 (karty 12 dp, polia 4 dp).

## Vzory obrazoviek
- **Zoznam:** vyhľadávanie (cez celý obsah, bez diakritiky), Obľúbené, Naposledy použité, skupiny.
- **Kalkulačka:** popis → vzorec → režimy (FilterChip) → polia (zadané hodnoty sú obrysové polia) → výsledok vo vyplnenej karte (hlavné hodnoty väčším písmom) → rozbaľovací postup výpočtu → poznámky → zdieľanie.
- **Diagnostická mapa:** prístroj a príprava → otázka s tlačidlami Áno/Nie → verdikt (dobrá / chybná / ďalšie meranie / príčina) → V poriadku, Porucha, Tip, POZOR.
- **Tabuľky:** do 3 stĺpcov ako mriežka, širšie tabuľky ako karty „hlavička: hodnota“. Sú tak čitateľné aj na úzkom displeji a pri 200 % písme.

## Prístupnosť
- Dotykové plochy ≥ 48 dp (štandardné M3 komponenty).
- Ikony majú `contentDescription`, dekoratívne ikony `null`.
- Nadpisy sekcií sú označené ako `heading()`. Výsledok a verdikt sú `liveRegion`, TalkBack ich prečíta po zmene.
- Pri 200 % písme sa popisky dolnej lišty zmenšujú (`autoSize`) a nelámu sa. Overené náhľadom `docs/screenshots/05-velke-pismo.png`.

## Vzhľad podľa tlačeného ťaháka (0.2.0)
- Predloha: Elektro ťahák SPŠ (PDF). Preberáme farby a typografické vzory, nie logá ani hlavičku školy.
- Farby (svetlá téma): primary #0038A5 (biely text 9,7 : 1), secondaryContainer limetková #C8E63C (tmavý text #141F00), primaryContainer #E9F0FA pre vzorce, text #121619 na bielej.
- `SectionBand`: modrý pás, limetkový štvorček 10 dp, veľké písmená s rozostupom 1,5 sp; TalkBack číta pôvodný text ako nadpis. Používa sa v zoznamoch, učive a kalkulačkách (Vzorec, Režim výpočtu, Výsledok).
- `FormulaBox`: vzorec neproporcionálnym písmom na svetlomodrom pozadí.
- Vypočítané dlaždice v schéme, vybraný režim a aktívna záložka sú limetkové; zadané hodnoty modré.

## Hlavná obrazovka (0.3.0)
- Ako v ElectroDocu: modrá lišta „Voltík“, pod ňou posuvné záložky (veľké písmená, limetkový indikátor), hustý zoznam: ikona 40 dp v svetlomodrom štvorci + názov (max. 2 riadky). Popis položky je v detaile; pri hľadaní sa pod názvom ukáže záložka.
- Ikony: súčiastkové kalkulačky kreslia schematickú značku (rovnaký kód ako schémy), ostatné Material ikony (`ui/ItemIcon.kt`).
- Dolná navigácia zrušená, záložky sú hore aj na tablete.

## Značka doktorelektro (0.6.0)
- Farby značky: tyrkysová #22B8A7, tmavozelená #0A3A35, oranžová #F58220 (z loga a banera autora). Logo: `res/drawable-nodpi/brand_mark.png`, ikona: `ic_launcher_foreground.png` (+ `ic_launcher_monochrome.png`) na pozadí #22B8A7.
- Svetlá téma: primary #0B6E64 (biely text 6,1 : 1), výrazné karty `hero` #22B8A7 s textom #0A3A35 (5,1 : 1), `secondaryContainer` #FFC48F s #0A3A35 (8,1 : 1) pre vypočítané dlaždice, vybraný režim a navigáciu, pozadie #F2F6F6, text #10201E (15,5 : 1), sekundárny text #475755 (7,0 : 1).
- Tmavá téma: primary #5FD8C9 na #00382F (7,6 : 1), `hero` #0F4F48 s bielym (9,4 : 1), `secondaryContainer` #7A3A00 s #FFDCC2 (6,7 : 1), pozadie #0B1514, text #E3EEEC (15,7 : 1).
- Oranžová #F58220 je len dekorácia (logo, ilustrácie): s textom by nemala kontrast.

## Smer „Bento“ (0.5.0)
- Vybraný z troch návrhov (A Bento, B Osciloskop, C Ťahák 2.0) na plátne návrhov.
- Pozadie #F3F5F9, karty biele (`surfaceContainerLowest`), rádius 24 dp (`shapes.large`), menšie prvky 12–16 dp.
- Písmo: Space Grotesk Medium/Bold pre display, headline a titleLarge (`ui/theme/Type.kt`), text v systémovom písme. Licencia OFL v `assets/licenses/`.
- Výrazné karty (Pokračuj, výsledok): `hero` = primary v svetlej téme, #16336E v tmavej (biely text), limetkové tlačidlo `secondaryContainer`.
- Domov: hlavička, hľadanie, karta Pokračuj, dlaždice 2 × 2 + vysoká Kalkulačky, obľúbené ako čipy. Navigácia dole so 4 položkami.

## Ilustrácie a interakcie (0.4.0)
- Ikony položiek sú farebné ilustrácie súčiastok kreslené v Compose (`ui/Illustrations.kt`, mriežka 48 × 48), na svetlom podklade `artTile` aj v tmavej téme, aby čierne čipy ostali viditeľné. Sú dekoratívne (názov je vedľa), TalkBack ich neohlasuje. Prehľad: `docs/screenshots/12-ikony.png`.
- Zoznam: skupinové karty (`surfaceContainerLow`, rádius 16 dp len na okrajoch skupiny), oddeľovač od textu, ikona 48 dp.
- Pohyb: HorizontalPager medzi záložkami, AnimatedContent pri otvorení detailu (posun o tretinu šírky + prelínanie 160–220 ms), stlačenie riadku mierka 0,97, `animateColorAsState` pri dlaždiciach, výsledky sa menia prelínaním. Compose sám rešpektuje systémovú mierku animácií.

## Schémy a farebný kód
- Schéma je dáta (`calc/Schematic.kt`), kreslí ju `ui/SchematicView.kt` farbou `onSurface`; značky podľa STN EN 60617 (rezistor ako obdĺžnik).
- Dlaždice: zadaná hodnota = `primary`, vypočítaná = `secondaryContainer` (limetková), nezadaná = obrys a „?“. Ťuknutie otvorí dialóg s rovnakou kontrolou čísla ako textové pole.
- Farebné stĺpce: 48 dp vysoké, text čierny alebo biely podľa vyššieho kontrastu, vybraná farba má 3 dp rámik `primary`, rola RadioButton.
- Pri písme nad 130 % sa schéma aj farebné stĺpce nahradia klasickými poľami, aby sa nič neprekrývalo.

## Náhľady
`docs/screenshots/` generuje `ScreenshotTest` (Robolectric, 360 × 800 dp) pri `gradlew testDebugUnitTest`.
