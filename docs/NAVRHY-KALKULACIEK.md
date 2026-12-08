# Návrhy kalkulačiek, tabuliek a obsahu

Prejdené 2026-12-08: elektrolab.eu (prehľad kalkulačiek, 225 kalkulačiek v 19 kategóriách, 35 odborných článkov) a elmit.sk.
**murat.sk (13 článkov) a silring.sk (1 článok) automatické čítanie odmietli.** Ich témy sú zaradené len podľa názvu článku (zdroj *MUR\**, *SIL\**).

> Weby slúžia ako **inšpirácia, čo počítať**. Vzorce a hodnoty v tabuľkách vo Voltíku budú z noriem STN/EN a učebníc, nie skopírované z týchto webov.

Sekcie D–F (č. 75–114) sú z podkladov od zadávateľa: ťaháky a e-booky (2026-12-08).

**Ako vyberať:** napíš čísla, napríklad „1, 2, 5, 23–27“.
Stĺpec *ED*: ✓ = ElectroDoc to má (free alebo Pro). Stĺpec *SOŠ*: ★ = priamo v učive, ☆ = rozšírenie.
Zdroje: EL = kalkulačka na elektrolab.eu, ELč = článok na elektrolab.eu, ELM = elmit.sk, MUR/SIL = murat.sk/silring.sk, *vlastný* = môj návrh, ktorý z tém vyplýva.

## A. Elektroinštalácie a silnoprúd — kalkulačky
| # | Názov | Čo robí | Zdroj | ED | SOŠ |
|---|---|---|---|---|---|
| 1 | Istič podľa výkonu | 1f 230 V / 3f 400 V, P alebo S, cos φ → prúd a najbližší vyšší menovitý istič | EL | | ★ |
| 2 | Prierez vodiča podľa prúdu | prúd, spôsob uloženia (A, B, C…), teplota okolia, počet vodičov → minimálny prierez Cu/Al | ELč, MUR\* | | ★ |
| 3 | Úbytok napätia na vedení | 1f/3f, materiál, prierez v mm², dĺžka, prúd → ΔU vo V a %, kontrola limitu | EL | ✓ (AWG) | ★ |
| 4 | Prúd v N vodiči | nesymetrické zaťaženie fáz → prúd v neutrálnom vodiči | EL | | ★ |
| 5 | Koordinácia istič–vodič | kontrola I<sub>B</sub> ≤ I<sub>n</sub> ≤ I<sub>Z</sub> (spojenie 1 + 2) | *vlastný* | | ★ |
| 6 | Charakteristiky ističov B/C/D | I<sub>n</sub> → rozsah okamžitej spúšte (3–5, 5–10, 10–20 × I<sub>n</sub>), vypne pri danom skratovom prúde? | ELč | | ★ |
| 7 | Impedancia slučky / samočinné odpojenie | Z<sub>s</sub> ≤ U<sub>0</sub>/I<sub>a</sub> pre B/C/D → max. impedancia a max. dĺžka vedenia | *vlastný*, ELč | | ★ |
| 8 | Prúd motora a orientačné istenie | P, U, cos φ, η → I<sub>n</sub>, záberový prúd, odporúčaný istič a prierez prívodu | ELč | | ★ |
| 9 | Zapojenie motora Y/Δ | štítok (230/400 V, 400/690 V) + sieť → hviezda alebo trojuholník; 1f prevádzka s kondenzátorom | ELč | | ★ |
| 10 | Výkony P, Q, S a účinník | 1f/3f, U, I, cos φ → P, Q, S, výkonový trojuholník | EL | | ★ |
| 11 | Kompenzácia účinníka | P, cos φ<sub>1</sub> → cos φ<sub>2</sub>: Q<sub>C</sub> a kapacita (1f, 3f v Y/Δ) | EL | | ★ |
| 12 | Účinník metódou troch voltmetrov | U, U<sub>R</sub>, U<sub>Z</sub> → cos φ (laboratórne meranie) | EL | | ★ |
| 13 | Obmedzenie nábehového prúdu | rozbehový prúd, NTC/rezistor | EL | | ☆ |
| 14 | Okamžitá hodnota striedavého napätia | U<sub>m</sub>, f, φ, t → u(t), graf sínusovky | EL | | ★ |
| 15 | Efektívna, stredná a vrcholová hodnota | U<sub>ef</sub> ↔ U<sub>m</sub> ↔ U<sub>šš</sub> ↔ U<sub>stred</sub> | EL | ✓ Pro | ★ |
| 16 | Transformátor 1f | prevod, prúdy primár/sekundár, výkon | EL | | ★ |
| 17 | Návrh malého sieťového transformátora | výkon → prierez jadra (EI plechy), závity/V, prierez drôtu | EL | | ☆ |
| 18 | Spotreba energie a cena | P, čas, cena za kWh → kWh, € za deň/mesiac/rok | EL | | ★ |
| 19 | Zásuvkové a svetelné obvody | kontrola pravidiel: max. 10 vývodov, súčet príkonu, istenie svetelného obvodu ≤ 25 A | ELč | | ☆ |
| 20 | Odpor tyčového uzemňovača | rezistivita pôdy, dĺžka, priemer → R<sub>E</sub>; viac tyčí paralelne | *vlastný*, ELč | | ☆ |
| 21 | Bleskozvod: počet zvodov | obvod a rozmery objektu, výška, nebezpečenstvo výbuchu → počet zvodov | ELč, MUR\* | | ☆ |
| 22 | Bleskozvod: chránený priestor | výška zachytávača → polomer chráneného priestoru (metóda ochranného uhla/guľa) | EL, MUR\* | | ☆ |
| 23 | Plnenie inštalačnej rúrky / chráničky | počet a priemer káblov → minimálny priemer rúrky | *vlastný*, MUR\* | | ☆ |

