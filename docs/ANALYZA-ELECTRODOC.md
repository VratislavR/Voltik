# Analýza ElectroDoc (free verzia, slovenská lokalizácia)

Zdroj: 38 screenshotov od zadávateľa (2026-12-08). Slúži ako referencia pre UX návrh Voltíka.
**Nepreberáme** ich grafiku, ikony, ilustrácie ani texty a tabuľky. Voltík bude mať vlastný dizajn aj obsah. Preberáme len overené vzory správania.

## 1. Vizuál

| Prvok | ElectroDoc |
|---|---|
| Štýl | starší Material (približne 2015): svetlozelená horná lišta, tmavšia zelená stavová lišta, svetlosivé pozadie |
| Horná lišta | späť, názov (dlhé názvy sú orezané „Kalkulátor predradenéh…“), tlačidlo **f(x)** (vzorce), zdieľanie |
| Domov | 4 záložky: **Kalkulátory / Rozloženie / Zdroje / Doplnky**, dlhý zoznam s fotorealistickými ikonami, na konci „Viac funkcií“ (Pro) |
| Hodnoty | zelené obdĺžnikové „tlačidlá“: názov veličiny + hodnota s jednotkou (napr. `R / 5 Ω`), rozmiestnené okolo schémy |
| Výsledky | sivý text pod schémou (strata výkonu, prúd, najbližšia hodnota) |
| Voľby | rozbaľovacie zoznamy (režim, rada E, materiál), zaškrtávacie políčka |
| Tabuľky | HTML stránky (WebView) s obrázkami a tabuľkami, tlačidlá lupy +/− |
| Reklama | banner dole na každej obrazovke |

## 2. Navigácia
- **Kalkulátory** (24 položiek, free): farebný kód rezistorov, SMD kód, farebný kód cievok, Ohmov zákon, reaktancia/rezonancia, filtre, delič napätia, pomer rezistorov, rezistory sériovo/paralelne, kondenzátory sériovo/paralelne, nabíjanie kondenzátora, operačný zosilňovač, predradný rezistor LED, nastaviteľný regulátor, NE555, strata výkonu, životnosť batérie, návrh cievky, úbytok napätia, šírka ciest DPS, výkon, konvertor frekvencie, A/D konvertor.
- **Rozloženie** (pinouty, 26 položiek): USB, sériový, paralelný port, Ethernet, RJ, SCART, DVI, HDMI, DisplayPort, VGA, S-Video, jack, FireWire, RCA, audio DIN, XLR a DMX, ATX, EIDE/ATA–SATA, PS/2-AT, 25-párový kábel, optické vlákno, MIDI, Lightning, OBD-II, ISO autorádio, Arduino Uno.
- **Zdroje** (21 položiek): databáza PIC, PIC ICSP / AVR ISP, ChipDB, USB špecifikácie, rezistivita, AWG/SWG, zaťažiteľnosť, štandardné rezistory a kondenzátory, kódy kondenzátorov, schematické značky, symboly a skratky, predpony SI, ASCII, logické hradlá, prepínače, 78xx, batérie, gombíkové batérie, decibely, rádiofrekvencie.
- **Doplnky**: na screenshotoch nie sú.
- Na Pro obrazovke je navyše „Vzorce a informácie“, PCI a PCI Express zbernica (nie sú v popise na Play).
- **Chýba:** vyhľadávanie, obľúbené a naposledy použité (aspoň na screenshotoch ich nevidno).

## 3. Vzor kalkulačky (to najcennejšie)
1. Krátky popis, čo nástroj počíta.
2. **Schéma zapojenia s hodnotami priamo pri súčiastkach**: študent vidí, kde je ktorá veličina. Didakticky silné.
3. **Obojsmerný výpočet:** ktorúkoľvek hodnotu možno zadať a ostatné sa dopočítajú (delič: R1, R2, Vin → Vout, alebo pomer → R1, R2). „Zamknúť hodnotu“ určuje, čo sa nemení.
4. **Rady E všade:** „Použiť rezistor z rady E24“ → „Najbližšia hodnota: 5,1 Ω (chyba 2 %)“ + tlačidlo „Nastaviť túto“.
5. Odvodené výsledky textom: strata výkonu, prúd, náboj v čase t.
6. Režimy cez rozbaľovací zoznam: typ filtra (DP/HP, RC/RL), zapojenie OZ (neinvertujúci, invertujúci, diferenciálny), NE555 (astabilný, astabilný < 50 %, monostabilný), regulátor (napäťový/prúdový), napätie (DC, AC 1f, AC 3f 3-vodič, 3f 4-vodič).
7. Graf: frekvenčná charakteristika filtra (dB vs. Hz, log. os).
8. Databáza s úpravou: LED (farba → Vf, If), LM317 (Vref, Iadj).

