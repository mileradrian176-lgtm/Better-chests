from pathlib import Path

root = Path("BetterStarterChest")
src = root / "src/main/java/com/betterstarterchest"
loot_path = src / "StarterLoot.java"
loot = loot_path.read_text(encoding="utf-8")
loot = loot.replace("Items.TOTEM_OF_UNDYING", "Items.TOTEM")

better_marker = "        if (tier == StarterTier.BETTER) {\n"
better_add = (
    "        if (tier == StarterTier.BETTER) {\n"
    "            // Guaranteed bonus loot plus a 30% Elytra chance.\n"
    "            add(out, rnd, new ItemStack(Items.TOTEM), 1.0);\n"
    "            add(out, rnd, new ItemStack(Items.FIREWORKS, 32), 1.0);\n"
    "            add(out, rnd, new ItemStack(Items.ELYTRA), 0.3);\n"
)
if "new ItemStack(Items.TOTEM)" not in loot:
    if better_marker not in loot:
        raise SystemExit("Could not locate BETTER loot block")
    loot = loot.replace(better_marker, better_add, 1)

best_marker = "        } else if (tier == StarterTier.BEST) {\n"
best_add = (
    "        } else if (tier == StarterTier.BEST) {\n"
    "            // Guaranteed bonus loot plus a 50% Elytra chance. Keep these\n"
    "            // first so all requested items fit even if optional loot is full.\n"
    "            add(out, rnd, new ItemStack(Items.TOTEM), 1.0);\n"
    "            add(out, rnd, new ItemStack(Items.FIREWORKS, 64), 1.0);\n"
    "            add(out, rnd, new ItemStack(Items.ELYTRA), 0.5);\n"
)
if "        } else if (tier == StarterTier.BEST) {" not in loot:
    raise SystemExit("Could not locate BEST loot block")
if "new ItemStack(Items.TOTEM)" in loot and "new ItemStack(Items.FIREWORKS, 64)" not in loot:
    loot = loot.replace(best_marker, best_add, 1)
loot_path.write_text(loot, encoding="utf-8")

main_path = src / "BetterStarterChest.java"
main = main_path.read_text(encoding="utf-8")
main = main.replace('acceptedMinecraftVersions = "[1.12.2]"',
                    'acceptedMinecraftVersions = "[1.11]"')
main = main.replace("server.getWorld(0)", "server.worldServerForDimension(0)")
main_path.write_text(main, encoding="utf-8")

info_path = root / "src/main/resources/mcmod.info"
info = info_path.read_text(encoding="utf-8")
info = info.replace('"mcversion": "${mcversion}"', '"mcversion": "1.11"')
info_path.write_text(info, encoding="utf-8")

(root / "build.gradle").write_text("""buildscript {
    repositories { maven { url = "https://maven.minecraftforge.net" }; mavenCentral() }
    dependencies { classpath 'net.minecraftforge.gradle:ForgeGradle:2.2-SNAPSHOT' }
}
apply plugin: 'net.minecraftforge.gradle.forge'
version = '1.11-1.0.0'
group = 'com.betterstarterchest'
archivesBaseName = 'betterstarterchest'
sourceCompatibility = 1.8
targetCompatibility = 1.8
minecraft {
    version = "1.11-13.19.1.2189"
    runDir = "run"
    mappings = "snapshot_20161220"
}
processResources {
    inputs.property "version", project.version
    inputs.property "mcversion", "1.11"
    from(sourceSets.main.resources.srcDirs) {
        include 'mcmod.info'
        expand 'version': project.version, 'mcversion': '1.11'
    }
    from(sourceSets.main.resources.srcDirs) { exclude 'mcmod.info' }
}
""", encoding="utf-8")