## B. Tabuľky, dekódery a prehľady pre elektroinštalácie
| # | Názov | Obsah | Zdroj | ED | SOŠ |
|---|---|---|---|---|---|
| 24 | Farby vodičov | PE, N, L1–L3 podľa STN 34 7411 / STN EN 60445, staré farby pri rekonštrukcii | ELM, MUR\*, ELč | | ★ |
| 25 | Dekóder harmonizovaného označenia vodiča | zadáš H07RN-F, H05VV-F… → norma, napätie, izolácia, plášť, konštrukcia jadra | ELč | | ★ |
| 26 | Dekóder označenia káblov CYKY, CY, CYA | CYKY-J 3×2,5 → materiál, izolácia, PE žila, počet žíl, prierez, použitie | ELč, MUR\* | | ★ |
| 27 | Trieda reakcie na oheň (CPR) | A<sub>ca</sub>–F<sub>ca</sub>, s1–s3, d0–d2, a1–a3 → význam, kde sa smie použiť | ELč | | ☆ |
| 28 | Dekóder IP kódu | 1. a 2. číslica, prídavné a doplnkové písmeno → popis ochrany | ELč | ✓ Pro | ★ |
| 29 | Sústavy TN-C, TN-S, TN-C-S, TT, IT | schémy, význam písmen, zapojenie zásuvky v každej sústave | ELč | | ★ |
| 30 | Triedy ochrany spotrebičov | 0, I, II, III → symboly, princíp ochrany | ELč | | ★ |
| 31 | Kúpeľne a sprchy | zóny 0–3: rozmery, požadované IP, čo kde smie byť, chránič 30 mA | ELč, SIL\* | | ★ |
| 32 | Prúdové chrániče | typy AC, A, F, B; citlivosť; zapojenie 1f a 3f; chránič vs. istič | ELč, MUR\* | | ★ |
| 33 | Prepäťové ochrany SPD | typ 1/2/3, zóny LPZ, vlny 10/350 a 8/20 µs, kam ktorý typ | ELč, MUR\* | | ★ |
| 34 | Účinky prúdu na človeka a prvá pomoc | prahy (vnímanie, odpútanie, fibrilácia), postup prvej pomoci | ELč | | ★ |
| 35 | Farby ovládačov a signálok | červená, žltá, zelená, modrá… a ich význam | ELč | | ★ |
| 36 | Minimálny izolačný odpor | skúšobné napätie podľa obvodu (SELV, ≤ 500 V, > 500 V) → minimálny odpor | ELč | | ★ |
| 37 | Lehoty revízií (OPaOS) | podľa druhu prostredia; spotrebiče skupín A–E podľa STN 33 1610 | ELč | | ★ |
| 38 | Uloženie káblov v zemi | hĺbky, krytie, súbehy a križovanie | ELč | | ☆ |
| 39 | Pohyblivé prívody a ohybné vodiče | pevné vs. ohybné vodiče, typy šnúr, odľahčenie ťahu | ELč | | ☆ |

