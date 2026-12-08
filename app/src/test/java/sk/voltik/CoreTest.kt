package sk.voltik

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import sk.voltik.calc.Basics
import sk.voltik.calc.Calculator
import sk.voltik.calc.Codes
import sk.voltik.calc.Installations
import sk.voltik.calc.Values
import sk.voltik.content.Diagnostics
import sk.voltik.content.Markdown
import sk.voltik.content.Next
import sk.voltik.content.Quiz
import sk.voltik.core.ESeries
import sk.voltik.core.Num
import java.io.File

class NumTest {
    @Test fun parsesSlovakNumbersAndPrefixes() {
        assertEquals(4.7, Num.parse("4,7")!!, 1e-12)
        assertEquals(4700.0, Num.parse("4k7")!!, 1e-9)
        assertEquals(4700.0, Num.parse("4,7k")!!, 1e-9)
        assertEquals(1e-7, Num.parse("100n")!!, 1e-18)
        assertEquals(2.2e6, Num.parse("2,2 M")!!, 1e-6)
        assertEquals(0.0022, Num.parse("2.2m")!!, 1e-12)
        assertEquals(1000.0, Num.parse("1e3")!!, 1e-9)
        assertEquals(12.0, Num.parse("12 V", "V")!!, 1e-12)
        assertNull(Num.parse("abc"))
        assertNull(Num.parse("4,7k7"))
        assertNull(Num.parse(""))
    }

    @Test fun formatsWithPrefixAndComma() {
        assertEquals("4,7 kΩ", Num.eng(4700.0, "Ω"))
        assertEquals("2,553 mA", Num.eng(12 / 4700.0, "A"))
        assertEquals("1 MΩ", Num.eng(999_999.9, "Ω"))
        assertEquals("100 nF", Num.eng(1e-7, "F"))
        assertEquals("0 V", Num.eng(0.0, "V"))
        assertEquals("−5 V", Num.eng(-5.0, "V"))
        assertEquals("0,000123", Num.plain(0.000123))
    }

    @Test fun eSeriesMatchesStandard() {
        assertEquals(listOf(1.0, 1.5, 2.2, 3.3, 4.7, 6.8), ESeries.values("E6"))
        assertEquals(24, ESeries.values("E24").size)
        val e48 = listOf(1.00, 1.05, 1.10, 1.15, 1.21, 1.27, 1.33, 1.40, 1.47, 1.54, 1.62, 1.69, 1.78, 1.87, 1.96, 2.05, 2.15, 2.26, 2.37, 2.49,
            2.61, 2.74, 2.87, 3.01, 3.16, 3.32, 3.48, 3.65, 3.83, 4.02, 4.22, 4.42, 4.64, 4.87, 5.11, 5.36, 5.62, 5.90, 6.19, 6.49, 6.81, 7.15,
            7.50, 7.87, 8.25, 8.66, 9.09, 9.53)
        assertEquals(e48, ESeries.values("E48"))
        assertEquals(9.20, ESeries.values("E192")[185], 0.0)
        assertEquals(5100.0, ESeries.nearest(5000.0, "E24"), 1e-9)
        assertEquals(10.0, ESeries.nearest(9.8, "E24"), 1e-9)
        assertEquals(0.47, ESeries.nearest(0.46, "E12"), 1e-12)
    }
}

class CalculatorTest {
    private fun run(c: Calculator, mode: Int = 0, vararg v: Pair<String, Double?>, texts: Map<String, String> = emptyMap()) =
        c.modes[mode].solve(Values(v.toMap(), texts))

    private fun out(r: sk.voltik.calc.Result, label: String) = r.outputs.first { it.label.startsWith(label) }.value

