// 1.23
// ═══════════════════════════════════
// SECTION: Tool Icons (vector paths, line style)
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags

/**
 * Line icons for all tools, drawn on a 24x24 grid.
 * Each icon has stroke paths and optional filled paths (small dots).
 * The tint is applied by the Icon composable, so the color used here is only a placeholder.
 */
object ToolIcons {

    // ───────── Constants ─────────
    private const val VIEWPORT = 24f
    private const val STROKE_WIDTH = 1.8f
    private const val FALLBACK_STROKE = "M5,5 H19 V19 H5 Z"

    private class IconData(val stroke: String, val fill: String = "")

    // ───────── Icon data ─────────
    private val data: Map<String, IconData> = mapOf(
        // ── General ──
        "unit_converter" to IconData("M7,7 H20 M16,3 L20,7 L16,11 M17,17 H4 M8,13 L4,17 L8,21"),
        "engineering_calc" to IconData(
            "M7.5,3 h9 a2.5,2.5 0 0 1 2.5,2.5 v13 a2.5,2.5 0 0 1 -2.5,2.5 h-9 a2.5,2.5 0 0 1 -2.5,-2.5 v-13 a2.5,2.5 0 0 1 2.5,-2.5 z M8.8,6 h6.4 a0.8,0.8 0 0 1 0.8,0.8 v1.9 a0.8,0.8 0 0 1 -0.8,0.8 h-6.4 a0.8,0.8 0 0 1 -0.8,-0.8 v-1.9 a0.8,0.8 0 0 1 0.8,-0.8 z",
            "M8,12.5 h2 v2 h-2 z M8,16.5 h2 v2 h-2 z M11,12.5 h2 v2 h-2 z M11,16.5 h2 v2 h-2 z M14,12.5 h2 v2 h-2 z M14,16.5 h2 v2 h-2 z"
        ),
        "geometry" to IconData("M4,20 V5 L19,20 Z M4,16 H8 V20"),
        "percentage" to IconData("M19,5 L5,19 M5,7.5 a2.5,2.5 0 1 0 5,0 a2.5,2.5 0 1 0 -5,0 z M14,16.5 a2.5,2.5 0 1 0 5,0 a2.5,2.5 0 1 0 -5,0 z"),
        "number_words" to IconData("M9,4 L7,20 M17,4 L15,20 M4,9 H20 M3,15 H19"),
        "time_calc" to IconData("M3,12 a9,9 0 1 0 18,0 a9,9 0 1 0 -18,0 z M12,7 V12 L15.5,14"),
        "date_interval" to IconData("M5.5,5 h13 a2.5,2.5 0 0 1 2.5,2.5 v11 a2.5,2.5 0 0 1 -2.5,2.5 h-13 a2.5,2.5 0 0 1 -2.5,-2.5 v-11 a2.5,2.5 0 0 1 2.5,-2.5 z M3,10 H21 M8,3 V7 M16,3 V7 M8,15 H16 M13.5,12.5 L16,15 L13.5,17.5"),
        "age_calc" to IconData("M5.5,13 h13 a1.5,1.5 0 0 1 1.5,1.5 v5 a1.5,1.5 0 0 1 -1.5,1.5 h-13 a1.5,1.5 0 0 1 -1.5,-1.5 v-5 a1.5,1.5 0 0 1 1.5,-1.5 z M12,13 V9.5 M12,4 q1.6,1.6 0,3.2 q-1.6,-1.6 0,-3.2 z M4,16.5 q2,-2 4,0 t4,0 t4,0 t4,0"),
        "countdown_timer" to IconData("M6,3 H18 M6,21 H18 M7,3 V6 a5,5 0 0 0 2,4 L12,12 L9,14 a5,5 0 0 0 -2,4 V21 M17,3 V6 a5,5 0 0 1 -2,4 L12,12 L15,14 a5,5 0 0 1 2,4 V21"),
        "stopwatch" to IconData("M5,14 a7,7 0 1 0 14,0 a7,7 0 1 0 -14,0 z M12,10.5 V14 L14,15.5 M10,3 H14 M12,3 V7 M18.5,7.5 L20,6"),
        "counter" to IconData("M6,5 V19 M10,5 V19 M14,5 V19 M18,5 V19 M3,16 L21,8"),
        "level" to IconData("M4,8 h16 a2,2 0 0 1 2,2 v4 a2,2 0 0 1 -2,2 h-16 a2,2 0 0 1 -2,-2 v-4 a2,2 0 0 1 2,-2 z M10,12 a2,2 0 1 0 4,0 a2,2 0 1 0 -4,0 z M8,8 V10.5 M16,8 V10.5"),
        "compass" to IconData(
            "M3,12 a9,9 0 1 0 18,0 a9,9 0 1 0 -18,0 z M15.5,8.5 L13.3,13.3 L8.5,15.5 L10.7,10.7 z",
            "M11,12 a1,1 0 1 0 2,0 a1,1 0 1 0 -2,0 z"
        ),
        "flashlight" to IconData("M8,2 H16 V6 L14.5,8 H9.5 L8,6 Z M9.5,8 V20 a1.5,1.5 0 0 0 1.5,1.5 H13 a1.5,1.5 0 0 0 1.5,-1.5 V8 M12,12 V14.5"),
        "magnifier" to IconData("M4,10 a6,6 0 1 0 12,0 a6,6 0 1 0 -12,0 z M14.5,14.5 L20,20 M7.5,10 H12.5 M10,7.5 V12.5"),
        "qr_code" to IconData(
            "M4.2,3 h4.6 a1.2,1.2 0 0 1 1.2,1.2 v4.6 a1.2,1.2 0 0 1 -1.2,1.2 h-4.6 a1.2,1.2 0 0 1 -1.2,-1.2 v-4.6 a1.2,1.2 0 0 1 1.2,-1.2 z M15.2,3 h4.6 a1.2,1.2 0 0 1 1.2,1.2 v4.6 a1.2,1.2 0 0 1 -1.2,1.2 h-4.6 a1.2,1.2 0 0 1 -1.2,-1.2 v-4.6 a1.2,1.2 0 0 1 1.2,-1.2 z M4.2,14 h4.6 a1.2,1.2 0 0 1 1.2,1.2 v4.6 a1.2,1.2 0 0 1 -1.2,1.2 h-4.6 a1.2,1.2 0 0 1 -1.2,-1.2 v-4.6 a1.2,1.2 0 0 1 1.2,-1.2 z",
            "M5.5,5.5 h2 v2 h-2 z M16.5,5.5 h2 v2 h-2 z M5.5,16.5 h2 v2 h-2 z M14,14 h3 v3 h-3 z M19,14 h2 v2 h-2 z M14,19 h2 v2 h-2 z M18,18 h3 v3 h-3 z"
        ),
        "color_tool" to IconData(
            "M3,12 a9,9 0 1 0 18,0 a9,9 0 1 0 -18,0 z",
            "M6.7,10 a1.3,1.3 0 1 0 2.6,0 a1.3,1.3 0 1 0 -2.6,0 z M10.7,7.5 a1.3,1.3 0 1 0 2.6,0 a1.3,1.3 0 1 0 -2.6,0 z M14.7,10 a1.3,1.3 0 1 0 2.6,0 a1.3,1.3 0 1 0 -2.6,0 z M7.2,15 a1.3,1.3 0 1 0 2.6,0 a1.3,1.3 0 1 0 -2.6,0 z"
        ),
        "music_trim" to IconData("M9,18 V5 L20,3 V16 M9,9 L20,7 M4,18 a2.5,2.5 0 1 0 5,0 a2.5,2.5 0 1 0 -5,0 z M15,16 a2.5,2.5 0 1 0 5,0 a2.5,2.5 0 1 0 -5,0 z"),
        "video_trim" to IconData("M5,5 h14 a2,2 0 0 1 2,2 v10 a2,2 0 0 1 -2,2 h-14 a2,2 0 0 1 -2,-2 v-10 a2,2 0 0 1 2,-2 z M8,5 V19 M16,5 V19 M3,10 H8 M3,14 H8 M16,10 H21 M16,14 H21"),
        // ── Electronics ──
        "resistor_color" to IconData("M8,8 h8 a2,2 0 0 1 2,2 v4 a2,2 0 0 1 -2,2 h-8 a2,2 0 0 1 -2,-2 v-4 a2,2 0 0 1 2,-2 z M2,12 H6 M18,12 H22 M9.5,8 V16 M12,8 V16 M14.5,8 V16"),
        "inductor_color" to IconData(
            "M2,14 H4 a2.5,2.5 0 0 1 5,0 a2.5,2.5 0 0 1 5,0 a2.5,2.5 0 0 1 5,0 H22",
            "M6,17 h1.6 v3 h-1.6 z M11,17 h1.6 v3 h-1.6 z M16,17 h1.6 v3 h-1.6 z"
        ),
        "smd_resistor" to IconData(
            "M6,8 h12 a1,1 0 0 1 1,1 v6 a1,1 0 0 1 -1,1 h-12 a1,1 0 0 1 -1,-1 v-6 a1,1 0 0 1 1,-1 z",
            "M3,8 h2.5 v8 H3 z M18.5,8 H21 v8 h-2.5 z"
        ),
        "capacitor_code" to IconData("M2,12 H9.5 M14.5,12 H22 M9.5,5 V19 M14.5,5 V19"),
        "res_series_parallel" to IconData("M3,8 H6 l1.5,-2.5 l3,5 l3,-5 l3,5 l1.5,-2.5 H21 M3,16 H6 l1.5,-2.5 l3,5 l3,-5 l3,5 l1.5,-2.5 H21 M3,8 V16 M21,8 V16 M1,12 H3 M21,12 H23"),
        "cap_series_parallel" to IconData("M3,8 H10 M14,8 H21 M10,5 V11 M14,5 V11 M3,16 H10 M14,16 H21 M10,13 V19 M14,13 V19 M3,8 V16 M21,8 V16 M1,12 H3 M21,12 H23"),
        "ind_series_parallel" to IconData("M3,8 H5 a2,2 0 0 1 4,0 a2,2 0 0 1 4,0 a2,2 0 0 1 4,0 H21 M3,16 H5 a2,2 0 0 1 4,0 a2,2 0 0 1 4,0 a2,2 0 0 1 4,0 H21 M3,8 V16 M21,8 V16 M1,12 H3 M21,12 H23"),
        "led_resistor" to IconData("M6,5 V19 L16,12 Z M16,5 V19 M2,12 H6 M16,12 H22 M12.5,4 L15.5,1 M17,6 L20,3"),
        "ne555" to IconData("M2,17 H6 V7 H11 V17 H16 V7 H22"),
        "adj_regulator" to IconData(
            "M7,8 h10 a1,1 0 0 1 1,1 v9 a1,1 0 0 1 -1,1 h-10 a1,1 0 0 1 -1,-1 v-9 a1,1 0 0 1 1,-1 z M8,8 V3 H16 V8 M9,19 V22 M12,19 V22 M15,19 V22",
            "M11,5.5 a1,1 0 1 0 2,0 a1,1 0 1 0 -2,0 z"
        ),
        "voltage_divider" to IconData(
            "M12,2 V5 M9.5,5 H14.5 V10 H9.5 Z M12,10 V12 M9.5,12 H14.5 V17 H9.5 Z M12,17 V22 M14.5,11 H21",
            "M10.9,11 a1.1,1.1 0 1 0 2.2,0 a1.1,1.1 0 1 0 -2.2,0 z"
        ),
        "cable_trace" to IconData("M2,12 a4.5,4.5 0 1 0 9,0 a4.5,4.5 0 1 0 -9,0 z M4.7,12 a1.8,1.8 0 1 0 3.6,0 a1.8,1.8 0 1 0 -3.6,0 z M12,8 H16 L18,12 H22 M12,16 H16 L18,12"),
        "logic_gates" to IconData("M5,5 H11 a7,7 0 0 1 0,14 H5 Z M1.5,9 H5 M1.5,15 H5 M18,12 H22.5"),
        "schematics" to IconData("M12,3 V12 M5,12 H19 M8,16 H16 M10.5,20 H13.5"),
        "packages" to IconData(
            "M8.5,7 h7 a1.5,1.5 0 0 1 1.5,1.5 v7 a1.5,1.5 0 0 1 -1.5,1.5 h-7 a1.5,1.5 0 0 1 -1.5,-1.5 v-7 a1.5,1.5 0 0 1 1.5,-1.5 z M10,3.5 V7 M14,3.5 V7 M10,17 V20.5 M14,17 V20.5 M3.5,10 H7 M3.5,14 H7 M17,10 H20.5 M17,14 H20.5",
            "M8.7,9.6 a0.9,0.9 0 1 0 1.8,0 a0.9,0.9 0 1 0 -1.8,0 z"
        ),
        "pinout" to IconData("M8.5,4 h7 a1.5,1.5 0 0 1 1.5,1.5 v13 a1.5,1.5 0 0 1 -1.5,1.5 h-7 a1.5,1.5 0 0 1 -1.5,-1.5 v-13 a1.5,1.5 0 0 1 1.5,-1.5 z M10.5,4 a1.5,1.5 0 0 0 3,0 M3.5,8 H7 M3.5,12 H7 M3.5,16 H7 M17,8 H20.5 M17,12 H20.5 M17,16 H20.5"),
        // ── Mechanics ──
        "tap_die" to IconData("M7,3 H17 V7 H7 Z M9,7 V20 L12,22 L15,20 V7 M9,11 L15,13 M9,15 L15,17"),
        "gear_pulley" to IconData("M19.21,10.34 L21.51,10.66 L21.51,13.34 L19.21,13.66 L18.28,15.92 L19.67,17.78 L17.78,19.67 L15.92,18.28 L13.66,19.21 L13.34,21.51 L10.66,21.51 L10.34,19.21 L8.08,18.28 L6.22,19.67 L4.33,17.78 L5.72,15.92 L4.79,13.66 L2.49,13.34 L2.49,10.66 L4.79,10.34 L5.72,8.08 L4.33,6.22 L6.22,4.33 L8.08,5.72 L10.34,4.79 L10.66,2.49 L13.34,2.49 L13.66,4.79 L15.92,5.72 L17.78,4.33 L19.67,6.22 L18.28,8.08 z M9.2,12 a2.8,2.8 0 1 0 5.6,0 a2.8,2.8 0 1 0 -5.6,0 z"),
        "density_weight" to IconData("M7,10 H17 L20.5,21 H3.5 Z M9.5,10 a2.5,2.5 0 0 1 5,0"),
        "cutting_speed" to IconData(
            "M3.5,17 a8.5,8.5 0 0 1 17,0 M12,17 L16.5,11 M3.5,20.5 H20.5",
            "M10.5,17 a1.5,1.5 0 1 0 3,0 a1.5,1.5 0 1 0 -3,0 z"
        ),
        // ── Computer ──
        "ascii_unicode" to IconData("M5,20 L12,4 L19,20 M8,14.5 H16"),
        "password_gen" to IconData(
            "M7,11 h10 a2,2 0 0 1 2,2 v6 a2,2 0 0 1 -2,2 h-10 a2,2 0 0 1 -2,-2 v-6 a2,2 0 0 1 2,-2 z M8,11 V7.5 a4,4 0 0 1 8,0 V11",
            "M10.6,16 a1.4,1.4 0 1 0 2.8,0 a1.4,1.4 0 1 0 -2.8,0 z"
        )
    )