## C. Elektronika a meranie — vybrané z 225 kalkulačiek elektrolab.eu
| # | Názov | Čo robí | ED | SOŠ |
|---|---|---|---|---|
| 40 | Wheatstonov mostík | neznámy odpor, výstupné napätie mostíka | | ★ |
| 41 | Bočník ampérmetra a predradník voltmetra | rozšírenie rozsahu meradla: odpor a výkon | | ★ |
| 42 | Citlivosť analógového meradla | Ω/V, vnútorný odpor | | ★ |
| 43 | Chyba merania | trieda presnosti, rozsah, nameraná hodnota → absolútna a relatívna chyba | | ★ |
| 44 | Vplyv vnútorného odporu voltmetra | skreslenie merania na deliči | | ★ |
| 45 | Odpor vodiča a teplotná závislosť | materiál, dĺžka, prierez, teplota → R | | ★ |
| 46 | Výkonové zaťaženie rezistora | P = U·I, I²R, U²/R, kontrola menovitého výkonu | ✓ | ★ |
| 47 | Kapacitný delič napätia | C1, C2, U → U1, U2 | | ★ |
| 48 | Energia a náboj kondenzátora | W = ½CU², Q = CU | | ★ |
| 49 | Kódy kondenzátorov | SMD kód, keramický kód, farebný kód polyesterového kondenzátora | ✓ (čiastočne) | ★ |
| 50 | Životnosť elektrolytického kondenzátora | teplota a zaťaženie → odhadovaná životnosť | | ☆ |
| 51 | LED sériovo a paralelne | predradný rezistor pre reťazec LED | ✓ | ★ |
| 52 | Zenerova dióda — výkon a stabilizátor | predradný rezistor, výkon diódy | ✓ Pro | ★ |
| 53 | Usmerňovač s filtrom (simulátor) | jednocestný, dvojcestný, mostík, C filter → priebehy, zvlnenie | | ★ |
| 54 | Filtračný kondenzátor zdroja | prúd, frekvencia, dovolené zvlnenie → C | | ★ |
| 55 | Účinnosť zdroja | P<sub>in</sub>, P<sub>out</sub> → η, straty | | ★ |
| 56 | Prístrojový zosilňovač | zisk podľa R<sub>G</sub> | | ☆ |
| 57 | PWM | striedanie, stredná hodnota napätia | | ★ |
| 58 | RLC obvod a impedančný trojuholník | sériový RLC: Z, φ, rezonancia, graf | ✓ (čiastočne) | ★ |
| 59 | Cievka: indukčnosť a reaktancia | rozmery a závity → L; X<sub>L</sub>; viacvrstvová, špirálová | ✓ | ☆ |
| 60 | Útlmové články Π a T | útlm v dB → rezistory | | ☆ |
| 61 | Číselné sústavy a ASCII | BIN/OCT/DEC/HEX, HEX ↔ ASCII | ✓ (ASCII tabuľka) | ★ |
| 62 | Termočlánky J a K | teplota ↔ napätie | | ★ |
| 63 | PT100/PT500/PT1000 | odpor ↔ teplota | ✓ Pro | ★ |
| 64 | Snímač LM35 | napätie ↔ teplota | | ☆ |
| 65 | Chladič a tepelný odpor | P, R<sub>th</sub> → teplota priechodu, potrebný chladič | ✓ | ★ |
| 66 | Nabíjanie akumulátora | kapacita, prúd, účinnosť → čas nabíjania | | ★ |
| 67 | Odpor a prúdové zaťaženie cesty DPS | šírka, hrúbka Cu, dĺžka, teplota | ✓ | ☆ |
| 68 | Vzdialenosť ciest DPS podľa napätia | izolačné vzdialenosti (IPC-2221) | | ☆ |
| 69 | Krútiaci moment a otáčky motora | P, n → M; prevodový pomer remenice | | ★ |
| 70 | Krokový motor | uhol kroku, max. rýchlosť, výkon | | ☆ |
| 71 | Sila elektromagnetu, časové konštanty relé | solenoid a cievka relé | | ☆ |
| 72 | Prevody jednotiek | dB, W ↔ kWh, J ↔ Wh, °C ↔ °F, palce ↔ mm, AWG ↔ mm², Gauss ↔ Tesla, lm/lx/cd | ✓ (čiastočne) | ★ |
| 73 | Morseov kód | prevod textu, zvuk | | ☆ |
| 74 | Koaxiálny kábel, VSWR, ERP/EIRP | anténna technika pre slaboprúd/telekomunikácie | | ☆ |

## D. Z tvojich ťahákov (Elektro ťahák .md a Elektro ťahák SPŠ .pdf)
Ťahák sa dá dať do aplikácie takmer celý ako sekcia **„Ťahák“** (13 kapitol: veličiny, Ohmov zákon, obvody, C a L, striedavý prúd, filtre, značenie, polovodiče, zdroje, OZ, meranie, elektroinštalácia, bezpečnosť). Vzorce v ňom sú zároveň vzorcami pre kalkulačky. Nižšie sú len kalkulačky a karty, ktoré v A–C ešte nie sú.

| # | Názov | Čo robí | ED | SOŠ |
|---|---|---|---|---|
| 75 | **Sekcia Ťahák** | 13 kapitol ťaháku ako prehľadné karty s vyhľadávaním, offline | | ★ |
| 76 | Ohmovo koleso (interaktívne) | ťukneš na hľadanú veličinu (U, I, R, P) → jej 3 vzorce, rovno počíta | ✓ (len kalkulačka) | ★ |
| 77 | Skutočný zdroj | U<sub>0</sub>, R<sub>i</sub>, I → svorkové napätie, skratový prúd, prispôsobenie (max. výkon, η = 50 %) | | ★ |
| 78 | Delič prúdu | I, R1, R2 → prúdy vetvami | | ★ |
| 79 | Théveninova náhrada | postup krok za krokom na jednoduchom obvode | | ★ |
| 80 | Prechodový dej RC aj RL | nabíjanie, vybíjanie, zopnutie cievky; graf a tabuľka 1τ–5τ | ✓ (len RC) | ★ |
| 81 | C a L z rozmerov | doskový kondenzátor (ε<sub>r</sub>, S, d), dlhá cievka (µ<sub>r</sub>, N, S, l) | ✓ (len cievka) | ★ |
| 82 | Hodnoty signálu pre rôzne tvary | sínus, obdĺžnik, trojuholník: U<sub>max</sub>, U<sub>šš</sub>, U<sub>ef</sub>, U<sub>stred</sub>; upozornenie na True RMS | ✓ Pro (len sínus) | ★ |
| 83 | Impedancia R a X paralelne | Z, cos φ (doplnok k sériovému RLC v č. 58) | | ★ |
| 84 | Trojfázová sústava Y/D | U<sub>s</sub> ↔ U<sub>f</sub>, I<sub>s</sub> ↔ I<sub>f</sub>, P = √3·U·I·cos φ | | ★ |
| 85 | Tranzistor ako spínač | I<sub>C</sub>, β, U<sub>riadenia</sub> → I<sub>B</sub> s presýtením, R<sub>B</sub>; pripomienka nulovej diódy | | ★ |
| 86 | MOSFET straty | I<sub>D</sub>, R<sub>DS(on)</sub> → P, potreba chladiča | | ☆ |
| 87 | Stabilizátor 78xx | U<sub>vst</sub>, U<sub>výst</sub>, I → strata, minimálne U<sub>vst</sub>, chladenie | | ★ |
| 88 | OZ: sledovač, komparátor, sčítací | doplnok k invertujúcemu a neinvertujúcemu zapojeniu | ✓ (čiastočne) | ★ |
| 89 | Osciloskop: odčítanie z obrazovky | dieliky × V/div → U, dieliky × s/div → T a f; útlm sondy 1×/10× | | ★ |
| 90 | Domová inštalácia v praxi | svetelný 1,5 mm² B10, zásuvkový 2,5 mm² B16 + chránič, sporák 3f | | ★ |
| 91 | Malé napätie ELV, SELV, PELV | limity AC/DC a čo je ochrana | | ★ |
| 92 | Päť pravidiel bezpečnosti | vypnúť, zabezpečiť, overiť, uzemniť a skratovať, zakryť | | ★ |

