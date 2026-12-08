# ⚡ Elektro ťahák — elektronik a elektrikár

Rýchla referencia najpotrebnejších vzorcov, tabuliek a pravidiel. Hodnoty z noriem sú orientačné. Záväzné je vždy platné znenie STN, katalógový list súčiastky a projektová dokumentácia.

**Konvencia značenia:** malé `u, i` = okamžité hodnoty · veľké `U, I` = jednosmerné alebo efektívne (RMS) hodnoty.

---

## 1. Základné veličiny a predpony

| Veličina | Značka | Jednotka | | Veličina | Značka | Jednotka |
|---|---|---|---|---|---|---|
| Napätie | U | V | | Kapacita | C | F |
| Prúd | I | A | | Indukčnosť | L | H |
| Odpor | R | Ω | | Frekvencia | f | Hz |
| Vodivosť | G | S | | Náboj | Q | C (A·s) |
| Činný výkon | P | W | | Magn. tok | Φ | Wb |
| Jalový výkon | Q | var | | Magn. indukcia | B | T |
| Zdanlivý výkon | S | VA | | Energia, práca | W | J (W·s) |

> ⚠ **Pozor na rovnaké značky:** Q je náboj, jalový výkon aj činiteľ akosti. W je energia aj watt. p je prevod transformátora aj piko.

| T | G | M | k | — | m | µ | n | p |
|---|---|---|---|---|---|---|---|---|
| 10¹² | 10⁹ | 10⁶ | 10³ | 10⁰ | 10⁻³ | 10⁻⁶ | 10⁻⁹ | 10⁻¹² |

**Užitočné prevody:**
- 1 kWh = 3,6 MJ
- 1 Ah pri U = U·1 Wh (12 V · 100 Ah = 1,2 kWh)
- T [K] = ϑ [°C] + 273,15
- 1 µF = 1 000 nF = 1 000 000 pF

**Konštanty:** π ≈ 3,1416 · √2 ≈ 1,414 · √3 ≈ 1,732 · ε₀ = 8,854·10⁻¹² F/m · µ₀ = 4π·10⁻⁷ H/m

---

## 2. Ohmov zákon a výkon

| Hľadám | Vzorce |
|---|---|
| **U** | I·R · P/I · √(P·R) |
| **I** | U/R · P/U · √(P/R) |
| **R** | U/I · U²/P · P/I² |
| **P** | U·I · I²·R · U²/R |

- **Práca:** W = P·t = U·I·t
- **Účinnosť:** η = P_výkon / P_príkon · 100 % (vždy < 100 %)
- **Odpor vodiča:** R = ρ·l / S (ρ v Ω·mm²/m, l v m, S v mm²)
  - ρ: Cu ≈ 0,0178 · Al ≈ 0,0285 · Ag ≈ 0,0163
- **Vplyv teploty:** R_ϑ = R₂₀·(1 + α·Δϑ) · α(Cu, Al) ≈ 0,004 1/K
- **Skutočný zdroj:**
  - svorkové napätie U = U₀ − Rᵢ·I
  - skratový prúd I_k = U₀/Rᵢ
  - max. výkon do záťaže pri R_z = Rᵢ (účinnosť je vtedy 50 %)

---

## 3. Riešenie obvodov

**Kirchhoffove zákony**
- **1. KZ (uzol):** ΣI = 0 → súčet prúdov do uzla = súčet prúdov z uzla
- **2. KZ (slučka):** ΣU = 0 → ΣU_zdroj = Σ R·I (so znamienkami podľa zvoleného smeru obehu)

| | Sériovo | Paralelne |
|---|---|---|
| **R** | R = R₁ + R₂ + … | 1/R = 1/R₁ + 1/R₂ + … · pre dva: R₁R₂/(R₁+R₂) |
| **L** (bez väzby) | L = L₁ + L₂ + … | 1/L = 1/L₁ + 1/L₂ + … |
| **C** | 1/C = 1/C₁ + 1/C₂ + … | C = C₁ + C₂ + … |

Spoločná veličina: pri sériovom zapojení je to **prúd**, pri paralelnom **napätie**.

- **Delič napätia (nezaťažený):** U₂ = U · R₂/(R₁ + R₂). Záťaž na výstupe U₂ zníži.
- **Delič prúdu (dve vetvy):** I₁ = I · R₂/(R₁ + R₂)
- **Théveninova náhrada:**
  - U_Th = napätie naprázdno na svorkách
  - R_Th = odpor na svorkách po skratovaní zdrojov napätia a odpojení zdrojov prúdu
