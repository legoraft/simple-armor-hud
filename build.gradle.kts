plugins {
	id("dev.kikugie.loom-back-compat")
	id("me.modmuss50.mod-publish-plugin") version "2.2.1"
}

version = "${sc.properties["mod_version"]}-${sc.current.version}"
base.archivesName = sc.properties["mod.id"]

val requiredJava: JavaVersion = when {
	sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
	sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
	sc.current.parsed >= "1.18" -> JavaVersion.VERSION_17
	sc.current.parsed >= "1.17" -> JavaVersion.VERSION_16
	else -> JavaVersion.VERSION_1_8
}

val compatibleVersions: List<String> = sc.properties.rawOrNull("mod", "mc_releases")
	?.asList().orEmpty().map { it.toString() }

val changeLogFile = rootProject.file("CHANGELOG.md")

stonecutter {
	swaps["header_swap"] = when {
		current.parsed >= "1.21.11" ->
			"this.list.addHeader(Component.translatable($1));"
		else ->
			"""
			this.list.addSmall(
                new StringWidget(
                	this.list.getRowWidth(), 20,
               		Component.translatable($1),
                    Minecraft.getInstance().font
                ),
                null
        	);
			""".trimIndent()
	}
}

loom {
	splitEnvironmentSourceSets()

	mods {
		register(sc.properties["mod.id"]) {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.getByName("client"))
		}
	}

	fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")
	accessWidenerPath = sc.process(
		rootProject.file("src/main/resources/simple-armor-hud.ct"),
			"build/processed.ct"
	)

	decompilerOptions.named("vineflower") {
		options.put("mark-corresponding-synthetics", "1")
	}

	runConfigs.all {
		preferGradleTask = true
		generateRunConfig = true
		runDirectory = rootProject.file("run")
		jvmArguments.add("-Dmixin.debug.export=true")
	}
}

repositories {
	maven("https://maven.terraformersmc.com/") { name = "TerraformersMC" }
	maven("https://maven.ladysnake.org/releases") { name = "Ladysnake Libs" }
	maven("https://maven.wispforest.io/releases") { name = "Wispforest" }
	maven("https://maven.nucleoid.xyz/releases") { name = "Nucleoid" }
	maven("https://repo.sleeping.town/") { name = "Sleeping Town" }
}

dependencies {
	minecraft("com.mojang:minecraft:${sc.current.version}")
	loomx.applyMojangMappings()

	modImplementation("net.fabricmc:fabric-loader:${property("deps.fabric_loader")}")
	modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric_api")}")

	modImplementation("com.terraformersmc:modmenu:${property("deps.modmenu")}")

	findProperty("deps.trinkets_updated")?.let {
		modImplementation("eu.pb4:trinkets:$it")
	}

	findProperty("deps.trinkets")?.let {
		modImplementation("dev.emi:trinkets:$it")
	}
}

sourceSets.getByName("client").java {
	if (sc.current.parsed < "26.1") {
		exclude("com/armorhud/armor/TrinketsArmorAccessor.java")
		exclude("com/armorhud/armor/AccessoriesArmorAccessor.java")
	}
}

tasks {
	withType<ProcessResources>().configureEach {
		val mixinJava = "JAVA_${requiredJava.majorVersion}"
		filesMatching("*.mixins.json") { expand("java" to mixinJava) }
	}

	processResources {
		fun MutableMap<String, String>.register(key: String, property: String) {
			val value: String = sc.properties[property]
			inputs.property(key, value)
			set(key, value)
		}

		val props = buildMap {
			register("id", "mod.id")
			register("name", "mod.name")
			register("version", "mod.version")
			register("minecraft", "mod.mc_compat")
		}

		filesMatching("fabric.mod.json") { expand(props) }
	}

	register<Copy>("buildAndCollect") {
		group = "build"
		description = "Builds mod jars and copies results to `build/libs/{mod version}/`"

		inputs.property("version", sc.properties["mod.version"])
		// loomx.mod(Sources)Jar returns the jar task for the applied loom variant
		from(loomx.modJar.flatMap { it.archiveFile }, loomx.modSourcesJar.flatMap { it.archiveFile })
		into(rootProject.layout.buildDirectory.file("libs/${sc.properties["mod.version"]}"))
	}
}

java {
	withSourcesJar()

	targetCompatibility = requiredJava
	sourceCompatibility = requiredJava
}

publishMods {
	val displayVersions = compatibleVersions.map { version ->
		if (!version.startsWith("1.21") && !version.startsWith("1.20")) {
			version.split(".").take(2).joinToString(".")
		} else {
			version
		}
	}.distinct()

	version = sc.properties["mod_version"]
	displayName = "${sc.properties["mod_version"]} - ${displayVersions.joinToString("-")}"
	type = STABLE

	modLoaders.add("fabric")
	file = loomx.modJar.flatMap { it.archiveFile }
	changelog = if (changeLogFile.isFile) {
		changeLogFile.readText()
	} else {
		"Check the github release for changes."
	}

	modrinth {
		accessToken = providers.environmentVariable("MODRINTH_API_KEY")

		projectId = "tJflAtvJ"
		environment = CLIENT_ONLY

		minecraftVersions.addAll(compatibleVersions)

		requires {
			id = "P7dR8mSH"
		}
	}

	curseforge {
		accessToken = providers.environmentVariable("CURSEFORGE_API_KEY")

		projectId = "517757"
		client = true
		server = false

		minecraftVersions.addAll(compatibleVersions)

		requires("fabric-api")
	}

	discord {
		webhookUrl = providers.environmentVariable("DISCORD_WEBHOOK")

		username = "Armorhud Announcer"
		avatarUrl = "https://cdn.modrinth.com/data/tJflAtvJ/cbb174325867d7aed483395140fa6d44057f2ed4.png"
		content = changelog.map { "# A new armorhud version has been released! \n" + it }

		setPlatformsAllFrom(project)

		style {
			look = "CLASSIC"
			link = "BUTTON"
		}
	}
}
