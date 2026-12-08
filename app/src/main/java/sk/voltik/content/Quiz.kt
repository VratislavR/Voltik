package sk.voltik.content

data class Question(val text: String, val options: List<String>, val correct: Int, val explanation: String = "")

data class QuizSet(val id: String, val title: String, val subtitle: String, val questions: List<Question>)

private fun q(text: String, a: String, b: String, c: String, d: String, correct: Char, explanation: String = "") =
    Question(text, listOf(a, b, c, d), correct - 'A', explanation)

object Quiz {
    val basics = QuizSet(
        "kviz-ebt-1", "Elektroinštalácia: základy", "Test I z e-booku Elektroinštalácia bez tajomstiev", listOf(
            q("Aké napätie je v SR medzi fázou a nulovým vodičom?", "230 V", "110 V", "400 V", "325 V", 'A', "400 V je medzi dvoma fázami, 325 V je vrcholová hodnota 230 V."),
            q("Ampérmeter zapojíš do obvodu…", "paralelne k spotrebiču", "sériovo so spotrebičom", "medzi L a PE", "kamkoľvek", 'B', "Prúd musí prechádzať cez ampérmeter."),
            q("Kanvica 2 300 W na 230 V odoberá približne:", "1 A", "5 A", "10 A", "23 A", 'C', "I = P / U = 2 300 / 230 = 10 A."),
            q("Spotrebiče v byte sú navzájom zapojené:", "sériovo", "do hviezdy", "striedavo", "paralelne", 'D', "Každý spotrebič dostáva plné napätie 230 V."),
            q("Pri skrate istič vypne vďaka:", "bimetalu", "elektromagnetickej spúšti", "chrániču", "zhášacej komore", 'B', "Bimetal reaguje na preťaženie, elektromagnetická spúšť na skrat."),
            q("Správny začiatok piatich pravidiel je:", "vypnúť → zabezpečiť → overiť", "overiť → vypnúť → zabezpečiť", "zabezpečiť → overiť → vypnúť", "zakryť → overiť → vypnúť", 'A'),
            q("Beznapäťový stav spoľahlivo overíš:", "bezkontaktnou skúšačkou", "jednopólovou fázovkou", "dvojpólovou skúšačkou", "rozsvietením lampy", 'C', "Postup: over skúšačku – zmeraj – znova over skúšačku."),
            q("Záchranná zdravotná služba má číslo:", "150", "158", "159", "155", 'D', "Jednotné európske číslo tiesňového volania je 112."),
            q("Nulový vodič má farbu:", "hnedú", "čiernu", "svetlomodrú", "zelenožltú", 'C'),
            q("Prepínač s radením 6 slúži na:", "ovládanie z dvoch miest", "dve skupiny svetiel", "stmievanie", "ovládanie z troch miest", 'A', "Radenie 6 je striedavý (schodiskový) prepínač."),
            q("Istič B16 vypne okamžite najneskôr pri:", "16 A", "32 A", "48 A", "80 A", 'D', "Charakteristika B: 5 × In = 5 × 16 = 80 A."),
            q("Chránič pre zásuvky v byte má vybavovací prúd:", "10 mA", "30 mA", "300 mA", "3 A", 'B'),
        ),
    )

