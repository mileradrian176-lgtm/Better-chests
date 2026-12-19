# Building Death Pick

Target: Minecraft 1.9, Forge 12.16.1.1938, Java 8, ForgeGradle 2.1.

The repository workflow runs `setupDecompWorkspace` and `build` with Gradle 2.14.1. The output JAR should appear in `build/libs/`.

A successful build confirms that the sources compile and package against the configured Forge toolchain. It does not confirm that the mod behaves correctly in a live Minecraft instance.
