package com.spaceagle17.irisadditions.iris;

import net.irisshaders.iris.Iris;
import net.irisshaders.iris.config.IrisConfig;

public final class IrisHelper {
    private IrisHelper() {}

    public static boolean areIrisDebugOptionsEnabled() {
        IrisConfig config = Iris.getIrisConfig();
        return config != null && config.areDebugOptionsEnabled();
    }
}
