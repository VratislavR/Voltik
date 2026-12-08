package sk.voltik.content

/** Diagnostické mapy ÁNO/NIE z e-bookov Elektronika v mapách a Elektroinštalácia bez tajomstiev. */
sealed interface Next {
    data class Step(val index: Int) : Next
    data class Verdict(val kind: Kind, val text: String) : Next
}

enum class Kind { GOOD, BAD, MORE, FOUND }

data class DiagStep(val question: String, val detail: String = "", val yes: Next, val no: Next)

data class DiagMap(
    val id: String,
    val title: String,
    val subtitle: String,
    val instrument: String,
    val before: String,
    val steps: List<DiagStep>,
    val good: String,
    val bad: String,
    val tip: String,
    val warning: String,
)

private fun go(step: Int) = Next.Step(step - 1)
private fun good(t: String) = Next.Verdict(Kind.GOOD, t)
private fun bad(t: String) = Next.Verdict(Kind.BAD, t)
private fun more(t: String) = Next.Verdict(Kind.MORE, t)
private fun found(t: String) = Next.Verdict(Kind.FOUND, t)

object Diagnostics {
    val resistor = DiagMap(
        "diag-rezistor", "Rezistor (pevný, s vývodmi)", "Farebný kód, tolerancia a meranie ohmmetrom",
        "Ohmmeter, rozsah nad očakávanou hodnotou",
        "Bez napätia. V zapojení meraj len orientačne: paralelné cesty ukážu menej. Presne len s jedným vyspájkovaným vývodom.",
        listOf(
            DiagStep("Prečítaj farebný kód. Sedí so schémou?", "4 pásiky: 2 číslice + násobiteľ, 5 pásikov: 3 číslice.", go(2), go(2)),
            DiagStep("Je nameraná hodnota v tolerancii?", "Pri hodnotách pod 10 Ω skratuj hroty a ich odpor odpočítaj.", good("Rezistor je v poriadku."), go(3)),
            DiagStep("Ukazuje OL (nekonečno)?", yes = bad("Rezistor je prerušený, vymeň ho."), no = go(4)),
            DiagStep("Je hodnota vyššia než menovitá?", yes = bad("Starnutie alebo prehriatie, vymeň ho."),
                no = more("Nižšia hodnota: paralelná cesta v obvode. Vyspájkuj jeden vývod a meraj znova.")),
        ),
        "Hodnota v tolerancii (±1 % alebo ±5 %), telo bez sfarbenia, prasklín a pľuzgierov.",
        "OL, hodnota mimo tolerancie, očernené alebo popraskané telo, odpadnutý lak.",
        "Nad 100 kΩ nedrž prsty na oboch hrotoch: meriaš aj svoj odpor a hodnota vyjde nižšia. Zhorený rezistor býva len následok, nájdi skrat za ním.",
        "Nikdy nemeraj odpor v zapojení pod napätím.",
    )

    val diode = DiagMap(
        "diag-dioda", "Usmerňovacia dióda", "1N400x, 1N540x a podobné: diódový test v oboch smeroch",
        "Multimeter, diódový test (symbol diódy)",
        "Bez napätia, vybité kondenzátory. V zapojení môže paralelná cesta skresliť čítanie: pri pochybnosti vyspájkuj jeden vývod.",
        listOf(
            DiagStep("Červený hrot na anódu, čierny na katódu (prúžok). Ukáže 0,5 až 0,7 V?", yes = go(2),
                no = bad("OL = prerušená, pod 0,2 V = skrat.")),
            DiagStep("Prehoď hroty. Ukáže OL (záverný smer)?", yes = go(3), no = bad("Vedie späť: prieraz alebo zvod.")),
            DiagStep("Meral si v zapojení? Ukáže vyspájkovaná to isté?", yes = good("Dióda je dobrá."),
                no = more("Čítanie skresľovalo okolie, meraj vyspájkovanú.")),
        ),
        "Priepustne 0,5 až 0,7 V (veľké diódy skôr 0,4 až 0,5 V), záverne OL, telo bez prasklín.",
        "Skrat (pípa oboma smermi), OL oboma smermi alebo vodivosť v zábernom smere.",
        "Diódy 1N4001 až 1N4007 sa líšia len záverným napätím (50 až 1 000 V): ako náhradu vezmi vždy 1N4007.",
        "Skratovaná dióda v usmerňovači spáli poistku. Po výmene hľadaj, prečo skratovala.",
    )

