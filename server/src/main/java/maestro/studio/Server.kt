package maestro.studio

import maestro.cli.session.MaestroSessionManager

/**
 * Standalone entry point for Maestro Studio.
 *
 * Mirrors the device-selection logic of the old `maestro studio` CLI command
 * (StudioCommand in maestro-cli) so the server boots bound to a real device.
 *
 * Usage:
 *   maestro-studio                       # auto-pick a connected device, port 9999
 *   maestro-studio 9988                  # custom port
 *   maestro-studio 9988 emulator-5554    # custom port + explicit device id
 */
fun main(args: Array<String>) {
    val port = args.getOrNull(0)?.toIntOrNull() ?: 9999
    val deviceId = args.getOrNull(1)

    MaestroSessionManager.newSession(
        host = null,
        port = null,
        driverHostPort = null,
        deviceId = deviceId,
        isStudio = true,
    ) { session ->
        MaestroStudio.start(port, session.maestro)
        println("Maestro Studio is running at http://localhost:$port")
        println("Ctrl-C to exit.")
        Thread.currentThread().join()
    }
}
