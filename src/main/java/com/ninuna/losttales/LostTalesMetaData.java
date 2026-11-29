package com.ninuna.losttales;

public class LostTalesMetaData {

    // build.gradle fills in @VERSION@ from the git tags.
    public static final String
            MOD_ID = "losttales",
            MOD_NAME = "Ainulindalë: Lost Tales",
            MOD_VERSION = "@VERSION@ for Minecraft 1.7.10",
            MOD_DEPENDENCIES = "required-after:lotr@[Update v36.15 for Minecraft 1.7.10,); required-after:geckolib3@[3.0.40,)",
            MC_VERSION = "1.7.10",

            CLIENT_PROXY_CLASS = "com.ninuna.losttales.proxy.LostTalesClientProxy",
            SERVER_PROXY_CLASS = "com.ninuna.losttales.proxy.LostTalesServerProxy";
}
