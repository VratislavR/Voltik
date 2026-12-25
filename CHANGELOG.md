# Zmeny

## [0.6.0] - 2026-12-25
### Zmenené
- Branding doktorelektro: ikona aplikácie so značkou stetoskop so sondou na tyrkysovej (aj jednofarebná pre tematické ikony Androidu 13+), úvodná obrazovka Androidu 12+ v tyrkysovej.
- Farby značky v celej aplikácii: tyrkysová #22B8A7 s tmavozeleným textom #0A3A35 na výrazných kartách, oranžová pre vypočítané hodnoty a výber, svetlá aj tmavá téma s overeným kontrastom.
- Domov: logo a názov doktorelektro nad názvom Voltík; v úvodnom okne „Voltík pripravuje doktorelektro.sk“.

## [0.5.0] - 2026-12-20
### Zmenené
- Nový vzhľad podľa návrhu „Bento“: svetlosivé pozadie s bielymi kartami, zaoblenia 24 dp, nadpisy a čísla písmom Space Grotesk (OFL, v aplikácii, funguje offline).
- Domovská obrazovka: karta Pokračuj s naposledy otvorenou položkou, dlaždice Kalkulačky, Diagnostika, Tabuľky, Učivo a Kvíz s počtom položiek, obľúbené ako čipy.
- Dolná navigácia: Domov, Kalkulačky, Učivo, Obľúbené (nová obrazovka so všetkými obľúbenými). Diagnostika, Tabuľky a Kvíz sa otvárajú z dlaždíc.
- Kalkulačky: vzorce ako štítky, schéma v bielej karte, výsledok ako veľké číslo v modrej karte s vedľajšími hodnotami v mriežke, rozbaľovací postup výpočtu, tlačidlá Vymazať a Zdieľať.
- Farebný kód: rezistor s hodnotou v karte, každý pás ako riadok farebných kruhov.
- Nadpisy sekcií sú tučný text namiesto modrých pásov.

## [0.4.0] - 2026-12-10
### Zmenené
- Farebné ilustrácie pri každej položke (vlastná vektorová kresba): rezistory s pásmi, SMD, kondenzátory, cievka, LED, čipy, LM317, chladič, batéria, plošný spoj, istič, zásuvka, motor, multimeter a ďalšie.
- Moderný zoznam: položky v zaoblených skupinových kartách, hľadanie ako zaoblené pole, väčšie ikony.
- Interaktivita: medzi záložkami sa dá prechádzať potiahnutím prstom, detail sa vysúva sprava, riadok sa pri stlačení jemne zmenší, dlaždice v schéme plynulo menia farbu, nový výsledok sa vymení animáciou, postup výpočtu sa rozbalí.
- Animácie rešpektujú systémové nastavenie rýchlosti animácií (aj ich vypnutie).

## [0.3.0] - 2026-12-08
### Pridané
- 17 nových kalkulačiek (podľa ElectroDocu): reaktancia a rezonancia, filtre RC a RL, nabíjanie a vybíjanie kondenzátora, predradný rezistor pre LED, operačný zosilňovač, LM317, NE555, chladič, výdrž batérie, vzduchová cievka, šírka cesty na DPS, frekvencia a vlnová dĺžka, A/D prevodník, decibely, Pt100, prúdová slučka 4–20 mA, efektívna hodnota.
- Schémy s dlaždicami pre filtre, nabíjanie kondenzátora a LED (nová značka LED).
- Každá kalkulačka má vlastnú ikonu; pri súčiastkach je to jej schematická značka.
### Zmenené
- Rozloženie ako v ElectroDocu: modrá lišta Voltík so záložkami hore a hustý zoznam s ikonou a názvom (popis je až v detaile).
- Zadané hodnoty v schéme sa zobrazujú s predponou (10 nF namiesto 10n F).

## [0.2.0] - 2026-12-08
### Zmenené
- Nový vzhľad podľa tlačeného Elektro ťaháka: kráľovská modrá a limetková, nadpisy sekcií ako modré pásy s limetkovým štvorčekom, vzorce v svetlomodrých rámčekoch s neproporcionálnym písmom, výsledok v orámovanej karte.
- Upozornenia „Pozor“ v učive sú červené (bezpečnosť), nie žlté.
### Pridané
- Schémy zapojenia s dlaždicami hodnôt pri súčiastkach (Ohmov zákon, sériové a paralelné zapojenie, deliče, zdroj, mostík). Ťuknutím na dlaždicu sa zadá hodnota, vypočítané hodnoty sa zobrazia priamo v schéme.
- Farebný kód rezistora a cievky: nakreslený rezistor s pásmi a stĺpce farieb na výber.
- Ikony skupín v zoznamoch.

## [0.1.1] - 2026-12-08
### Opravené
- Zdieľanie výsledku posiela názov zvolenej možnosti (napr. „1f 230 V“) namiesto jej čísla.
### Zmenené
- Aplikácia sa zostavuje a vydáva v GitHub Actions; APK je v Releases.

## [0.1.0] - 2026-12-08
### Pridané
- 5 záložiek: Kalkulačky, Diagnostika, Tabuľky, Učivo, Kvíz. Vyhľadávanie, obľúbené, naposledy použité.
- 23 kalkulačiek (základy obvodov, elektroinštalácie) s postupom výpočtu a zdieľaním.
- 5 dekóderov (farebný kód, SMD, kondenzátory, cievky, IP) a 7 tabuliek.
- 5 diagnostických máp ÁNO/NIE.
- Elektro ťahák (13 kapitol), Bezpečnosť a prvá pomoc.
- Kvíz: 3 testy, 44 otázok s vysvetlením.
- Svetlá a tmavá téma, podpora veľkého písma a TalkBack.
