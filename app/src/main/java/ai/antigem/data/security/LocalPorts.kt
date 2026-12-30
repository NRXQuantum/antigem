package ai.antigem.data.security

import java.util.concurrent.ConcurrentHashMap

/**
 * Ports used by AntiGem's own listeners (some move when their default port is taken, some take a random one).
 * Mini apps with the "localhost" permission may never reach them (MiniAppPermissions).
 * Entries stay until the app ends: a port AntiGem used once just stays closed to mini apps.
 */
object LocalPorts {
    private val ports = ConcurrentHashMap.newKeySet<Int>()

    fun add(port: Int) {
        if (port > 0) ports.add(port)
    }

    fun all(): Set<Int> = ports.toSet()
}
