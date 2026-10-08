package com.mementomoney.offroadstepup;

import com.mementomoney.offroadstepup.compat.create_avionics.CreateAvionicsCompat;
import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import com.mementomoney.offroadstepup.stuff.BlocksRegister;
import com.mementomoney.offroadstepup.stuff.ItemsRegister;
import com.mementomoney.offroadstepup.stuff.NarrowRoadsPartialModels;
import com.simibubi.create.foundation.data.CreateRegistrate;
import dev.simulated_team.simulated.registrate.SimulatedRegistrate;
import dev.simulated_team.simulated.service.SimPlatformService;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

import static com.mementomoney.offroadstepup.stuff.BlocksRegister.*;
import static com.mementomoney.offroadstepup.stuff.ItemsRegister.TINY_TIRE;

@Mod(CreateOffroadStepUp.MODID)
public class CreateOffroadStepUp {
    public static final String MODID = "offroadstepup";

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID).defaultCreativeTab((ResourceKey<CreativeModeTab>) null);

    public CreateOffroadStepUp(IEventBus modEventBus, ModContainer modContainer) {
        BlocksRegister.register();
        BlockEntitiesRegister.register();

        ItemsRegister.register();

        REGISTRATE.registerEventListeners(modEventBus);

        NarrowRoadsPartialModels.init();

        // Creative Inventory putting and sorting
        SimulatedRegistrate.TAB_ITEMS.add(COMPACT_WHEEL_MOUNT_BLOCK::asItem);
        SimulatedRegistrate.TAB_ITEMS.add(LATERAL_WHEEL_MOUNT_BLOCK::asItem);
        SimulatedRegistrate.TAB_ITEMS.add(CENTERED_WHEEL_MOUNT_BLOCK::asItem);
        SimulatedRegistrate.TAB_ITEMS.add(TINY_TIRE::asItem);

        SimulatedRegistrate.ITEM_TO_SECTION.put(
                ResourceLocation.fromNamespaceAndPath(CreateOffroadStepUp.MODID, "compact_wheel_mount"),
                ResourceLocation.fromNamespaceAndPath("offroad", "offroad")
        );
        SimulatedRegistrate.ITEM_TO_SECTION.put(
                ResourceLocation.fromNamespaceAndPath(CreateOffroadStepUp.MODID, "lateral_wheel_mount"),
                ResourceLocation.fromNamespaceAndPath("offroad", "offroad")
        );
        SimulatedRegistrate.ITEM_TO_SECTION.put(
                ResourceLocation.fromNamespaceAndPath(CreateOffroadStepUp.MODID, "centered_wheel_mount"),
                ResourceLocation.fromNamespaceAndPath("offroad", "offroad")
        );
        SimulatedRegistrate.ITEM_TO_SECTION.put(
                ResourceLocation.fromNamespaceAndPath(CreateOffroadStepUp.MODID, "tiny_tire"),
                ResourceLocation.fromNamespaceAndPath("offroad", "offroad")
        );

        // Mod compatibilities

        //Create Avionics & CC: Tweaked
        if (SimPlatformService.INSTANCE.isLoaded("create_avionics")) {
            CreateAvionicsCompat.init();
        }

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public static ResourceLocation path(String path) {
        return ResourceLocation.tryBuild(MODID, path);
    }
}