- **Wheatstonov mostík v rovnováhe:** R₁/R₂ = R₃/R₄ (prúd mostíkom je nulový)
- **Transfigurácia trojuholník → hviezda:** R_A = R_AB·R_AC / (R_AB + R_BC + R_CA)

---

## 4. Kondenzátor a cievka

| | Kondenzátor | Cievka |
|---|---|---|
| Základný vzťah | Q = C·U | u = L·Δi/Δt |
| Energia | W = ½·C·U² | W = ½·L·I² |
| Geometria | C = ε₀εᵣ·S/d (doskový) | L = µ₀µᵣ·N²·S/l (dlhá cievka) |
| Časová konštanta | τ = R·C | τ = L/R |
| Bráni zmene | napätia | prúdu |

**Prechodový dej (nabíjanie, zopnutie):**
- u_C(t) = U·(1 − e^(−t/τ))
- vybíjanie: u_C(t) = U·e^(−t/τ)
- prúd cievkou: i(t) = (U/R)·(1 − e^(−t/τ))

| t | 1τ | 2τ | 3τ | 4τ | 5τ |
|---|---|---|---|---|---|
| nabitie | 63 % | 86 % | 95 % | 98 % | 99,3 % ≈ ustálené |

---

## 5. Striedavý prúd

**Hodnoty signálu:**
- **U_max** (amplitúda): od nuly po vrchol
- **U_p-p**: od minima po maximum
- **U_RMS** (efektívna hodnota): má rovnaký tepelný účinok ako rovnako veľké jednosmerné napätie

| Pre **sínus** | |
|---|---|
| U_RMS = U_max/√2 ≈ 0,707·U_max | U_max = √2·U_RMS ≈ 1,414·U_RMS |
| U_p-p = 2·U_max ≈ 2,83·U_RMS | U_stred (polvlna) = 0,637·U_max |
| ω = 2πf · f = 1/T | u = U_max·sin(ωt + φ) |

> ⚠ **Vzorce platia len pre sínus.** Pri symetrickom obdĺžniku so striedou 50 % je U_RMS = U_max, pri trojuholníku U_RMS = U_max/√3. Multimeter bez **True RMS** meria nesínusové signály chybne.

**Sieť SR:** 230/400 V, 50 Hz → U_max ≈ 325 V, U_p-p ≈ 650 V, T = 20 ms.

**Reaktancie (ideálne L a C):**
- X_L = 2πf·L — prúd sa za napätím oneskoruje o 90°
- X_C = 1/(2πf·C) — prúd predbieha napätie o 90°

**Impedancia:**
- **Sériové RLC:**
  - Z = √(R² + (X_L − X_C)²)
  - tg φ = (X_L − X_C)/R
  - cos φ = R/Z
  - I = U/Z
- **R a X paralelne:** Z = R·X/√(R² + X²), cos φ = Z/R

**Rezonancia:**
- X_L = X_C → f₀ = 1/(2π·√(L·C))
- činiteľ akosti Q = f₀/B (B = šírka pásma na úrovni 0,707·I_max)
- sériový obvod: Z = R (minimum) · paralelný obvod: Z je maximálna

**Výkony:**
- P = U·I·cos φ [W]
- Q = U·I·sin φ [var]
- S = U·I = √(P² + Q²) [VA]
- účinník cos φ = P/S (platí pre sínus)

**Trojfáza (symetrická záťaž):**

| | Hviezda Y | Trojuholník D |
|---|---|---|
| Napätie | U_s = √3·U_f | U_s = U_f |
| Prúd | I_s = I_f | I_s = √3·I_f |

- výkon: P = √3·U_s·I_s·cos φ
- fázy sú posunuté o 120°

**Transformátor (ideálny):** p = U₁/U₂ = N₁/N₂ = I₂/I₁ · U ≈ 4,44·f·N·Φ_max

---

## 6. Filtre a decibely

- **RC / RL dolný a horný priepust:** f_m = 1/(2πRC) = R/(2πL). Na medznej frekvencii je výstup −3 dB (0,707).
- **Napäťový zisk:** A_dB = 20·log(U₂/U₁)
- **Výkonový zisk:** A_dB = 10·log(P₂/P₁)

