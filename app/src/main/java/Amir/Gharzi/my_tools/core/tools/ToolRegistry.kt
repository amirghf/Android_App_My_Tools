// 1.7
// ═══════════════════════════════════
// SECTION: Tool Registry
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.tools

import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags

/**
 * Registry containing all 41 tools across the four sections.
 */
object ToolRegistry {

    private val tools: List<ToolItem> = listOf(
        // ── General Section (19 tools) ──
        ToolItem("unit_converter", ToolSection.GENERAL, R.string.tool_unit_converter),
        ToolItem("engineering_calc", ToolSection.GENERAL, R.string.tool_engineering_calc),
        ToolItem("geometry", ToolSection.GENERAL, R.string.tool_geometry),
        ToolItem("percentage", ToolSection.GENERAL, R.string.tool_percentage),
        ToolItem("number_words", ToolSection.GENERAL, R.string.tool_number_words),
        ToolItem("time_calc", ToolSection.GENERAL, R.string.tool_time_calc),
        ToolItem("date_interval", ToolSection.GENERAL, R.string.tool_date_interval),
        ToolItem("age_calc", ToolSection.GENERAL, R.string.tool_age_calc),
        ToolItem("countdown_timer", ToolSection.GENERAL, R.string.tool_countdown_timer),
        ToolItem("stopwatch", ToolSection.GENERAL, R.string.tool_stopwatch),
        ToolItem("counter", ToolSection.GENERAL, R.string.tool_counter),
        ToolItem("level", ToolSection.GENERAL, R.string.tool_level),
        ToolItem("compass", ToolSection.GENERAL, R.string.tool_compass),
        ToolItem("flashlight", ToolSection.GENERAL, R.string.tool_flashlight),
        ToolItem("magnifier", ToolSection.GENERAL, R.string.tool_magnifier),
        ToolItem("qr_code", ToolSection.GENERAL, R.string.tool_qr_code),
        ToolItem("color_tool", ToolSection.GENERAL, R.string.tool_color_tool),
        ToolItem("music_trim", ToolSection.GENERAL, R.string.tool_music_trim),
        ToolItem("video_trim", ToolSection.GENERAL, R.string.tool_video_trim),

        // ── Electronics Section (16 tools) ──
        ToolItem("resistor_color", ToolSection.ELECTRONICS, R.string.tool_resistor_color),
        ToolItem("inductor_color", ToolSection.ELECTRONICS, R.string.tool_inductor_color),
        ToolItem("smd_resistor", ToolSection.ELECTRONICS, R.string.tool_smd_resistor),
        ToolItem("capacitor_code", ToolSection.ELECTRONICS, R.string.tool_capacitor_code),
        ToolItem("res_series_parallel", ToolSection.ELECTRONICS, R.string.tool_res_series_parallel),
        ToolItem("cap_series_parallel", ToolSection.ELECTRONICS, R.string.tool_cap_series_parallel),
        ToolItem("ind_series_parallel", ToolSection.ELECTRONICS, R.string.tool_ind_series_parallel),
        ToolItem("led_resistor", ToolSection.ELECTRONICS, R.string.tool_led_resistor),
        ToolItem("ne555", ToolSection.ELECTRONICS, R.string.tool_ne555),
        ToolItem("adj_regulator", ToolSection.ELECTRONICS, R.string.tool_adj_regulator),
        ToolItem("voltage_divider", ToolSection.ELECTRONICS, R.string.tool_voltage_divider),
        ToolItem("cable_trace", ToolSection.ELECTRONICS, R.string.tool_cable_trace),
        ToolItem("logic_gates", ToolSection.ELECTRONICS, R.string.tool_logic_gates),
        ToolItem("schematics", ToolSection.ELECTRONICS, R.string.tool_schematics),
        ToolItem("packages", ToolSection.ELECTRONICS, R.string.tool_packages),
        ToolItem("pinout", ToolSection.ELECTRONICS, R.string.tool_pinout),

        // ── Mechanics Section (4 tools) ──
        ToolItem("tap_die", ToolSection.MECHANICS, R.string.tool_tap_die),
        ToolItem("gear_pulley", ToolSection.MECHANICS, R.string.tool_gear_pulley),
        ToolItem("density_weight", ToolSection.MECHANICS, R.string.tool_density_weight),
        ToolItem("cutting_speed", ToolSection.MECHANICS, R.string.tool_cutting_speed),

        // ── Computer Section (2 tools) ──
        ToolItem("ascii_unicode", ToolSection.COMPUTER, R.string.tool_ascii_unicode),
        ToolItem("password_gen", ToolSection.COMPUTER, R.string.tool_password_gen)
    )

    init {
        logRegistrySummary()
    }

    private fun logRegistrySummary() {
        val generalCount = getToolsForSection(ToolSection.GENERAL).size
        val elecCount = getToolsForSection(ToolSection.ELECTRONICS).size
        val mechCount = getToolsForSection(ToolSection.MECHANICS).size
        val compCount = getToolsForSection(ToolSection.COMPUTER).size
        val total = tools.size

        DebugLog.i(
            DebugTags.DBG_04_REGISTRY_INFO,
            "ToolRegistry initialized with $total tools (General:$generalCount, Electronics:$elecCount, Mechanics:$mechCount, Computer:$compCount)"
        )
    }

    fun getAllTools(): List<ToolItem> = tools

    fun getToolsForSection(section: ToolSection): List<ToolItem> {
        return tools.filter { it.section == section }
    }

    fun getToolById(id: String): ToolItem? {
        return tools.find { it.id == id }
    }
}