    @Test fun electronicsKnownValues() {
        val e = sk.voltik.calc.Electronics
        assertEquals("0,3 mm (11,8 mil)", out(run(e.pcbTrace, 0, "I" to 1.0, "dT" to 10.0, "cu" to 1.0, "vr" to 0.0, "len" to null), "Min. šírka"))
        assertEquals(138.505, e.rtd(100.0, 100.0), 0.001)
        assertEquals(-50.0, e.rtdTemp(e.rtd(-50.0, 100.0), 100.0), 0.001)
        assertEquals(1.607e-6, e.airCoil(10.0, 20.0, 20.0), 0.001e-6)
        val led = run(e.led, 0, "U" to 12.0, "UF" to null, "IF" to 0.02, "farba" to 0.0, "n" to 1.0)
        assertEquals("500 Ω", out(led, "Odpor R")); assertEquals("510 Ω", out(led, "Rezistor z radu"))
        assertEquals("6,87 Hz", out(run(e.ne555, 0, "R1" to 1000.0, "R2" to 10_000.0, "C" to 10e-6), "Frekvencia"))
        assertEquals("15,92 kHz", out(run(e.filters, 0, "R" to 1000.0, "C" to 10e-9, "f" to null), "Medzná"))
        assertEquals("512", out(run(e.adc, 0, "n" to 10.0, "lo" to 0.0, "hi" to 5.0, "U" to 2.5), "Digitálna"))
        assertEquals("11,77 V", out(run(e.lm317, 0, "R1" to 240.0, "R2" to 2000.0), "Výstupné"))
        assertEquals("325,3 V", out(run(e.rms, 0, "w" to 0.0, "g" to 1.0, "U" to 230.0), "Amplitúda"))
        assertEquals("6,021 dB", out(run(e.decibels, 0, "U1" to 1.0, "U2" to 2.0), "Zosilnenie"))
    }

    @Test fun ohmFromAnyTwo() {
        val r = run(Basics.ohm, 0, "U" to 12.0, "R" to 4700.0, "I" to null, "P" to null)
        assertEquals("2,553 mA", out(r, "Prúd"))
        val r2 = run(Basics.ohm, 0, "P" to 100.0, "R" to 4.0, "U" to null, "I" to null)
        assertEquals("20 V", out(r2, "Napätie")); assertEquals("5 A", out(r2, "Prúd"))
    }

    @Test fun resistorsAndCapacitors() {
        assertEquals("150 Ω", out(run(Basics.resistors, 0, "x1" to 100.0, "x2" to 50.0), "Výsledná"))
        assertEquals("50 Ω", out(run(Basics.resistors, 1, "x1" to 100.0, "x2" to 100.0), "Výsledná"))
        assertEquals("200 nF", out(run(Basics.capacitors, 1, "x1" to 100e-9, "x2" to 100e-9), "Výsledná"))
        assertEquals("50 nF", out(run(Basics.capacitors, 0, "x1" to 100e-9, "x2" to 100e-9), "Výsledná"))
        assertEquals("1 kΩ (chyba 0 %)", out(run(Basics.resistors, 2, "T" to 1000.0, "s" to 2.0), "Jeden"))
    }

    @Test fun dividerAndBridgeAndStarDelta() {
        assertEquals("6 V", out(run(Basics.divider, 0, "U" to 12.0, "R1" to 1000.0, "R2" to 1000.0, "RL" to null), "Výstupné"))
        assertEquals("4,8 V", out(run(Basics.divider, 0, "U" to 12.0, "R1" to 1000.0, "R2" to 2000.0, "RL" to 1000.0), "Výstupné"))
        assertEquals("200 Ω", out(run(Basics.bridge, 0, "R1" to 100.0, "R2" to 200.0, "R3" to 100.0), "Neznámy"))
        assertEquals("10 Ω", out(run(Basics.starDelta, 0, "a" to 30.0, "b" to 30.0, "c" to 30.0), "R1"))
        assertEquals("90 Ω", out(run(Basics.starDelta, 1, "a" to 30.0, "b" to 30.0, "c" to 30.0), "R12"))
    }

    @Test fun wireResistance() {
        // R = 0,0178 · 25 / 2,5 = 0,178 Ω (otázka 12 z revízneho kvízu)
        assertEquals("178 mΩ", out(run(Basics.wireResistance, 0, "m" to 0.0, "l" to 25.0, "S" to 2.5, "t" to 20.0), "Odpor pri 20"))
    }