    // ········ Cache ········
    private val cache = HashMap<String, ImageVector>()

    /** True when an icon is defined for [toolId]. */
    fun hasIcon(toolId: String): Boolean = data.containsKey(toolId)

    /** Returns the (cached) icon of [toolId]; a plain square is used if the id is unknown. */
    @Synchronized
    fun get(toolId: String): ImageVector {
        cache[toolId]?.let { return it }
        val entry = data[toolId]
        if (entry == null) {
            DebugLog.w(DebugTags.DBG_15_TOOL_ICONS, "No icon for tool '$toolId', using fallback")
        }
        val vector = build(toolId, entry ?: IconData(FALLBACK_STROKE))
        cache[toolId] = vector
        return vector
    }

    // ········ Builder ········
    private fun build(toolId: String, icon: IconData): ImageVector {
        val builder = ImageVector.Builder(
            name = "tool_$toolId",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = VIEWPORT,
            viewportHeight = VIEWPORT
        )
        builder.addPath(
            pathData = PathParser().parsePathString(icon.stroke).toNodes(),
            stroke = SolidColor(Color.Black),
            strokeLineWidth = STROKE_WIDTH,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round
        )
        if (icon.fill.isNotEmpty()) {
            builder.addPath(
                pathData = PathParser().parsePathString(icon.fill).toNodes(),
                fill = SolidColor(Color.Black)
            )
        }
        return builder.build()
    }
}
