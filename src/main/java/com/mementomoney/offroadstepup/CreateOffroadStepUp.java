package com.mementomoney.offroadstepup;

import com.mementomoney.offroadstepup.stuff.BlockEntitiesRegister;
import com.mementomoney.offroadstepup.stuff.BlocksRegister;
import com.mementomoney.offroadstepup.stuff.ItemsRegister;
import com.mementomoney.offroadstepup.stuff.NaRoPartialModels;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.minecraft.resources.ResourceLocation;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;


@Mod(CreateOffroadStepUp.MODID)
public class CreateOffroadStepUp {
    public static final String MODID = "offroadstepup";

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID);

    public CreateOffroadStepUp(IEventBus modEventBus, ModContainer modContainer) {

        BlocksRegister.register();
        BlockEntitiesRegister.register();

        ItemsRegister.register();

        REGISTRATE.registerEventListeners(modEventBus);

        NaRoPartialModels.init();

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public static ResourceLocation path(String path) {
        return ResourceLocation.tryBuild(MODID, path);
    }
}