## 4. Obsah jednotlivých kalkulačiek (vstupy → výstupy)
| Nástroj | Vstupy | Výstupy / poznámka |
|---|---|---|
| Farebný kód rezistora | stĺpce farieb (4 prúžky) | `1,1 kΩ ±5 %` |
| SMD kód | kód (napr. 333), „podčiarknuté“ | 33 kΩ, upozornenie na výnimky |
| Farebný kód cievky | farby | `1 µH ±10 %` |
| Ohmov zákon | dve z U, I, R | tretia, výkon, najbližšie R v rade E |
| Reaktancia | C + f / L + f, režim rezonancie | X<sub>C</sub>, X<sub>L</sub> |
| Filtre | typ, R, C | medzná frekvencia, graf |
| Delič napätia | R1, R2, Vin, (RL) | Vout, pomery, Ptot, prúd |
| Pomer rezistorov | R1, R2 alebo pomer, rada E | konfigurácie samostatne / sériovo / paralelne s chybou |
| R a C sériovo/paralelne | požadovaná hodnota, rada E | dve dvojice z rady E sériovo a paralelne, chyba |
| Nabíjanie C | R, C, V, čas t alebo n·RC | τ, Imax, Qmax, I(t), Q(t) |
| Operačný zosilňovač | zapojenie, R1, R2, Vin | zisk, Vout |
| Predradný R pre LED | Vcc, LED (zoznam), počet LED v sérii | R, P(R), P(LED) |
| Regulátor LM317 | Vin, R1, R2 / Iout | Vout, P(ic) |
| NE555 | režim, R1, R2, C1 | frekvencia, striedanie, upozornenie na rozsah R |
| Strata výkonu | P, Rth j-c, c-h, h-a, okolie | teploty chladiča, puzdra, priechodu |
| Životnosť batérie | kapacita, prúd a čas v 3 stavoch | priemerný prúd, výdrž |
| Návrh cievky | typ, priemer, výška, závity | plocha, L |
| Úbytok napätia | materiál, prierez (AWG), DC/AC, dĺžka, U, I | ΔU (V, %), U na konci, strata, prierez v cmil/mm² |
| Šírka ciest DPS | I, dĺžka, hrúbka Cu, vrstva, teploty | šírka (µm, mil), R, ΔU, P (IPC-2221) |
| Frekvencia | f alebo T, rýchlosť vlny | λ, λ/2, λ/4, λ/8 |
| A/D prevodník | bity, Vref−, Vref+, ADC hodnota | LSB, počet stupňov, napätie pre hodnotu |

## 5. Slabiny = príležitosti pre Voltík
| ElectroDoc | Voltík |
|---|---|
| Reklamy na každej obrazovke | bez reklám (vhodné do školy) |
| Tabuľky a pinouty po anglicky (USB, Ethernet, rádio, prepínače) | všetko po slovensky |
| Americké normy: AWG, cmil, NEC tabuľka zaťažiteľnosti | mm², STN/EN (STN 33 2000-5-52, STN EN 60617) |
| Desatinná bodka (`15.915 Ω`) v slovenskom rozhraní | čísla podľa lokálu (`15,915 Ω`) |
| Vstupy aj výsledky vyzerajú rovnako (zelené obdĺžniky) | jasne odlíšiť zadané a vypočítané hodnoty |
| Sivý text s nízkym kontrastom, orezané názvy | Material 3, kontrast ≥ 4,5 : 1, veľké písmo |
| Tabuľky ako obrázky/HTML s lupou | natívne tabuľky (Compose), čitateľné aj na malom displeji |
| Bez vyhľadávania a obľúbených | vyhľadávanie, obľúbené, naposledy použité |
| f(x) = len vzorec | **postup výpočtu krok za krokom** (dosadenie, jednotky), vhodné na písomky |
| Čudné jednotky (`723.432 mHz`) | rozumné predpony a zaokrúhlenie |
| Bez silnoprúdu (3f, motory, transformátory, istenie) | silnoprúdové kalkulačky pre SOŠ (docs/FUNKCIE.md, sekcia 2) |

## 6. Návrh pre UX krok (na schválenie)
- Domov: vyhľadávanie hore, potom **Obľúbené/Naposledy**, pod tým kategórie (Základy, Súčiastky a kódy, Elektronika, Silnoprúd, Tabuľky, Pinouty). Dolná lišta: Nástroje / Tabuľky / Obľúbené.
- Kalkulačka: zachovať vzor „schéma + hodnoty pri súčiastkach“ a obojsmerný výpočet. Zadané hodnoty ako obrysové polia, vypočítané ako vyplnené. Úprava hodnoty priamo v poli s výberom predpony (m, k, M). Pod schémou výsledky a rozbaľovací **Postup výpočtu**.
- Rady E ako spoločný komponent pre všetky kalkulačky.
