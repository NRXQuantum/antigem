package ai.antigem.data.remote

internal object NetworkMcpRoutes {
    private val paths = setOf(
        "/android", "/browser", "/extension_developer", "/google_flow", "/jarvis", "/language",
        "/mini_app_developer", "/mcp", "/network", "/notes", "/pet", "/terminal", "/theme"
    )

    fun allows(path: String): Boolean =
        path in paths || path == "/team" ||
            (path.startsWith("/team/s/") && path.removePrefix("/team/s/").isNotBlank() &&
                '/' !in path.removePrefix("/team/s/"))
}
