package ai.antigem.data.remote

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NetworkMcpRoutesTest {
    @Test
    fun exposesMcpEndpointsButNotTheLocalRestApi() {
        listOf(
            "/android", "/browser", "/extension_developer", "/google_flow", "/jarvis", "/language",
            "/mini_app_developer", "/mcp", "/network", "/notes", "/pet", "/team", "/team/s/member-token",
            "/terminal", "/theme"
        ).forEach { assertTrue(it, NetworkMcpRoutes.allows(it)) }

        listOf(
            "/api/health", "/api/browser/tabs", "/api/device/exec", "/api/terminal/command",
            "/team/admin", "/unknown"
        ).forEach { assertFalse(it, NetworkMcpRoutes.allows(it)) }
    }
}