    val practice = QuizSet(
        "kviz-ebt-2", "Elektroinštalácia: prax", "Test II z e-booku Elektroinštalácia bez tajomstiev", listOf(
            q("V sústave TN-C-S sa vodič PEN rozdelí na:", "L a N", "PE a N", "L1 a L2", "PE a L", 'B'),
            q("Za bodom rozdelenia PEN sa N a PE:", "spoja v každej krabici", "spoja v zásuvke", "môžu zameniť", "nesmú znova spojiť", 'D'),
            q("Značka štvorec v štvorci znamená triedu ochrany:", "0", "I", "II", "III", 'C', "Trieda II = dvojitá alebo zosilnená izolácia."),
            q("Hlavné ochranné pospájanie spája:", "kovové potrubia, PE a uzemňovač", "len fázy", "N a L", "len vypínače", 'A'),
            q("Odbornú prehliadku a skúšku vykonáva:", "poučená osoba", "elektrotechnik", "revízny technik", "distribútor", 'C'),
            q("Lehota revízie inštalácie v murovanej obytnej budove je:", "1 rok", "2 roky", "3 roky", "5 rokov", 'D'),
            q("Varná doska 7,2 kW na 3 × 400 V odoberá na fázu približne:", "10,4 A", "18 A", "31 A", "4 A", 'A', "I = P / (√3 · U) = 7 200 / (1,732 · 400) ≈ 10,4 A."),
            q("Pri výpočte úbytku napätia v jednofázovom obvode rátaš dĺžku vedenia:", "raz", "dvakrát", "trikrát", "vôbec", 'B', "Prúd tečie tam fázou a späť nulákom."),
            q("Podmienka správneho istenia kábla:", "In > Iz", "IB > Iz", "Iz < IB", "IB ≤ In ≤ Iz", 'D'),
            q("Čierny hrot multimetra patrí do zdierky:", "A", "VΩ", "COM", "mA", 'C'),
            q("Chránič vypadne aj pri vypnutých ističoch. Najpravdepodobnejšie ide o:", "spoj N–PE alebo chybný chránič", "preťaženie", "slabú žiarovku", "malý istič", 'A', "Jednopólový istič neodpojí N."),
            q("Medzi L a PE je 230 V, medzi L a N nič. Príčinou je:", "skrat", "prerušený N", "chybný spotrebič", "všetko je v poriadku", 'B'),
        ),
    )

