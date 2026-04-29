package dev.tuxebro.create_bright_ponders.config;

import net.createmod.catnip.config.ConfigBase;
import org.jetbrains.annotations.NotNull;

public class ClientConfig extends ConfigBase {
    public final ConfigGroup client =
            group(0, "client", "Client Config");

    public final ConfigBool fullBrightEnabled =
            b(true, "fullBrightEnabled", Comments.fullBrightEnabled);

    @Override @NotNull
    public String getName() {
        return "client";
    }

    private static class Comments {
        private static final String[] fullBrightEnabled = {
                "Enables Full Bright and removes block shading on Ponders.",
        };
    }
}