    @Test fun installations() {
        assertEquals("10 A", out(run(Installations.breakerFromPower, 0, "sys" to 0.0, "P" to 2300.0, "cos" to 1.0), "Prúd"))
        assertEquals("10,39 A", out(run(Installations.breakerFromPower, 0, "sys" to 1.0, "P" to 7200.0, "cos" to 1.0), "Prúd"))
        assertEquals("2,5 mm²", out(run(Installations.crossSection, 0, "I" to 20.0, "met" to 4.0, "n" to 0.0, "t" to 30.0), "Najmenší"))
        assertEquals("80 A", out(run(Installations.breakerTrip, 0, "In" to 16.0, "ch" to 0.0), "Istý"))
        assertEquals("1,15 Ω", out(run(Installations.breakerTrip, 0, "In" to 20.0, "ch" to 1.0), "Najväčšia"))
        assertEquals("0 A", out(run(Installations.neutralCurrent, 0, "a" to 10.0, "b" to 10.0, "c" to 10.0), "Prúd"))
        assertEquals("10 A", out(run(Installations.neutralCurrent, 0, "a" to 10.0, "b" to 0.0, "c" to 0.0), "Prúd"))
        val drop = run(Installations.voltageDrop, 0, "sys" to 0.0, "m" to 0.0, "I" to 16.0, "l" to 20.0, "S" to 2.5, "cos" to 1.0)
        assertEquals("5,76 V", out(drop, "Úbytok ΔU")); assertTrue(drop.ok!!)
        assertEquals("0,2 s", out(run(Installations.tripTime, 0, "s" to 1.0, "u" to 1.0, "o" to 0.0), "Najdlhší"))
        assertEquals("1500 min⁻¹", out(run(Installations.torque, 1, "f" to 50.0, "p" to 2.0, "n" to null), "Synchrónne"))
        assertTrue(!run(Installations.protectionCheck, 0, "IB" to 20.0, "In" to 25.0, "Iz" to 24.0).ok!!)
    }

    @Test fun codes() {
        assertEquals(10_000.0, Codes.smdResistor("103")!!, 1e-9)
        assertEquals(10_000.0, Codes.smdResistor("1002")!!, 1e-9)
        assertEquals(4.7, Codes.smdResistor("4R7")!!, 1e-12)
        assertEquals(0.47, Codes.smdResistor("R47")!!, 1e-12)
        assertEquals(10_000.0, Codes.smdResistor("01C")!!, 1e-6)
        assertEquals(0.0, Codes.smdResistor("000")!!, 0.0)
        assertNull(Codes.smdResistor("XYZ"))
        assertEquals(1e-7, Codes.capacitor("104K")!!.first, 1e-18)
        assertEquals("±10 %", Codes.capacitor("104K")!!.second)
        assertEquals(47e-12, Codes.capacitor("47")!!.first, 1e-20)
        assertEquals(4.7e-9, Codes.capacitor("4n7")!!.first, 1e-18)
        assertEquals(1e-7, Codes.capacitor("0,1")!!.first, 1e-18)
        // hnedá, čierna, červená, zlatá = 1 kΩ ±5 %
        val r = run(Codes.resistorColors, 0, "d1" to 1.0, "d2" to 0.0, "m" to 2.0, "t" to 6.0)
        assertEquals("1 kΩ", out(r, "Hodnota")); assertEquals("±5 %", out(r, "Tolerancia"))
        assertEquals("žltá – fialová – červená", out(run(Codes.resistorColors, 3, "R" to 4700.0, "b" to 0.0), "Farby"))
        assertEquals("hnedá – čierna – zlatá", out(run(Codes.resistorColors, 3, "R" to 1.0, "b" to 0.0), "Farby"))
        assertEquals("IP44", out(run(Codes.ip, 0, "a" to 5.0, "b" to 5.0), "Kód"))
    }
}

class ContentTest {
    @Test fun mapsReferenceExistingSteps() {
        (Diagnostics.components + Diagnostics.installation).forEach { m ->
            m.steps.flatMap { listOf(it.yes, it.no) }.filterIsInstance<Next.Step>().forEach { assertTrue(m.id, it.index in m.steps.indices) }
        }
    }

    @Test fun quizAnswersAreValid() {
        Quiz.all.forEach { set -> set.questions.forEach { assertTrue(it.text, it.options.size == 4 && it.correct in 0..3) } }
        assertEquals(44, Quiz.all.sumOf { it.questions.size })
    }

    @Test fun schematicTilesPointToFieldsOrOutputs() {
        val src = File("src/main/java/sk/voltik/calc/Basics.kt").readText() + File("src/main/java/sk/voltik/calc/Electronics.kt").readText()
        (sk.voltik.calc.Basics.all + sk.voltik.calc.Electronics.electronics).flatMap { it.modes }.forEach { m ->
            m.schematic?.tiles?.forEach { t ->
                assertTrue("${m.label}: ${t.id}", m.fields.any { it.id == t.id } || src.contains("\"${t.id}\")"))
            }
        }
    }

    @Test fun tahakHasChapters() {
        val md = File("src/main/assets/tahak.md").readText()
        val chapters = Markdown.chapters(md)
        assertEquals(13, chapters.size)
        assertTrue(chapters.all { it.second.blocks.isNotEmpty() })
    }
}