    val revision = QuizSet(
        "kviz-revizie", "Merania a výpočty pri revízii", "20 otázok z e-booku Revízny technik", listOf(
            q("Istič B10 v sieti TN, U₀ = 230 V. Aká je najväčšia dovolená impedancia slučky Zs?", "2,3 Ω", "4,6 Ω", "23 Ω", "0,46 Ω", 'B', "Ia = 5 × 10 = 50 A, Zs ≤ 230 / 50 = 4,6 Ω."),
            q("Istič C20, U₀ = 230 V. Dovolená impedancia slučky Zs je:", "1,15 Ω", "2,3 Ω", "11,5 Ω", "0,575 Ω", 'A', "Ia = 10 × 20 = 200 A; 230 / 200 = 1,15 Ω."),
            q("Za studena nameraná Zs = 1,60 Ω na obvode s ističom B16. Po korekcii na teplotu obvod:", "vyhovuje, 1,5 × 1,60 = 2,4 Ω ≤ 2,875 Ω", "nevyhovuje, 2,4 Ω > 2,3 Ω",
                "vyhovuje bez akéhokoľvek prepočtu", "nevyhovuje, 1,60 Ω > 1,15 Ω", 'A', "Pravidlo 2/3: 1,5 × 1,60 = 2,4 Ω, limit pre B16 je 230 / 80 = 2,875 Ω."),
            q("Najdlhší dovolený vypínací čas koncového obvodu 230 V v sieti TT je:", "0,4 s", "5 s", "0,2 s", "1 s", 'C', "Tab. 41.1 STN 33 2000-4-41: TT, U₀ 230 V → 0,2 s."),
            q("Prívod podružného rozvádzača v sieti TN musí poruchu odpojiť najneskôr do:", "0,2 s", "0,4 s", "1 s", "5 s", 'D', "Rozvodný obvod v sieti TN: 5 s."),
            q("Sieť TT, RA = 400 Ω, chránič 100 mA. Podmienka RA × IΔn ≤ 50 V:", "nie je splnená, 400 V", "je splnená, 40 V", "je splnená, 4 V", "nie je splnená, 60 V", 'B', "400 Ω × 0,1 A = 40 V."),
            q("Akým napätím a s akým limitom skúšate izoláciu zásuvkového obvodu 230 V?", "250 V DC, 0,5 MΩ", "500 V DC, 1 MΩ", "1 000 V DC, 1 MΩ", "500 V AC, 0,5 MΩ", 'B'),
            q("Obvod SELV 24 V skúšate napätím a s limitom:", "250 V DC, 0,5 MΩ", "500 V DC, 1 MΩ", "50 V DC, 0,25 MΩ", "1 000 V DC, 0,5 MΩ", 'A'),
            q("Štyri obvody po 4 MΩ meriate naraz. Prístroj ukáže:", "16 MΩ", "4 MΩ", "1 MΩ", "0,25 MΩ", 'C', "Paralelne zapojené rovnaké odpory: 4 / 4 = 1 MΩ."),
            q("Chránič 30 mA, skúška nábehom prúdu. Ktorá hodnota vybavovacieho prúdu vyhovuje?", "12 mA", "24 mA", "33 mA", "45 mA", 'B', "Vyhovuje rozsah 0,5 až 1 × IΔn, teda 15 až 30 mA."),
            q("Všeobecný chránič 30 mA pri skúške 5 × IΔn musí vypnúť:", "do 40 ms pri 150 mA", "do 300 ms pri 150 mA", "do 40 ms pri 60 mA", "do 500 ms pri 150 mA", 'A'),
            q("Očakávaný odpor vodiča PE 2,5 mm² Cu s dĺžkou 25 m (ρ = 0,0178 Ω·mm²/m) je:", "0,0178 Ω", "0,178 Ω", "1,78 Ω", "0,445 Ω", 'B', "R = 0,0178 × 25 / 2,5 = 0,178 Ω."),
            q("Zvod bleskozvodu mal pri minulej revízii 5,5 Ω, teraz 16 Ω. Čo urobíte?", "zapíšete vyhovuje, rozdiel je bežný", "nárast zapíšete ako nedostatok a preveríte uzemňovač",
                "hodnotu spriemerujete s minulou", "meranie zopakujete so spojenou skúšobnou svorkou", 'B', "Náhly nárast naznačuje koróziu alebo prerušenie."),
            q("Nameraná Zs je 2,00 Ω, presnosť ±(2 % + 2 digity), rozlíšenie 0,01 Ω. Najnepriaznivejšia hodnota je:", "2,02 Ω", "2,04 Ω", "2,06 Ω", "2,40 Ω", 'C', "0,02 × 2,00 + 2 × 0,01 = 0,06 Ω."),
            q("Zs = 1,15 Ω, U₀ = 230 V. Predpokladaný poruchový prúd Ik je:", "20 A", "115 A", "200 A", "265 A", 'C', "Ik = 230 / 1,15 = 200 A."),
            q("Fázový vodič má 25 mm² Cu. Najmenší prierez ochranného vodiča PE je:", "25 mm²", "16 mm²", "12,5 mm²", "10 mm²", 'B', "Pre fázu nad 16 do 35 mm² stačí PE 16 mm²."),
            q("Najväčší ochranný vodič v inštalácii má 25 mm² Cu. Hlavný pospájací vodič zvolíte:", "6 mm²", "10 mm²", "16 mm²", "35 mm²", 'C', "Polovica je 12,5 mm²; najbližší vyrábaný väčší prierez je 16 mm²."),
            q("Prúdová sonda je 30 m od uzemňovača. Napäťovú sondu umiestnite na:", "15 m", "18,6 m", "24 m", "30 m", 'B', "Metóda 62 %: 0,62 × 30 = 18,6 m."),
            q("Kúpeľňa, obvod s ističom B20. Najväčší dovolený odpor doplnkového pospájania je:", "0,25 Ω", "0,5 Ω", "1 Ω", "2,5 Ω", 'B', "Ia = 5 × 20 = 100 A, R ≤ 50 / 100 = 0,5 Ω."),
            q("Poistka gG: pre 5 s je z charakteristiky Ia = 46 A. Dovolená Zs pri U₀ = 230 V je:", "0,2 Ω", "2 Ω", "5 Ω", "10,6 Ω", 'C', "Zs ≤ 230 / 46 = 5 Ω."),
        ),
    )

    val all = listOf(basics, practice, revision)
}