| dB (napätie) | +20 | +6 | +3 | 0 | −3 | −6 | −20 | −40 |
|---|---|---|---|---|---|---|---|---|
| pomer | 10× | 2× | 1,41× | 1× | 0,707 | 0,5 | 0,1 | 0,01 |

---

## 7. Značenie súčiastok

### Farebný kód rezistorov (IEC 60062)

| Farba | Číslica | Násobok | Tolerancia |
|---|---|---|---|
| čierna | 0 | ×1 | — |
| hnedá | 1 | ×10 | ±1 % |
| červená | 2 | ×100 | ±2 % |
| oranžová | 3 | ×1 k | ±0,05 % |
| žltá | 4 | ×10 k | ±0,02 % |
| zelená | 5 | ×100 k | ±0,5 % |
| modrá | 6 | ×1 M | ±0,25 % |
| fialová | 7 | ×10 M | ±0,1 % |
| sivá | 8 | ×100 M | ±0,01 % (staršie tabuľky: ±0,05 %) |
| biela | 9 | ×1 G | — |
| zlatá | — | ×0,1 | ±5 % |
| strieborná | — | ×0,01 | ±10 % |
| bez pásu | — | — | ±20 % |

- **4 pásy:** číslica · číslica · násobok · tolerancia. Príklad: žltá-fialová-červená-zlatá = 47·10² = **4,7 kΩ ±5 %**.
- **5 pásov:** tri číslice · násobok · tolerancia.
- **6 pásov:** ako 5 pásov + teplotný koeficient.
- Tolerančný pás býva odsadený. Ak si nie si istý, zmeraj ohmmetrom.

**Rady hodnôt:**
- **E12** (±10 %): 1,0 · 1,2 · 1,5 · 1,8 · 2,2 · 2,7 · 3,3 · 3,9 · 4,7 · 5,6 · 6,8 · 8,2
- **E24** (±5 %): navyše 1,1 · 1,3 · 1,6 · 2,0 · 2,4 · 3,0 · 3,6 · 4,3 · 5,1 · 6,2 · 7,5 · 9,1

### SMD a číselné kódy

| Súčiastka | Kód | Význam |
|---|---|---|
| Rezistor | 473 | 47·10³ = 47 kΩ |
| Rezistor | 4702 | 470·10² = 47,0 kΩ |
| Rezistor | 4R7 · R10 | R = desatinná čiarka → 4,7 Ω · 0,1 Ω |
| Rezistor | 000 | 0 Ω (prepojka) |
| Rezistor EIA-96 | 01C | 01 = 100, C = ×100 → 10 kΩ. Písmeno R tu znamená ×0,01, nie čiarku. |
| Kondenzátor (pF) | 104 · 106 | 100 nF · 10 µF |
| Kondenzátor – písmeno tolerancie | J · K · M | ±5 % · ±10 % · ±20 % |
| Cievka (µH) | 101 · 4R7 · 47N | 100 µH · 4,7 µH · 47 nH |

**Polarita:**
- **tantal:** pás = **+**
- **hliníkový elektrolyt:** pás = **−**
- **LED (THT):** dlhšia nožička = **anóda (+)**, plochá strana puzdra = **katóda (−)**. Pri SMD LED je značenie katódy rôzne podľa výrobcu, over v datasheete.

---

## 8. Polovodiče

**Diódy:**
- vedú v priepustnom smere (+ na anóde **A**, − na katóde **K**)
- úbytok: Si ≈ 0,6–0,7 V · Schottky ≈ 0,2–0,45 V · Ge ≈ 0,3 V
- **Zenerova dióda:** pracuje v závernom smere pri U_Z → stabilizácia napätia

| LED (≈ 20 mA) | červená | žltá | zelená | modrá / biela |
|---|---|---|---|---|
| U_F | 1,8–2,1 V | 2,0–2,2 V | 2,0–3,2 V | 2,8–3,4 V |

- **Predradný rezistor LED:** R = (U_zdroj − U_F)/I_F. Príklad: (5 − 2) V / 0,02 A = 150 Ω.
- **Zenerov stabilizátor:** R = (U_vst,min − U_Z)/(I_záťaž,max + I_Z,min)