## E. Z e-booku Elektronika v mapách (180 strán)
Najsilnejší a najunikátnejší obsah. ElectroDoc ani elektrolab nič podobné nemajú. Mapy sú rozhodovacie stromy ÁNO/NIE → v aplikácii **interaktívny sprievodca**: študent odpovedá a appka ho vedie k výsledku ✔ dobrá / ✖ chybná / → ďalšie meranie.

| # | Názov | Obsah | SOŠ |
|---|---|---|---|
| 93 | **Meranie súčiastok multimetrom** (časť A, 100 máp) | rezistory A1–A10, kondenzátory A11–A21, cievky a transformátory A22–A27, elektromechanika A28–A50, diódy A51–A60, tranzistory a tyristory A61–A75, IO A76–A92, snímače A93–A100 | ★ |
| 94 | **Diagnostika zdrojov a dosiek** (časť B, 60 máp) | čítanie schém B1–B12, lineárne zdroje B13–B24, spínané zdroje B25–B44, dosky spotrebičov B45–B60 (práčka, mikrovlnka, kotol, LED žiarovka…) | ☆ |
| 95 | Multimeter za 5 minút | funkcie Ω, dióda, pípanie, V, F, hFE, A a kde multimeter klame | ★ |
| 96 | Hodnoty do vrecka | dobrá vs. chybná hodnota pre všetky súčiastky na jednom mieste | ★ |
| 97 | Značky STN EN 60617 a americké varianty | karta značiek (dopĺňa schematické značky) | ★ |
| 98 | Bezpečnosť pri oprave elektroniky | 8 pravidiel: vybitie kondenzátorov, primárna strana zdroja, žiarovka v sérii, CAT II… | ★ |

Návrh: do prvej verzie dať z časti A približne 25–30 máp, ktoré sú v učive (rezistor, SMD, trimer, NTC, varistor, kondenzátory, dióda, Zenerova dióda, LED, mostík, NPN/PNP, MOSFET, tyristor, triak, 78xx, LM317, 555, poistka, relé, transformátor). Zvyšok doplniť postupne, lebo každá mapa je dátový súbor a netreba pre ňu nový kód.

## F. Z e-bookov pre revízneho technika (Merania a výpočty, Kontrolné zoznamy)
Výpočty sú presne to, čo chýba v ElectroDocu aj na elektrolabe. Kontrolné zoznamy sú skôr pre prax než pre školu.

| # | Názov | Čo robí | SOŠ |
|---|---|---|---|
| 99 | Prúd telom a dotykové napätie | U, odpor tela → prúd a účinok; napätie na kostre pri poruche | ★ |
| 100 | Vypínací čas podľa siete | TN/TT, koncový/rozvodný obvod, U<sub>0</sub> → dovolený čas (tab. 41.1 STN 33 2000-4-41) | ★ |
| 101 | Z<sub>s</sub> pre poistku gG | I<sub>a</sub> z charakteristiky pre 0,4 s / 5 s → Z<sub>s max</sub> (dopĺňa č. 7 pre ističe) | ★ |
| 102 | Teplotná korekcia Z<sub>s</sub> | nameraná za studena × 1,5 (pravidlo 2/3) → vyhovuje / nevyhovuje | ★ |
| 103 | Z<sub>s</sub> s neistotou prístroja | ±(x % + n digitov) → najnepriaznivejšia hodnota a posudok | ★ |
| 104 | Skratový prúd z impedancie | I<sub>k</sub> = U<sub>0</sub>/Z<sub>s</sub> ≥ I<sub>a</sub> | ★ |
| 105 | Sieť TT: podmienka uzemnenia | R<sub>A</sub> × I<sub>Δn</sub> ≤ 50 V | ★ |
| 106 | Prierez PE a pospájania | prierez fázy → najmenší PE; hlavné pospájanie (½ najväčšieho PE, min. 6 mm² Cu) | ★ |
| 107 | Doplnkové pospájanie | R ≤ 50 V / I<sub>a</sub> (napr. kúpeľňa) | ★ |
| 108 | Spojitosť PE: očakávaný odpor | ρ, dĺžka, prierez → R, porovnanie s nameraným | ★ |
| 109 | Izolačný odpor viacerých obvodov naraz | paralelné obvody → čo ukáže prístroj, či vyhovuje limit | ★ |
| 110 | Vyhodnotenie skúšky chrániča | I<sub>Δ</sub> v rozsahu 0,5–1 × I<sub>Δn</sub>; čas ≤ 300 ms pri I<sub>Δn</sub>, ≤ 40 ms pri 5 × I<sub>Δn</sub> (typ A, AC, S) | ★ |
| 111 | Uzemňovač metódou 62 % | vzdialenosť prúdovej sondy → poloha napäťovej sondy | ★ |
| 112 | Trend uzemnenia zvodov bleskozvodu | porovnanie s minulou revíziou, upozornenie na náhly nárast | ☆ |
| 113 | **Kvíz s vysvetlením** | otázky s možnosťami A–D a vysvetleným výpočtom (20 otázok z e-booku ako začiatok), neskôr kvíz ku každej kalkulačke | ★ |
| 114 | Kontrolné zoznamy revízneho technika (30) | byt, rodinný dom, rozvádzače, kúpeľňa, stavenisko, bleskozvod, FV, nabíjacia stanica… | ☆ |

