package at.tugraz.lsystem;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import at.tugraz.lsystem.lsysvar.LSysVarBlockEntityRender;
import at.tugraz.lsystem.lsysvar.LSysVarRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = LSysFractals.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = LSysFractals.MODID, value = Dist.CLIENT)
public class LSysFractalsClient {
    private static final DependentDeferredRegister.BlockEntityRenderers BE_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(LSysFractals.MODID);

    static {
        BE_RENDERERS.registerRenderer(LSysVarRegistry.LSYS_VAR_BLOCK_ENTITY, LSysVarBlockEntityRender::new);
    }

    public LSysFractalsClient(ModContainer container, IEventBus modEventBus) {
        BE_RENDERERS.register(modEventBus);
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        LSysFractals.LOGGER.info("HELLO FROM CLIENT SETUP");
        LSysFractals.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
