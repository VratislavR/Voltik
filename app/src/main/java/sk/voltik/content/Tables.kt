package sk.voltik.content

import sk.voltik.content.Block.Bullets
import sk.voltik.content.Block.Heading
import sk.voltik.content.Block.Para
import sk.voltik.content.Block.Table
import sk.voltik.content.Block.Warning
import sk.voltik.core.ESeries
import sk.voltik.core.Num

/** Statické tabuľky a lekcie. Hodnoty z noriem sú orientačné, záväzné je platné znenie STN. */
object Tables {
    val eSeries = Doc(
        listOf(Para("Menovité hodnoty rezistorov a kondenzátorov v jednej dekáde. Ďalšie dekády dostaneš násobením 10, 100, 1 000…"),
            Table(listOf("Rad", "Tolerancia"), listOf(listOf("E6", "±20 %"), listOf("E12", "±10 %"), listOf("E24", "±5 %"), listOf("E48", "±2 %"), listOf("E96", "±1 %"), listOf("E192", "±0,5 % a menej")))) +
            ESeries.names.flatMap { n -> listOf(Heading(n), Para(ESeries.values(n).joinToString("  ") { Num.plain(it, digits = 3) })) },
    )

    val wireColors = Doc(
        listOf(
            Para("Farby izolácie vodičov podľa STN EN 60445."),
            Table(listOf("Vodič", "Farba"), listOf(
                listOf("Fázový L (L1, L2, L3)", "hnedá, čierna, sivá"), listOf("Nulový (stredný) N", "svetlomodrá"),
                listOf("Ochranný PE", "zelenožltá"), listOf("PEN", "zelenožltá + svetlomodré značenie na koncoch (alebo naopak)"),
                listOf("Jednosmerný +", "červená (odporúčaná)"), listOf("Jednosmerný −", "čierna alebo modrá (odporúčaná)"))),
            Heading("Staré inštalácie (pred rokom 1990)"),
            Table(listOf("Vodič", "Stará farba"), listOf(listOf("Fáza", "čierna, hnedá"), listOf("Nulový N", "svetlomodrá (sivá)"), listOf("Ochranný / PEN", "zelenožltá"))),
            Warning("Farbu nikdy neber ako dôkaz. Pred prácou vždy over beznapäťový stav dvojpólovou skúšačkou."),
            Para("Zelenožltá sa nesmie použiť na nič iné ako ochranný vodič. Svetlomodrá sa môže použiť ako fáza len tam, kde nie je N."),
        ),
    )

    val networkSystems = Doc(
        listOf(
            Para("Prvé písmeno: vzťah zdroja k zemi (T – uzemnený, I – izolovaný). Druhé písmeno: vzťah neživých častí k zemi (T – vlastný uzemňovač, N – spojené s uzemneným bodom zdroja)."),
            Table(listOf("Sústava", "Ako vyzerá", "Kde"), listOf(
                listOf("TN-C", "spoločný vodič PEN pre ochranu aj nulák (4 vodiče)", "staré rozvody, prierezy od 10 mm² Cu"),
                listOf("TN-S", "samostatný N a PE v celej sieti (5 vodičov)", "nové budovy, priemysel"),
                listOf("TN-C-S", "PEN sa v rozvádzači rozdelí na PE a N", "najčastejšie v domoch a bytoch"),
                listOf("TT", "neživé časti na vlastnom uzemňovači", "rekreačné objekty, vidiek; nutný chránič"),
                listOf("IT", "zdroj izolovaný od zeme alebo cez veľkú impedanciu", "nemocnice (operačné sály), bane"),
            )),
            Warning("Za bodom rozdelenia PEN sa vodiče N a PE už nikdy nesmú spojiť."),
            Para("V sieti TT musí platiť RA × IΔn ≤ 50 V (RA – odpor uzemnenia, IΔn – vybavovací prúd chrániča)."),
        ),
    )

    val protectionClasses = Doc(
        listOf(
            Table(listOf("Trieda", "Ochrana pred úrazom", "Značka a príklad"), listOf(
                listOf("0", "len základná izolácia, bez PE", "v nových inštaláciách sa nepoužíva"),
                listOf("I", "základná izolácia + kovový kryt spojený s PE", "pračka, rúra; zástrčka s ochranným kontaktom"),
                listOf("II", "dvojitá alebo zosilnená izolácia, bez PE", "štvorec v štvorci; vŕtačka, nabíjačka"),
                listOf("III", "napájanie malým napätím SELV/PELV", "kosoštvorec s III; ručná lampa 12 V"),
            )),
            Para("Spotrebič triedy II sa nepripája na PE, ani keď má zástrčka ochranný kontakt."),
        ),
    )

