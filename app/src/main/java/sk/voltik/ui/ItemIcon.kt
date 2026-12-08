package sk.voltik.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.BatteryStd
import androidx.compose.material.icons.filled.Cable
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.ChangeHistory
import androidx.compose.material.icons.filled.DeveloperBoard
import androidx.compose.material.icons.filled.DeviceThermostat
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.EnergySavingsLeaf
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material.icons.filled.Euro
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PrecisionManufacturing
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RotateRight
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import sk.voltik.Item
import sk.voltik.calc.Part
import sk.voltik.calc.Schematic
import sk.voltik.calc.Symbol

/** Kalkulačky so súčiastkou majú jej schematickú značku, ostatné ikonu podľa témy. */
private val symbols = mapOf(
    "rezistory" to Symbol.RESISTOR, "pomer" to Symbol.RESISTOR, "delic" to Symbol.RESISTOR, "delic-prudu" to Symbol.RESISTOR,
    "mostik" to Symbol.RESISTOR, "y-delta" to Symbol.RESISTOR, "odpor-vodica" to Symbol.RESISTOR, "smd" to Symbol.RESISTOR,
    "kondenzatory" to Symbol.CAPACITOR, "nabijanie-kondenzatora" to Symbol.CAPACITOR, "kody-kondenzatorov" to Symbol.CAPACITOR,
    "cievky" to Symbol.INDUCTOR, "vzduchova-cievka" to Symbol.INDUCTOR, "kody-cievok" to Symbol.INDUCTOR,
    "zdroj" to Symbol.SOURCE, "led-rezistor" to Symbol.LED,
)

private val icons = mapOf(
    "ohm" to Icons.Filled.ElectricBolt, "energia" to Icons.Filled.EnergySavingsLeaf, "reaktancia" to Icons.Filled.GraphicEq,
    "filtre" to Icons.Filled.FilterAlt, "operacny-zosilnovac" to Icons.Filled.ChangeHistory, "lm317" to Icons.Filled.Tune,
    "ne555" to Icons.Filled.Timer, "chladic" to Icons.Filled.Thermostat, "zivotnost-baterie" to Icons.Filled.BatteryStd,
    "sirka-cesty-dps" to Icons.Filled.DeveloperBoard, "frekvencia" to Icons.Filled.Waves, "adc" to Icons.Filled.ShowChart,
    "decibely" to Icons.Filled.Equalizer, "pt100" to Icons.Filled.DeviceThermostat, "prudova-slucka" to Icons.Filled.Sensors,
    "efektivna-hodnota" to Icons.Filled.Functions, "prud-istic" to Icons.Filled.ElectricalServices, "prierez" to Icons.Filled.Cable,
    "ubytok" to Icons.AutoMirrored.Filled.TrendingDown, "prud-n" to Icons.Filled.Hub, "kontrola-istenia" to Icons.Filled.VerifiedUser,
    "charakteristika" to Icons.Filled.Speed, "motor" to Icons.Filled.PrecisionManufacturing, "motor-y-d" to Icons.Filled.Category,
    "spotreba" to Icons.Filled.Euro, "vypinaci-cas" to Icons.Filled.HourglassBottom, "moment" to Icons.Filled.RotateRight,
    "farebny-kod" to Icons.Filled.Palette, "ip" to Icons.Filled.WaterDrop,
)

private fun groupIcon(group: String): ImageVector = when (group) {
    "Meranie súčiastok multimetrom" -> Icons.Filled.Memory
    "Poruchy elektroinštalácie" -> Icons.Filled.Build
    "Ťahák" -> Icons.AutoMirrored.Filled.MenuBook
    "Bezpečnosť" -> Icons.Filled.HealthAndSafety
    "Testy" -> Icons.Filled.Quiz
    "Elektroinštalácie" -> Icons.Filled.ElectricalServices
    else -> Icons.Filled.TableChart
}

@Composable
fun ItemIcon(item: Item) {
    val c = MaterialTheme.colorScheme
    Box(Modifier.size(40.dp).clip(MaterialTheme.shapes.small).background(c.primaryContainer), contentAlignment = Alignment.Center) {
        val symbol = symbols[item.id]
        if (symbol != null) {
            val s = Schematic(2.4f, 2.4f, listOf(Part.Comp(symbol, 1.2f, 1.2f, vertical = false)), emptyList())
            Canvas(Modifier.size(32.dp)) { drawSchematic(s, size.width / s.w, c.primary) }
        } else {
            Icon(icons[item.id] ?: groupIcon(item.group), contentDescription = null, tint = c.primary)
        }
    }
}
