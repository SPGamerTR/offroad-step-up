package com.mementomoney.offroadstepup;

import com.mementomoney.offroadstepup.additions.centered_wheel_mount.CenteredWheelMountRenderer;
import com.mementomoney.offroadstepup.additions.compact_wheel_mount.CompactWheelMountRenderer;
import com.mementomoney.offroadstepup.additions.lateral_wheel_mount.LateralWheelMountRenderer;
import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = CreateOffroadStepUp.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = CreateOffroadStepUp.MODID, value = Dist.CLIENT)
public class CreateOffroadStepUpClient {
    public CreateOffroadStepUpClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // This forces Minecraft to draw the suspension and wheel, even without Flywheel visuals
        event.registerBlockEntityRenderer(
                BlockEntitiesRegister.COMPACT_WHEEL_MOUNT.get(),
                CompactWheelMountRenderer::new
        );

        event.registerBlockEntityRenderer(
                BlockEntitiesRegister.LATERAL_WHEEL_MOUNT.get(),
                LateralWheelMountRenderer::new
        );

        event.registerBlockEntityRenderer(
                BlockEntitiesRegister.CENTERED_WHEEL_MOUNT.get(),
                CenteredWheelMountRenderer::new
        );
    }
}