    val bathroom = Doc(
        listOf(
            Para("Priestory s vaňou alebo sprchou podľa STN 33 2000-7-701."),
            Table(listOf("Zóna", "Rozsah", "Krytie", "Čo smie byť"), listOf(
                listOf("0", "vnútro vane alebo sprchovej vaničky", "IPX7", "len SELV do 12 V AC / 30 V DC, zdroj mimo zón"),
                listOf("1", "nad vaňou do výšky 2,25 m", "IPX4", "pevne pripojené spotrebiče (ohrievač vody, sprchové čerpadlo), SELV/PELV do 25 V AC"),
                listOf("2", "0,6 m od okraja zóny 1, do 2,25 m", "IPX4", "svietidlá, ventilátory, vykurovanie; zásuvky nie (len holiaci transformátor)"),
                listOf("mimo zón", "ďalej ako 0,6 m od vane", "podľa vplyvov", "zásuvky chránené chráničom 30 mA"),
            )),
            Bullets(listOf("Všetky obvody v kúpeľni musia byť chránené prúdovým chráničom s IΔn ≤ 30 mA.", "Pri čistení prúdom vody (verejné sprchy) treba krytie aspoň IPX5.",
                "Doplnkové ochranné pospájanie: odpor R ≤ 50 V / Ia (napr. B16: Ia = 80 A → R ≤ 0,625 Ω).")),
            Warning("Rozmery zón over v aktuálnom vydaní normy; pre sprchy bez vaničky platia osobitné pravidlá."),
        ),
    )

    val switches = Doc(
        listOf(
            Table(listOf("Radenie", "Názov", "Použitie", "Zapojenie"), listOf(
                listOf("1", "jednopólový vypínač", "jedno svetlo z jedného miesta", "prerušuje fázu L"),
                listOf("5", "sériový (lustrový) prepínač", "dve skupiny svetiel z jedného miesta", "L na spoločnú svorku, 2 vývody na dve skupiny"),
                listOf("6", "striedavý (schodiskový) prepínač", "jedno svetlo z dvoch miest", "dva prepínače 6 spojené dvoma vodičmi (korešpondenčnými)"),
                listOf("7", "krížový prepínač", "jedno svetlo z troch a viac miest", "vkladá sa medzi dva prepínače 6"),
            )),
            Heading("Schodiskové zapojenie (6 + 6)"),
            Bullets(listOf("L → spoločná svorka prvého prepínača 6.", "Dva korešpondenčné vodiče medzi prepínačmi.", "Spoločná svorka druhého prepínača 6 → svietidlo.", "N a PE idú priamo do svietidla.")),
            Warning("Vypínač musí vždy prerušovať fázový vodič, nie nulák."),
        ),
    )

    val socket = Doc(
        listOf(
            Para("Na Slovensku sa používa zásuvka typu E (s ochranným kolíkom) podľa STN 33 2180."),
            Bullets(listOf("Ochranný kolík PE je hore.", "Pri pohľade spredu: fáza L v ľavej dutinke, nulák N v pravej.", "Napätie L–N 230 V, L–PE 230 V, N–PE takmer 0 V.")),
            Heading("Kontrola zásuvky"),
            Table(listOf("Meranie", "Správne", "Porucha"), listOf(
                listOf("L–N", "≈ 230 V", "0 V: chýba fáza alebo nulák"), listOf("L–PE", "≈ 230 V", "0 V: chýba fáza alebo PE"), listOf("N–PE", "do pár voltov", "230 V: zámena alebo prerušený N"))),
            Warning("Meranie pod napätím smie robiť len osoba s príslušnou odbornou spôsobilosťou."),
        ),
    )

    val safety = Doc(
        listOf(
            Heading("Päť pravidiel bezpečnej práce"),
            Bullets(listOf("1. Vypnúť a odpojiť všetky strany.", "2. Zabezpečiť proti opätovnému zapnutiu.", "3. Overiť beznapäťový stav (dvojpólová skúšačka: over – zmeraj – over).",
                "4. Uzemniť a skratovať.", "5. Zakryť alebo ohradiť susedné živé časti.")),
            Heading("Účinky prúdu na človeka (striedavý 50 Hz, orientačne)"),
            Table(listOf("Prúd", "Účinok"), listOf(listOf("0,5 mA", "prah vnímania"), listOf("10 mA", "prah odpútania – kŕč, človek nepustí vodič"),
                listOf("30 mA", "ťažkosti s dýchaním; preto chránič 30 mA"), listOf("nad 50 mA", "nebezpečenstvo fibrilácie srdcových komôr"))),
            Heading("Prvá pomoc pri úraze elektrickým prúdom"),
            Bullets(listOf("Vypni prúd (istič, zástrčka). Postihnutého sa nedotýkaj, kým je pod napätím.", "Volaj 155 (záchranná služba) alebo 112.",
                "Ak nedýcha: začni resuscitáciu, 30 stlačení a 2 vdychy, pokračuj do príchodu záchranárov.", "Aj keď sa cíti dobre, musí k lekárovi (porucha rytmu môže prísť neskôr).")),
            Heading("Kto smie čo robiť (vyhláška 508/2009 Z. z.)"),
            Table(listOf("Kvalifikácia", "Čo smie"), listOf(
                listOf("§ 20 poučená osoba", "obsluha a jednoduché práce podľa pokynov"),
                listOf("§ 21 elektrotechnik", "práce v rozsahu overenia spôsobilosti; žiaci elektro odborov ho môžu získať v škole"),
                listOf("§ 22 samostatný elektrotechnik", "samostatná činnosť, prax podľa vzdelania"),
                listOf("§ 23 elektrotechnik na riadenie činnosti", "riadi prácu ostatných"),
                listOf("§ 24 revízny technik", "odborné prehliadky a skúšky (revízie)"))),
            Warning("Táto aplikácia je pomôcka na učenie. Nenahrádza normy, návody výrobcov ani odbornú spôsobilosť."),
        ),
    )
}