    val breakerTrips = DiagMap(
        "diag-istic", "Vypadáva istič", "Okamžité vypnutie ukazuje na skrat, vypnutie po čase na preťaženie.",
        "Postupné zapínanie spotrebičov a pozornosť. Merania izolácie robí elektrikár.",
        "Pred zásahom vypni istič okruhu. Istič nezapínaj opakovane na skrat.",
        listOf(
            DiagStep("Vypne istič hneď pri zapnutí, bez oneskorenia?", "Okamžité vypnutie = elektromagnetická spúšť.", go(2), go(4)),
            DiagStep("Odpoj všetky spotrebiče okruhu. Vypne istič stále hneď?", yes = found("Skrat v rozvode."), no = go(3)),
            DiagStep("Pripájaj spotrebiče po jednom. Vypne pri konkrétnom spotrebiči?", yes = found("Skrat v spotrebiči."), no = found("Zapínací prúd.")),
            DiagStep("Vypína po minútach, keď bežia výkonné spotrebiče naraz?", "Typicky kanvica, rúra, ohrievač.", found("Preťaženie okruhu."), go(5)),
            DiagStep("Je istič alebo okolie teplé, cítiť pach spáleniny?", "Skontroluj pohľadom aj dotykom krytu.", found("Zlý spoj alebo chybný istič."),
                more("Sleduj a zapisuj, kedy istič vypadáva.")),
        ),
        "Istič drží pri bežnej prevádzke. Vypne len pri skutočnom preťažení alebo skrate.",
        "Vypína bez záťaže, je horúci alebo vypína pri prúde, ktorý by mal držať. Riešenie patrí elektrikárovi.",
        "Pri zapínacom prúde (veľa LED zdrojov, motor) môže pomôcť istič charakteristiky C. Navrhne to elektrikár, nie väčší menovitý prúd.",
        "Istič nikdy nevymieňaj za väčší. Kábel by ostal bez ochrany pred prehriatím.",
    )

    val rcdTrips = DiagMap(
        "diag-chranic", "Vypadáva prúdový chránič", "Časť prúdu uniká mimo vodičov L a N. Hľadáš, kde: okruh, spotrebič alebo rozvod.",
        "Postupné zapínanie ističov a spotrebičov. Izolačný odpor zmeria elektrikár.",
        "Chránič nezapínaj opakovane na silu. Keď vypína, chráni ťa.",
        listOf(
            DiagStep("Vytiahni spotrebiče zo zásuviek a vypni ističe za chráničom. Dá sa chránič zapnúť a drží?", yes = go(2),
                no = found("Chybný chránič alebo spoj N–PE.")),
            DiagStep("Zapínaj ističe po jednom. Vypadne chránič pri niektorom?", yes = go(3), no = go(4)),
            DiagStep("V tomto okruhu nechaj všetko odpojené. Vypadne aj bez spotrebičov?", yes = found("Porucha rozvodu."), no = go(4)),
            DiagStep("Pripájaj spotrebiče po jednom. Vypadne pri konkrétnom spotrebiči?", yes = found("Chybný spotrebič."), no = go(5)),
            DiagStep("Všetko zapnuté, chránič drží. Vypadával len pri daždi, v noci alebo pri súbehu spotrebičov?",
                yes = found("Vlhkosť alebo súčet zvodových prúdov."), no = good("Porucha pominula.")),
        ),
        "Chránič sa zapne a drží. Po stlačení tlačidla T okamžite vypne.",
        "Vypína aj bez pripojených okruhov, alebo po stlačení T nevypne. Výmenu a meranie zver elektrikárovi.",
        "Jednopólový istič odpojí len fázu. Ak sa v okruhu dotýka N a PE, chránič vypadne aj pri vypnutom ističi. Spotrebiče s vodou a ohrevom skúšaj ako prvé.",
        "Chránič nikdy nepremosťuj ani nenahrádzaj ističom. Stratíš ochranu pred úrazom.",
    )

    val socketDead = DiagMap(
        "diag-zasuvka", "Nefunguje zásuvka alebo svetlo", "Od rozvodnice k svorke, krok za krokom.",
        "Overený spotrebič, dvojpólová skúšačka. Kroky 3 až 5 sú meranie pod napätím.",
        "Meranie pod napätím robí len odborne spôsobilá osoba s vhodnými pomôckami.",
        listOf(
            DiagStep("Sú istič aj chránič okruhu zapnuté? Pozri rozvodnicu.", yes = go(2), no = more("Zapni ich. Ak vypadávajú, pokračuj mapou Vypadáva istič alebo Vypadáva chránič.")),
            DiagStep("Zapoj iný, overený spotrebič. Funguje?", yes = found("Chybný spotrebič."), no = go(3)),
            DiagStep("Zmeraj napätie L–N v zásuvke. Je tam približne 230 V?", yes = found("Zlý kontakt dutiniek."), no = go(4)),
            DiagStep("Zmeraj napätie L–PE. Je tam približne 230 V?", yes = found("Prerušený nulový vodič N."), no = go(5)),
            DiagStep("Fungujú ostatné zásuvky okruhu? Skontroluj aj tie v susednej miestnosti.", yes = found("Uvoľnený spoj v krabici."), no = found("Prerušené vedenie.")),
        ),
        "L–N aj L–PE približne 230 V, N–PE takmer 0 V. Spotrebič funguje.",
        "Chýba fáza, chýba nulák alebo je napätie na PE. Prerušený N môže byť nebezpečný, volaj elektrikára.",
        "Ak nefunguje svetlo, najprv vymeň zdroj svetla za overený. Až potom hľadaj chybu vo vypínači a v rozvode.",
        "Napätie medzi N a PE alebo na kovovom kryte je vážna porucha. Okruh vypni a nepoužívaj.",
    )

    val components = listOf(resistor, diode)
    val installation = listOf(breakerTrips, rcdTrips, socketDead)
}
