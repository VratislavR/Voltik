# Rozsah aplikácie Voltík: čo bude a čo nebude obsahovať

Stav: návrh na schválenie (2026-12-08). Čísla v zátvorkách (#) odkazujú na [NAVRHY-KALKULACIEK.md](NAVRHY-KALKULACIEK.md). **EBT** = e-book Elektroinštalácia bez tajomstiev.

## Kľúčové rozhodnutia
- **Pre koho:** študenti SOŠ/SPŠ elektro (slaboprúd aj silnoprúd), učitelia a majstri odbornej výchovy.
- **Zadarmo, bez reklám, bez účtu, úplne offline.** Aplikácia nezbiera žiadne osobné údaje.
- **Len slovenčina**, čísla s desatinnou čiarkou, normy STN/EN.
- **Android 8.0+**, telefón aj tablet (na tablete zoznam a detail vedľa seba).
- Obsah z autorových e-bookov a ťahákov (Elektronika v mapách, Elektroinštalácia bez tajomstiev, revízne e-booky, Elektro ťahák).
- Revízne protokoly a kontrolné zoznamy patria do **samostatnej aplikácie na revízne správy**, nie do Voltíka.

## Štruktúra aplikácie
Dolná lišta s 5 záložkami: **Kalkulačky · Diagnostika · Tabuľky · Učivo · Kvíz**.
Na každej záložke je vyhľadávanie, **Obľúbené** a **Naposledy použité**.

---

## ČO BUDE OBSAHOVAŤ

### 1. Kalkulačky (72)
Každá kalkulačka má schému s hodnotami pri súčiastkach, výpočet oboma smermi, **postup výpočtu krok za krokom** a zdieľanie výsledku ako text. Kde to dáva zmysel, ponúkne aj najbližšiu hodnotu z radu E.

**1.1 Základy obvodov (12)**
1. Ohmov zákon a výkon, interaktívne Ohmovo koleso (#76)
2. Práca, energia, účinnosť
3. Rezistory sériovo, paralelne a kombinácia, návrh z radu E (#43)
4. Kondenzátory sériovo a paralelne
5. Cievky sériovo a paralelne
6. Delič napätia, aj nezaťažený a zaťažený, aj návrh z radu E
7. Delič prúdu (#78)
8. Pomer rezistorov
9. Skutočný zdroj: svorkové napätie, skrat, prispôsobenie (#77)
10. Wheatstonov mostík (#40)
11. Prepočet hviezda ↔ trojuholník (Y-Δ)
12. Odpor vodiča a teplotná závislosť (#45)

**1.2 Striedavý prúd (14)**
13. Hodnoty signálu: sínus, obdĺžnik, trojuholník (U<sub>max</sub>, U<sub>šš</sub>, U<sub>ef</sub>, U<sub>stred</sub>) (#15, #82)
14. Okamžitá hodnota u(t) s grafom (#14)
15. Frekvencia, perióda, uhlová frekvencia, vlnová dĺžka (#70)
16. Reaktancia X<sub>L</sub> a X<sub>C</sub>
17. Impedancia RLC sériovo a paralelne, fázorový diagram (#58, #83)
18. Rezonancia LC, činiteľ akosti, šírka pásma
19. Filtre RC a RL (dolný a horný priepust) s frekvenčnou charakteristikou
20. Prechodový dej RC a RL s grafom a tabuľkou τ (#80)
21. Výkony P, Q, S a účinník (#10)
22. Trojfázová sústava Y/D (#84)
23. Kompenzácia účinníka (#11)
24. Účinník metódou troch voltmetrov (#12)
25. Transformátor: prevod, prúdy, výkon, U = 4,44·f·N·Φ (#16)
26. Decibely (napätie, výkon, dBm)

**1.3 Súčiastky a elektronika (21)**
27. Kondenzátor a cievka z rozmerov (#81)
28. Energia a náboj kondenzátora (#48)
29. Kapacitný delič (#47)
30. Výkonové zaťaženie rezistora (#46)
31. Predradný rezistor LED, aj pre reťazec LED a LED zapojené paralelne, s databázou LED (#51)
32. Zenerov stabilizátor (#52)
33. Tranzistor ako spínač, vrátane strát MOSFET (#85, #86)
34. Usmerňovač s filtrom: U<sub>DC</sub>, zvlnenie, filtračný kondenzátor (#53, #54)
35. Stabilizátor 78xx: strata a chladenie (#87)
36. Nastaviteľný stabilizátor LM317 (napäťový aj prúdový)
37. Účinnosť zdroja (#55)
38. Operačný zosilňovač: invertujúci, neinvertujúci, sledovač, sčítací, komparátor, diferenciálny (#88)
39. Časovač 555: astabilný a monostabilný
40. PWM: striedanie a stredná hodnota (#57)
41. Chladič a tepelný odpor (#65)
42. Batéria: výdrž a čas nabíjania (#66)
43. A/D prevodník
44. Číselné sústavy BIN/OCT/DEC/HEX a ASCII (#61)
45. Termočlánky J a K (#62)
46. PT100 a PT1000 (#63)
47. Šírka a odpor cesty na DPS (#67)

**1.4 Meranie (5)**
48. Bočník ampérmetra a predradník voltmetra (#41)
49. Citlivosť analógového meradla (#42)
50. Chyba merania: trieda presnosti, digitálny prístroj ±(% + digity) (#43)
51. Vplyv vnútorného odporu voltmetra (#44)
52. Osciloskop: napätie a perióda z dielikov, útlm sondy (#89)

**1.5 Elektroinštalácie (11)**
53. Prúd z výkonu → istič (1f/3f, P alebo S, cos φ) (#1, EBT)
54. Prierez vodiča podľa prúdu, uloženia a teploty (#2, EBT)
55. Úbytok napätia 1f/3f s kontrolou 3 % / 5 % (#3, EBT)
56. Prúd v N vodiči (#4)
57. Kontrola istenia I<sub>B</sub> ≤ I<sub>n</sub> ≤ I<sub>Z</sub> (#5)
58. Ističe B/C/D: prúd okamžitého vypnutia (#6)
59. Motor: prúd, záberový prúd, istenie a prívod (#8)
60. Zapojenie motora Y/Δ podľa štítku a siete (#9)
61. Spotreba energie a cena (#18)
62. Vypínací čas podľa siete (#100)
63. Krútiaci moment a otáčky motora (#69)

**1.6 Ochrana a revízne výpočty (9)**
64. Prúd telom a dotykové napätie (#99)
65. Impedancia slučky Z<sub>s</sub> pre ističe aj poistky gG (#7, #101)
66. Z<sub>s</sub> s teplotnou korekciou a neistotou prístroja (#102, #103)
67. Skratový prúd I<sub>k</sub> = U<sub>0</sub>/Z<sub>s</sub> (#104)
68. Sieť TT: R<sub>A</sub> × I<sub>Δn</sub> ≤ 50 V (#105)
69. Prierez PE, hlavné a doplnkové pospájanie (#106, #107)
70. Spojitosť PE: očakávaný odpor (#108)
71. Izolačný odpor: skúšobné napätie, limit, viac obvodov naraz (#36, #109)
72. Skúška prúdového chrániča, uzemňovač metódou 62 % (#110, #111)

### 2. Diagnostika: interaktívne mapy ÁNO/NIE (127)
Študent odpovedá na otázky a appka ho dovedie k výsledku **✔ dobrá / ✖ chybná / → ďalšie meranie**. Pri každej mape: prístroj a rozsah, dobrá a chybná hodnota, typické poruchy, tip a červené upozornenie POZOR.
- **Meranie súčiastok multimetrom: všetkých 100 máp** (A1–A100, #93)
- **Čítanie schém: 12 máp** (B1–B12)
- **Lineárne zdroje: 12 máp** (B13–B24)
- **Poruchy elektroinštalácie: 3 mapy** (EBT): vypadáva istič, vypadáva chránič, nefunguje zásuvka alebo svetlo

### 3. Tabuľky, kódy a dekódery (28)
1. Farebný kód rezistora 3–6 pásov, oboma smermi (aj hodnota → farby)
2. SMD kódy rezistorov (3 a 4 číslice, R ako čiarka, EIA-96)
3. Kódy kondenzátorov (číselné, písmeno tolerancie, SMD, polyester) (#49)
4. Farebný kód a SMD kódy cievok
5. Rady E6–E192
6. Polarita súčiastok (elektrolyt, tantal, LED, dióda)
7. Schematické značky STN EN 60617 s americkými variantmi (#97)
8. Logické členy a pravdivostné tabuľky
9. Veličiny, jednotky, predpony SI a konštanty
10. Rezistivita a teplotný súčiniteľ materiálov
11. Prierezy AWG ↔ mm²
12. Farby vodičov PE, N, L1–L3 a PEN; staré farby (#24)
13. Dekóder harmonizovaného označenia vodičov (H07RN-F…) (#25)
14. Dekóder označenia CYKY, CY, CYA (#26)
15. Trieda reakcie na oheň (CPR) (#27)
16. Dekóder IP kódu (#28)
17. Sústavy TN-C, TN-S, TN-C-S, TT, IT so schémami (#29)
18. Triedy ochrany spotrebičov 0, I, II, III (#30)
19. Kúpeľňa: zóny 0–2 podľa STN 33 2000-7-701:2025 (#31)
20. Prúdové chrániče: typy AC, A, F, B, zapojenie 1f a 3f (#32)
21. Prepäťové ochrany SPD typ 1/2/3 (#33)
22. **Radenie vypínačov 1, 5, 6, 7 so schémami zapojenia** (EBT)
23. **Zásuvka na Slovensku: zapojenie L, N, PE** (EBT)
24. Domová inštalácia v praxi: prierez, istič, chránič pre bežné okruhy (#90)
25. Malé napätie ELV, SELV, PELV (#91)
26. Farby ovládačov a signálok (#35)
27. Lehoty revízií (vyhláška 508/2009 Z. z., STN 33 1610) (#37)
28. Pinouty z učiva: USB (A, B, micro, C), RJ45 T568A/B, HDMI, Arduino Uno, Raspberry Pi GPIO, farby termočlánkov

### 4. Učivo (4 časti)
- **Ťahák**: 13 kapitol z Elektro ťaháku (#75)
- **Elektroinštalácia bez tajomstiev**: 46 tém v 8 častiach ako krátke ilustrované lekcie (EBT)
- **Bezpečnosť**:
  - 5 pravidiel bezpečnej práce, overenie beznapäťového stavu
  - účinky prúdu na človeka (#34)
  - prvá pomoc a tiesňové čísla 155 a 112
  - bezpečnosť pri oprave elektroniky (#98)
  - kto smie čo robiť (vyhláška 508/2009 Z. z.)
- **Dielňa**: multimeter za 5 minút (#95), hodnoty do vrecka (#96), slovník pojmov (EBT)

### 5. Kvíz
- Otázky A–D s vysvetleným výpočtom (#113).
- Úvodná sada: 20 otázok z revízneho e-booku a 2 testy z EBT.
- Sady podľa tém: základy, striedavý prúd, súčiastky, elektroinštalácie, bezpečnosť, revízie.
- Náhodné príklady vygenerované z kalkulačiek s kontrolou výsledku.
- Výsledky sa ukladajú len v telefóne, bez rebríčkov a bez účtu.

### 6. Spoločné funkcie
- Vyhľadávanie naprieč všetkým obsahom, obľúbené, naposledy použité.
- Zadávanie hodnôt s predponami (m, k, M…) a slovenským formátom čísel.
- Postup výpočtu krok za krokom (vzorec → dosadenie → výsledok s jednotkou).
- Svetlá a tmavá téma, podpora veľkého písma (200 %), TalkBack.
- Zdieľanie výsledku ako text.
- Prvá obrazovka s upozornením: pomôcka na učenie, nenahrádza normy ani odbornú spôsobilosť.

---

## ČO NEBUDE OBSAHOVAŤ

| Čo | Prečo |
|---|---|
| Reklamy, platená verzia, predplatné | aplikácia je zadarmo a vhodná do školy |
| Používateľský účet, cloud, synchronizácia, analytika | netreba, všetko je offline; jednoduchší súlad s GDPR a formulárom Data safety v Google Play |
| Revízne protokoly, kontrolné zoznamy revízneho technika (#114), trend uzemnenia (#112) | patria do samostatnej aplikácie na revízne správy |
| Diagnostika spínaných zdrojov a dosiek spotrebičov (B25–B60) | práca na sieťovom potenciáli (primár zdroja, mikrovlnka, indukčná doska) je pre študenta nebezpečná |
| Pinouty starej a spotrebnej techniky (SCART, VGA, DVI, FireWire, S-Video, paralelný port, PS/2, ATX, SATA, Apple, PDMI, OBD-II, autorádio, prívesy, MIDI, GPIB, JTAG, BeagleBone) | mimo učiva, zastarané alebo ľahko dostupné inde |
| Databázy súčiastok (ChipDB, PIC/AVR, 74xx katalóg, batérie), USB špecifikácie, rádiové frekvencie | veľa dát na údržbu, malý prínos pre SOŠ |
| Anténna, VF a audio technika (Yagi, koax, VSWR, ERP, útlmové články, reproduktorové skrine, výhybky, LoRa, Morseov kód) | mimo učiva SOŠ elektro |
| Hobby a úzko špecializované výpočty (niklový pásik, Kanthal, sústruh, závity, remenica, LCD znaky, kryštál, toroid, elektrónkový transformátor, solenoid, relé, krokový motor, LM35, varistor, superkondenzátor, životnosť elektrolytov, prístrojový zosilňovač, nábehový prúd) | malý prínos, rozriedili by aplikáciu |
| Návrh sieťového transformátora (#17) | zjednodušené vzorce dávajú nespoľahlivé výsledky |
| Bleskozvod: počet zvodov, chránený priestor (#21, #22), tyčový uzemňovač z rezistivity pôdy (#20) | projekčná úloha; zjednodušený výpočet by zavádzal |
| Plnenie inštalačných rúrok (#23), pravidlá zásuvkových obvodov (#19), uloženie káblov v zemi (#38), pohyblivé prívody (#39), druhy rozvádzačov | bez spoľahlivého podkladu v aktuálnej norme alebo len popisný obsah |
| Vizuálne simulátory a generátory signálu (audio generátor, simulátor usmerňovača s animáciou) | grafy v kalkulačkách stačia |
| Rozpoznávanie farebného kódu rezistora kamerou | zložité a nespoľahlivé pri rôznom svetle |
| Návrh celej elektroinštalácie, export do PDF, tlač | to je práca projektanta, nie študijná pomôcka |
| Čeština, angličtina | cieľovou skupinou sú slovenské školy |
| iPhone (iOS), hodinky, web | najprv Android; ďalšie platformy až podľa záujmu |

---

## Odporúčané poradie vývoja
1. **Základ:** navigácia, vyhľadávanie, obľúbené, komponent na zadávanie hodnôt, postup výpočtu, rady E.
2. **Kalkulačky 1.1, 1.5 a tabuľky 1–5, 12, 16–19, 22–23.** Toto je prvá verzia na Google Play.
3. Kalkulačky 1.2–1.4, zvyšné tabuľky, Ťahák.
4. Diagnostika (mapy ako dátové súbory), Bezpečnosť.
5. Kalkulačky 1.6, EBT lekcie, Kvíz.

Spolu: **72 kalkulačiek, 127 diagnostických máp, 28 tabuliek a kódov, 4 časti učiva, kvíz.**
