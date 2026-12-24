package com.spaceagle17.irisadditions.core;

import com.spaceagle17.irisadditions.core.config.Config;
import com.spaceagle17.irisadditions.core.config.ConfigHandler;
import com.spaceagle17.irisadditions.core.feature.Feature;
import com.spaceagle17.irisadditions.core.feature.FeatureGroup;
import com.spaceagle17.irisadditions.core.feature.FeatureGroups;
import com.spaceagle17.irisadditions.core.log.Log;
import com.spaceagle17.irisadditions.core.platform.Platform;
import org.apache.logging.log4j.LogManager;

import java.nio.file.Path;

public final class IrisAdditions {
    public static final String MOD_ID = "iris_additions";
    public static final String CONFIG_FOLDER_NAME = "irisAdditions";
    public static final String CONFIG_FILE_NAME = "settings.toml";
    private static final String OLD_CONFIG_FILE_NAME = "irisAdditionsSettings.toml";

    private static boolean initialized;

    private IrisAdditions() {}

    private static void debugLog(String message) {
        Log.debug("[IrisAdditions] " + message);
    }

    public static synchronized void init(Platform platform) {
        if (initialized) return;
        initialized = true;

        Mods.setPlatform(platform);
        if (platform.isModLoaded(Mods.OCULUS)) Log.irisLogger = LogManager.getLogger("Oculus");
        if (platform.isDedicatedServer()) {
            Log.warn("Server detected. Disabling client-only features.");
            return;
        }

        String version = Mods.getModVersion(MOD_ID).orElse("unknown");
        Path configDirectory = platform.configDirectory();
        Path configFile = configDirectory.resolve(CONFIG_FOLDER_NAME).resolve(CONFIG_FILE_NAME);
        ConfigHandler.moveOldConfig(configDirectory.resolve(OLD_CONFIG_FILE_NAME), configFile);
        ConfigHandler.load(configFile, version);
        Runtime.getRuntime().addShutdownHook(new Thread(Config::stopConfigWatcher));

        for (FeatureGroup group : FeatureGroups.all()) {
            for (Feature feature : group.all()) {
                if (feature.isSuppressedByEuphoria()) {
                    debugLog("'" + group.id() + "." + feature.id() + "' is left to Euphoria Patcher");
                } else if (feature.isAlreadyIncluded()) {
                    debugLog("'" + group.id() + "." + feature.id() + "' is already part of the installed Iris");
                } else if (feature.isMissingRequirement()) {
                    debugLog("'" + group.id() + "." + feature.id() + "' needs a mod which is missing, too old or too new");
                } else if (!feature.isEnabled()) {
                    debugLog("'" + group.id() + "." + feature.id() + "' is turned off in the config");
                }
            }
        }
        Log.info("IrisAdditions v" + version + " initialized successfully on " + platform.loader() + ".");
    }
}
