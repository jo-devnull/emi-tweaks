package github.jodevnull.emitweaks;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(EmiTweaks.MODID)
public class EmiTweaks
{
    public static final String MODID = "emi_tweaks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public EmiTweaks(FMLJavaModLoadingContext context) {
        final var modEventBus = context.getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Common setup");
    }
}
