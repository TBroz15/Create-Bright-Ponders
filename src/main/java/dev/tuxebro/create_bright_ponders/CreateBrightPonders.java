package dev.tuxebro.create_bright_ponders;

import com.mojang.logging.LogUtils;
import dev.tuxebro.create_bright_ponders.config.Config;
import dev.tuxebro.create_bright_ponders.config.ScreenManager;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateBrightPonders.MOD_ID)
public class CreateBrightPonders {
    public static final String MOD_ID = "create_bright_ponders";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateBrightPonders(IEventBus modEventBus, ModContainer modContainer, Dist dist) {
        LOGGER.info("hi brochacho, full bright for ponders is on (hopefully)");

        Config.register(modContainer);

        if (dist == Dist.CLIENT) {
            ScreenManager.registerConfigScreen(modContainer);
        }
    }
}