**Bipolárny tranzistor (NPN):**
- otvára sa pri U_BE ≈ 0,6–0,7 V
- I_E = I_C + I_B
- I_C = β·I_B (platí len v aktívnom režime)

**Tranzistor ako spínač:**
- I_B ≥ (2–5)·I_C/β (presýtenie)
- R_B = (U_riadenia − 0,7 V)/I_B
- induktívnu záťaž (relé) premosti **nulovou diódou** v závernom smere

**MOSFET (N-kanál):**
- riadený napätím U_GS
- pri U_th (prahovom napätí) tečú len mikroampéry
- úplné zopnutie: U_GS podľa datasheetu (typicky 10 V, pri „logic-level“ typoch 4,5 V)
- straty pri vedení: P = I_D²·R_DS(on)
- hradlo má kapacitu → pri spínaní tečie nabíjací prúd

---

## 9. Napájacie zdroje

- **Usmerňovače:** jednocestný · dvojcestný · Graetzov mostík (4 diódy). Úbytok na mostíku ≈ 2 × 0,7 V.
- **Napätie za mostíkom s kondenzátorom (naprázdno):** U_DC ≈ √2·U_RMS − 1,4 V
- **Zvlnenie (dvojcestný, 50 Hz):** ΔU ≈ I/(2·f·C) = I/(100·C)
- **Lineárne stabilizátory:**
  - **78xx** (7805 = +5 V, 7812 = +12 V) a 79xx (záporné)
  - potrebné U_vst ≥ U_výst + ≈ 2–3 V
  - strata P = (U_vst − U_výst)·I → chladenie
  - k vstupu a výstupu kondenzátory (≈ 330 nF / 100 nF), keramické blízko vývodov
- **LM317:** U_výst = 1,25 V·(1 + R₂/R₁), typicky R₁ = 240 Ω

---

## 10. Operačný zosilňovač (ideálny)

| Zapojenie | Zisk / funkcia |
|---|---|
| Invertujúci | A = −R₂/R₁ |
| Neinvertujúci | A = 1 + R₂/R₁ |
| Sledovač napätia | A = 1 (impedančný oddeľovač) |
| Komparátor | výstup prepína podľa U₊ > U₋ |
| Sčítací (invertujúci) | U_výst = −R_f·(U₁/R₁ + U₂/R₂ + …) |

Výstup nemôže prekročiť napájacie napätie. Pri jednom zdroji používaj „rail-to-rail“ typy.

---

## 11. Meranie

**Zapojenie meracích prístrojov:**
- **voltmeter:** paralelne
- **ampérmeter:** sériovo. Nikdy ho nepripájaj paralelne k zdroju, je to skrat.
- **ohmmeter:** len na **odpojenom** obvode bez napätia

**Rozšírenie rozsahu (n = koľkokrát):**
- bočník ampérmetra: R_b = R_A/(n − 1)
- predradník voltmetra: R_p = R_V·(n − 1)

**Chyby merania:**
- absolútna chyba Δ = X_namerané − X_skutočné
- relatívna chyba δ = Δ/X · 100 %
- **analógový prístroj:** trieda presnosti TP → Δ_max = TP·rozsah/100
- **digitálny prístroj:** ±(x % z údaja + n digitov)

**Osciloskop:**
- **sonda:** útlm 1× / 10× nastav aj v prístroji; krokosvorka na GND obvodu
- **pozor:** zem osciloskopu je spojená s PE siete. Na sieťových obvodoch meraj len diferenciálnou sondou alebo cez oddeľovací transformátor.
- **nastavenie:** V/div → signál na väčšinu obrazovky · s/div → 2–3 periódy · Trigger pre stabilný obraz · väzba DC/AC
- **odčítanie:** U = počet dielikov × V/div · T = počet dielikov × s/div
- **RMS:** Measure → Source → Type → RMS

---

## 12. Elektroinštalácia (orientačne)

> Záväzné sú STN 33 2000 (HD 60364), STN EN 60445, projekt a výrobca. Návrh prierezu podľa spôsobu uloženia, súbehu a teploty patrí do projektu.

**Farby vodičov (STN EN 60445):**

| Vodič | Farba |
|---|---|
| L1 · L2 · L3 | hnedá · čierna · sivá |
| N (stredný) | modrá |
| PE (ochranný) | zeleno-žltá |
| PEN | zeleno-žltá + modré označenie na koncoch (alebo naopak) |