> Č. 114 a časť výpočtov 99–112 by sa hodili aj do tvojej aplikácie na revízne správy. Rozhodni, či ich chceš v oboch appkách, alebo len v jednej.

## Príloha: všetkých 225 kalkulačiek z elektrolab.eu
Kategórie Audio, VF a Anténna technika sú pre SOŠ elektro skôr okrajové (rádioamatéri, audio nadšenci).

| Kategória | Kalkulačka |
|---|---|
| Anténna technika | Konštrukčný výpočet Bi-Quad antény |
| Anténna technika | Konštrukčný výpočet Logaritmickej periodickej dipólovej antény - LPDA |
| Anténna technika | Konštrukčný výpočet pre J -pól anténu |
| Anténna technika | Konštrukčný výpočet špirálovej antény |
| Anténna technika | Prepočet pomeru napätia v decibeloch |
| Anténna technika | Prepočet pomeru výkonu v db |
| Anténna technika | Výpočet ERP a EIRP |
| Anténna technika | Výpočet absolútnej impedancie záťaže, koeficientu odrazu, VSWR, spätnej straty a straty nesúladu záťaže |
| Anténna technika | Výpočet azimutu a elevácie satelitnej antény |
| Anténna technika | Výpočet charakteristickej impedancie koaxiálneho kábla vzhľadom na jeho rozmery |
| Anténna technika | Výpočet dosahu VHF a UHF antény |
| Anténna technika | Výpočet indukčnosti koaxiálneho kábla |
| Anténna technika | Výpočet rozmerov 7 prvkovej Yagi antény |
| Anténna technika | Výpočet rozmerov kolineárnej dipólovej antény |
| Anténna technika | Výpočet rozmerov konštrukčných prvkov pre HB9CV smerovú anténu |
| Anténna technika | Výpočet veľkosti mikropáskovej plošnej antény |
| Audio | Audio generátor pre Biely šum |
| Audio | Audio generátor s rozmietaním signálu |
| Audio | Audio generátor signálov Sínus, Trojuholník, Obdĺžnik a Píla |
| Audio | Generátor signálu sínus, obdĺžnik, píla a trojuholník |
| Audio | Interaktívny simulátor odozvy RC dolnopriepustného filtra |
| Audio | Interaktívny simulátor odozvy RC hornopriepustného filtra |
| Audio | Interaktívny simulátor odozvy pre RC dolnopriepustný Shelving Filter |
| Audio | Prepočet optimálnej vzdialenosti reproduktora od steny |
| Audio | Prepočet optimálnych rozmerov posluchovej miestnosti |
| Audio | Prepočet rezonančnej frekvencie reproduktorovej skrine |
| Audio | Prepočet vstupnej a výstupnej impedancie nízkofrekvenčného zosilňovača |
| Audio | Prevod skreslenia THD(%) na tlmiaci faktor (dB) a naopak |
| Audio | Prevod vlnovej dĺžky na frekvenciu a naopak |
| Audio | Simulátor vplyvu výstupnej impedancie slúchadlového zosilňovača na frekvenčnú odozvu slúchadiel |
| Audio | Teória a výpočet Butterworth Pi LC dolnopriepustného filtra |
| Audio | Výpočet Linkwitzovej transformácie |
| Audio | Výpočet aktívneho Butterworthovho pásmového filtra štvrtého rádu |
| Audio | Výpočet dvojpásmovej reproduktorovej výhybky zo strmosťou 6 dB, 12 dB, 18 dB a 24 dB, prvého, druhého, tretieho a štvrtého rádu |
| Audio | Výpočet minimálneho priemeru portu (ventu), SPL a dĺžky portu subwoofera |
| Audio | Výpočet parametra RDS(on) MOSFET tranzistora |
| Audio | Výpočet parametrov frekvencie odrazu od podlahy / stropu |
| Audio | Výpočet parametrov transformátora pre stereo zosilňovač triedy A/B |
| Audio | Výpočet reakcie reproduktora na interferencie s okolitými stenami a povrchmi |
| Audio | Výpočet referenčného napätia LM3915 a LM3914 |
| Audio | Výpočet rýchlosti prebehu signálu |
| Audio | Výpočet veľkosti reproduktorovej skrine typu Transmission Line |
| Audio | Výpočet výstupnej frekvencie Hartleyho oscilátora |
| Batérie a akumulátory | Kalkulačka pre výpočet odporu a tepelnej straty niklového pásika |
| Batérie a akumulátory | Výpočet stavu nabitia, zostatkovej kapacity, zostatkovej hodnoty Wh a zostatku Wh článku typu 18650 |
| Batérie a akumulátory | Výpočet tepelných strát batérie |
| Batérie a akumulátory | Výpočet času nabíjania akumulátora |
| Batérie a akumulátory | Výpočet životnosti batérie data loggera |
| Batérie a akumulátory | Výpočet životnosti batérie |
| Digitálna technika | ADC kalkulačka |
| Digitálna technika | Generátor kódu vlastných znakov LCD displeja |
| Digitálna technika | Konverzná kalkulačka: Nástroj pre jednoduchý prevod číselných sústav |
| Digitálna technika | Prepočet hodnôt záťažových kondenzátorov ku kryštálu |
| Digitálna technika | Prevodník HEX na ASCII a ASCII na HEX |
| Diódy | Výpočet hodnoty predradného rezistora pre paralelné a sériove zapojenie LED diód |
| Diódy | Výpočet ideálnej diódy podľa Shockleyho rovnice |
| Diódy | Výpočet menovitého výkonu Zenerovej diódy |
| Diódy | Výpočet optimálnej dĺžky LED pásu |
| Diódy | Výpočet predradného rezistora pre LED diódu |
| Dosky plošných spojov | Výpočet charakteristickej impedancie koplanárneho vlnovodu |
| Dosky plošných spojov | Výpočet dĺžky spájky podľa váhy návinu |
| Dosky plošných spojov | Výpočet elektrickej pevnosti substrátu dosky plošného spoja |
| Dosky plošných spojov | Výpočet impedancie prechodu (via) na doske plošných spojov |
| Dosky plošných spojov | Výpočet kapacity viacvrstvových priechodov (vias) |
| Dosky plošných spojov | Výpočet odporu medenej stopy na základe šírky, dĺžky, hrúbky a teploty. |
| Dosky plošných spojov | Výpočet prúdového zaťaženia stopy na základe šírky, dĺžky, hrúbky a teploty |
| Dosky plošných spojov | Výpočet tepelnej vodivosti dosky plošného spoja |
| Dosky plošných spojov | Výpočet vzdialenosti medzi stopami na PCB pre rôzne úrovne napätia |
| Elektroinštalácie | Teoretický základ výpočtu okamžitej hodnoty striedavého napätia |
| Elektroinštalácie | Výpočet limitu zaťaženia izolovaného medeného vodiča alebo kábla v závislosti od jeho prierezu |
| Elektroinštalácie | Výpočet odporúčanej veľkosti ističa podľa výkonu |
| Elektroinštalácie | Výpočet úbytku napätia a prúdu v neutrálnom vodiči |
| Elektroinštalácie | Výpočet úbytku napätia na vodiči |
| Elektromotory a krokové motory | Interaktívna vizualizácia trojfázového napätia a prúdu v asynchrónnom elektromotore |
| Elektromotory a krokové motory | Komplexný prepočet parametrov krokového motora |
| Elektromotory a krokové motory | Komplexný výpočet limitácie nábehového prúdu |
| Elektromotory a krokové motory | Meranie hodnoty účinníka metódou troch voltmetrov |
| Elektromotory a krokové motory | Výpočet hodnoty účinníka a hodnoty kompenzačného kondenzátora |
| Elektromotory a krokové motory | Výpočet krútiaceho momentu elektromotora |
| Elektromotory a krokové motory | Výpočet maximálnej rýchlosti a výkonu krokového motora |
| Elektromotory a krokové motory | Výpočet posuvu sústružníckeho noža vzhľadom k otáčkam sústruhu a priemeru obrobku |
| Elektromotory a krokové motory | Výpočet pracovného cyklu - PWM |
| Elektromotory a krokové motory | Výpočet prevodového pomeru remenice |
| Elektromotory a krokové motory | Výpočet zdanlivého, činného a jalového výkonu elektrického motora |
| Integrované obvody | Výpočet hodnôt AKO pre integrovaný obvod 555 |
| Integrované obvody | Výpočet časovej konštanty MKO pre integrovaný obvod 555 |
| Kondenzátory | Identifikátor keramických kondenzátorov |
| Kondenzátory | Kalkulačka prevodu kapacity |
| Kondenzátory | Prepočet hodnôt kapacitného deliča napätia |
| Kondenzátory | Prepočet kódu SMD kondenzátora |
| Kondenzátory | Prepočet odhadovanej životnosti elektrolytického kondenzátora |
| Kondenzátory | Prepočet odhadovanej životnosti hliníkového polymérového kondenzátora |
| Kondenzátory | Simulátor nabíjania kondenzátora cez záťaž |
| Kondenzátory | Výpočet ESR kondenzátora z hodnoty tangens stratového uhla Tan(δ) |
| Kondenzátory | Výpočet energie uloženej v kondenzátore |
| Kondenzátory | Výpočet hodnoty polyesterového kondenzátora podľa jeho farebného označenia |
| Kondenzátory | Výpočet impedancie kondenzátora |
| Kondenzátory | Výpočet kapacity kondenzátora na základe jeho náboja |
| Kondenzátory | Výpočet parametrov ladiaceho kondenzátora so vzduchovým dielektrikom |
| Kondenzátory | Výpočet predpokladanej životnosti kondenzátora na základe teploty, zaťaženia a typu kondenzátora |
| Kondenzátory | Výpočet času vybíjania superkondenzátora |
| Napájacie zdroje | Asistent návrhu lineárneho napájacieho zdroja |
| Napájacie zdroje | Simulátor usmerňovača s filtrami |
| Napájacie zdroje | Simulátor šumu a sínusového zvlnenia na DC napätí |
| Napájacie zdroje | Určenie vhodnej kapacity filtračného kondenzátora pre lineárny stabilizovaný zdroj |
| Napájacie zdroje | Výpočet citlivosti analógového meracieho prístroja |
| Napájacie zdroje | Výpočet externých komponentov lineárneho napájacieho zdroja s TL431 |
| Napájacie zdroje | Výpočet hodnoty výstupného napätia lineárneho stabilizátora LX8384-00CP |
| Napájacie zdroje | Výpočet hodnôt externých komponentov beztransformátorového znižujúceho zdroja napätia |
| Napájacie zdroje | Výpočet hodnôt externých komponentov pre spínaný menič LM2576 |
| Napájacie zdroje | Výpočet hodnôt externých komponentov pre spínaný menič MC34063A |
| Napájacie zdroje | Výpočet parametrov filtračnej tlmivky vo vzťahu k vstupnému a výstupnému napätiu, kapacite a odporu. |
| Napájacie zdroje | Výpočet percentuálnej chyby merania |
| Napájacie zdroje | Výpočet prúdu cievky a jej maximálneho výkonu |
| Napájacie zdroje | Výpočet rezistorov deliča napäťovej referencie TL431 |
| Napájacie zdroje | Výpočet rozdielu napätia pri meraní multimetrom |
| Napájacie zdroje | Výpočet účinnosti napájacieho zdroja |
| Napäťové deliče | Prepočet nastaviteľného napäťového regulátora |
| Napäťové deliče | Výpočet napäťového deliča s rezistormi z rady E24/E12/E6 |
| Napäťové deliče | Výpočet napäťového deliča výstupného napätia pre LM317 |
| Napäťové deliče | Výpočet napäťového deliča |
| Napäťové deliče | Výpočet výstupného napätia napäťového deliča a útlmu v dB |
| Operačné zosilňovače | Výpočet napätia a zosilnenia operačného zosilňovača |
| Operačné zosilňovače | Výpočet rezistorov invertujúceho operačního zosilňovača |
| Operačné zosilňovače | Výpočet rezistorov neinvertujúceho operačního zosilňovača |
| Operačné zosilňovače | Výpočet zisku prístrojového zosilňovača |
| Operačné zosilňovače | Výpočet šumového RMS napätia pre prvok obvodu pre danú šírku pásma, odpor a teplotu. |
| Operačné zosilňovače | Výpočet šumového čísla a zisku kaskádovito zapojených zosilňovačov |
| Prevody jednotiek | Kalkulačka prevodu jednotiek dĺžky |
| Prevody jednotiek | Kalkulačka prevodu jednotiek tlaku |
| Prevody jednotiek | Konvertor ASCII textu na BIN |
| Prevody jednotiek | Konvertor BIN na ASCII text |
| Prevody jednotiek | Ludolfovo číslo a jeho výpočet |
| Prevody jednotiek | Orientačný výpočet bleskozvodom chránenej oblasti |
| Prevody jednotiek | Prepočet metrických jednotiek inch na mm |
| Prevody jednotiek | Prepočet svetelných jednotiek |
| Prevody jednotiek | Prepočet teploty v stupňoch Celzia na stupne Fahrenheita |
| Prevody jednotiek | Prepočet veľkosti vnútorného a vonkajšieho metrického závitu |
| Prevody jednotiek | Prevod frekvencie na periódu času |
| Prevody jednotiek | Prevod jednotiek Gauss na Tesla |
| Prevody jednotiek | Prevod jednotiek tlaku |
| Prevody jednotiek | Prevod joulov na watty |
| Prevody jednotiek | Prevod mcd na Lumeny |
| Prevody jednotiek | Prevod napätia alebo výkonu na decibely |
| Prevody jednotiek | Prevod ppm na Hz a naopak |
| Prevody jednotiek | Prevod výkonu vo Wattoch na kilowatthodiny |
| Prevody jednotiek | Prevodník sily |
| Prevody jednotiek | Prevodník sínusového napätia RMS, špičkového napätia a Peak to Peak napätia |
| Prevody jednotiek | Výpočet efektívnej hodnoty RMS napätia sínusového priebehu |
| Prevody jednotiek | Výpočet percentuálneho úbytku napätia |
| Rezistory | Dekoder farebného označenie NTC termistora Wishay NTCLE100E3 |
| Rezistory | Identifikátor špeciálnych fusible a flame retardant rezistorov |
| Rezistory | Prepočet hodnoty rezistora podľa farebného kódu |
| Rezistory | Prepočet kódu SMD rezistora v štandarde EIA a EIA-96 |
| Rezistory | Prepočet kódu SMD rezistora |
| Rezistory | Prepočet napätia na výstupe Wheatstonovho mostíka |
| Rezistory | Výpočet dĺžky odporového drôtu typu Kanthal pre odporovú záťaž |
| Rezistory | Výpočet hodnoty odporu Wheatstonovho mostíka |
| Rezistory | Výpočet hodnoty odporu a výkonu bočníka ampérmetra |
| Rezistory | Výpočet hodnoty odporu nekonečnej odporovej siete |
| Rezistory | Výpočet hodnôt trojice rezistor pre vzťah Delta Wye |
| Rezistory | Výpočet kombinácie celkového odporu sériovo - paralelného zapojenia rezistorov |
| Rezistory | Výpočet odhadovaných parametrov varistora |
| Rezistory | Výpočet paralelného zapojenia rezistorov |
| Rezistory | Výpočet pre Ohmov zákon |
| Rezistory | Výpočet rezistivity komponentu |
| Rezistory | Výpočet sériovej a paralelnej kombinácie rezistorov pre získanie požadovanej hodnoty. |
| Rezistory | Výpočet sériového zpojenia rezistorov |
| Rezistory | Výpočet výkonového zaťaženia rezistora |
| Rezistory | Výpočet výkonu v jednosmernom obvode |
| Rezistory | Výpočet zmeny odporu odporového bočníka vo vzťahu k prechádzajúcemu prúdu a teplote |
| Teplota a chladenie | Prepočet hodnôt snímača teploty LM35 |
| Teplota a chladenie | Prevodník teploty a napätia termočlánkov typu J a K |
| Teplota a chladenie | Výpočet odporu PT100, PT500, PT1000 a PT2000 vo vzťahu k teplote |
| Teplota a chladenie | Výpočet rozptylu výkonu výkonového rezistora na chladiči |
| Teplota a chladenie | Výpočet tepelného odporu |
| Teplota a chladenie | Výpočet tepelného toku vzduchu pri chladení |
| Teplota a chladenie | Výpočet teploty chladiča |
| Transformátory | Odhad magnetickej permeability a indukčnosti neznámeho feritového toroidného jadra |
| Transformátory | Prepočet prúdového odberu primárnej a sekundárnej strany jednofázového transformátora |
| Transformátory | Výpočet parametrov 1F transformátora s EI, EE, M a TU plechmi s viacerými sekundárnymi vinutiami |
| Transformátory | Výpočet parametrov jednofázového jednoduchého transformátora |
| Transformátory | Výpočet parametrov toroidného transformátora |
| Transformátory | Výpočet parametrov výstupného transformátora pre elektrónkový zosilňovač |
| Transformátory | Výpočet sily príťahu solenoidu (elektromagnetu) |
| Transformátory | Výpočet časových konštánt relé |
| VF technika | Generátor a dekóder Morseovho kódu |
| VF technika | Kalkulačka prevodu indukčnosti |
| VF technika | Prepočet fyzikálnych vlastností cievky |
| VF technika | Prepočet hodnoty indukčnosti tlmivky podľa farebného kódu |
| VF technika | Prepočet rezonančnej frekvencie LC článku |
| VF technika | Prevod koeficientu odrazu na impedanciu |
| VF technika | Simulátor impedančného trojuholníka pre sériový RLC obvod |
| VF technika | Výpočet Fresnelovej zóny |
| VF technika | Výpočet VSWR / Útlm odrazu |
| VF technika | Výpočet hodnoty impedančného prispôsobenia pre sieť L, Pi a T |
| VF technika | Výpočet hodnôt hornopriepustného filtra s konštantným k |
| VF technika | Výpočet hodnôt rezistorov pre odrazový / reflexný útlmový článok |
| VF technika | Výpočet hodnôt rezistorov pre vyvážený útlmový článok |
| VF technika | Výpočet hodnôt rezistorov pre útlmový Pí článok |
| VF technika | Výpočet hodnôt rezistorov pre útlmový T článok |
| VF technika | Výpočet hodnôt rezistorov pre útlmový premostený T článok |
| VF technika | Výpočet kmitočtu zádrže pre LCR článok |
| VF technika | Výpočet maximálnej hustoty magnetického indukčného toku |
| VF technika | Výpočet parametrov cievky podľa jej dĺžky, priemeru a počtu závitov |
| VF technika | Výpočet parametrov viacvrstvej cievky |
| VF technika | Výpočet parametrov špirálovej cievky |
| VF technika | Výpočet prenosovej rýchlosti a citlivosti LoRa |
| VF technika | Výpočet reaktancie cievky |
| VF technika | Výpočet rezonančnej frekvencie vzduchovej cievky s pripojenou kapacitou |
| VF technika | Výpočet rezonančného kmitočtu RLC obvodu |
| VF technika | Výpočet vlnovej dĺžky |
| VF technika | Výpočet výstupnej frekvencie Colpittsovho oscilátora |
| VF technika | Výpočet útlmu N-cestného Wilkinsonovho deliča výkonu |
| VF technika | Výpočet šumového čísla a šumovej teploty |
| Vodiče | Parazitná kapacita medzi dvoma paralelnými vodičmi |
| Vodiče | Prepočet priemeru vodiča z AWG na milimetre štvorcové |
| Vodiče | Prepočet priemeru vodiča z milimetrov na milimetre štvorcové |
| Vodiče | Výpočet impedancie krútenej dvojlinky |
| Vodiče | Výpočet indukčnosti drôtu prechádzajúceho nad rovinou |
| Vodiče | Výpočet pre Skin Effect vodiča |
| Vodiče | Výpočet rezistencie kovov používaných v elektronike |
| Vodiče | Výpočet samoindukčnosti vodiča |
| Vodiče | Výpočet vzájomnej indukčnosti paralelne položených vodičov |
| Vodiče | Výpočet úbytku jednosmerného napätia na vodiči |
