// 1.23
// ═══════════════════════════════════
// SECTION: Tool Icons Unit Tests
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import Amir.Gharzi.my_tools.core.tools.ToolRegistry
import Amir.Gharzi.my_tools.core.ui.ToolIcons
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ToolIconsUnitTest {

    @Test
    fun everyRegisteredTool_hasAnIcon() {
        val missing = ToolRegistry.getAllTools().filter { !ToolIcons.hasIcon(it.id) }.map { it.id }
        assertTrue("Tools without icon: $missing", missing.isEmpty())
    }

    @Test
    fun registry_has41Tools() {
        assertEquals(41, ToolRegistry.getAllTools().size)
    }
}