**Bežná prax v domovej inštalácii (Cu):**

| Obvod | Prierez | Istenie |
|---|---|---|
| Svetelný | 1,5 mm² | B10 |
| Zásuvkový | 2,5 mm² | B16 + prúdový chránič 30 mA |
| Sporák / varná doska 3f | 2,5–4 mm² | 3× B16 – B20 (podľa výrobcu) |

**Charakteristiky ističov (rýchle vypnutie pri násobku I_n):**
- **B:** 3–5× I_n
- **C:** 5–10× I_n
- **D:** 10–20× I_n

**Úbytok napätia:**
- 1f: ΔU = 2·l·I·ρ/S
- 3f: ΔU = √3·l·I·ρ/S·cos φ
- odporúčané ΔU ≤ 3–5 % (podľa typu obvodu)

**Ochrana pred úrazom:**
- **siete:** TN-S, TN-C-S (najčastejšie), TT, IT
- **prúdový chránič:** I_Δn = 30 mA na doplnkovú ochranu zásuviek a kúpeľní
- **vypínací čas v TN 230 V:**
  - koncové obvody: ≤ 0,4 s
  - rozvodné obvody: ≤ 5 s
- **podmienka samočinného odpojenia:** Z_s·I_a ≤ U₀ (I_a = vypínací prúd ističa, napr. 5·I_n pri B)
- **malé napätie ELV:** AC ≤ 50 V, DC ≤ 120 V bez zvlnenia. Samo nie je ochranou, ochranu poskytuje SELV/PELV.

**Revízie — izolačný odpor (STN 33 2000-6):**

| Obvod | Skúšobné napätie DC | Min. R_iz |
|---|---|---|
| SELV, PELV | 250 V | ≥ 0,5 MΩ |
| do 500 V (vrátane 230/400 V) | 500 V | ≥ 1 MΩ |
| nad 500 V | 1000 V | ≥ 1 MΩ |

Ostatné revízne merania: spojitosť ochranných vodičov, impedancia slučky, funkcia a vypínací čas prúdového chrániča, sled fáz.

**Stupeň krytia IP (IP XY):**
- **X = ochrana pred cudzími telesami:**
  - 2: prst (12,5 mm)
  - 4: drôt (1 mm)
  - 5: prach – obmedzene
  - 6: prachotesné
- **Y = ochrana pred vodou:**
  - 1: kvapky
  - 4: striekajúca voda
  - 5: prúd vody
  - 7: krátke ponorenie
  - 8: trvalé ponorenie
- **Kúpeľne (orientačne):** zóna 0 ≥ IPX7, zóna 1 ≥ IPX4 (IPX5 pri čistení prúdom vody), zóna 2 ≥ IPX4

**Triedy ochrany spotrebičov:**
- **I:** ochranný vodič PE
- **II:** dvojitá alebo zosilnená izolácia ⧈, bez PE
- **III:** napájanie SELV

---

## 13. Bezpečnosť práce

**5 pravidiel pred prácou na zariadení:**
1. **Vypnúť** a odpojiť zo všetkých strán
2. **Zabezpečiť** proti opätovnému zapnutiu (zámok, tabuľka)
3. **Overiť** neprítomnosť napätia (skúšačku najprv over na známom zdroji)
4. **Uzemniť a skratovať** (pri VN a tam, kde to predpis vyžaduje)
5. **Zakryť alebo oddeliť** susedné živé časti

**Účinky prúdu 50 Hz na človeka (orientačne):**

| Prúd | Účinok |
|---|---|
| ≈ 0,5 mA | prah vnímania |
| ≈ 10 mA | prah odpútania (kŕč svalov) |
| ≈ 30 mA | dýchacie ťažkosti → preto chránič 30 mA |
| ≥ 50 mA | riziko fibrilácie komôr |

**Ďalšie zásady:**
- Kondenzátory vo zdrojoch a meničoch môžu držať napätie aj po vypnutí. **Vybi ich a zmeraj.**
- Na prácu na elektrických zariadeniach treba odbornú spôsobilosť podľa platného predpisu (v SR vyhláška MPSVR SR č. 508/2009 Z. z. v znení neskorších predpisov).

---

*Ťahák je pomôcka, nie náhrada noriem a dokumentácie. Pri pochybnostiach rozhoduje datasheet, projekt a platná STN.*
