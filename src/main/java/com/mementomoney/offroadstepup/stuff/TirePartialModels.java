package com.mementomoney.offroadstepup.stuff;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public class TirePartialModels {
    private static final List<PartialModel> KEPT_ALIVE = new ArrayList<>();

    public static final PartialModel TINY_TIRE = register("item/tiny_tire/tiny_tire_mounted");

    private static PartialModel register(String path) {
        PartialModel model = PartialModel.of(ResourceLocation.fromNamespaceAndPath("offroadstepup", "item/tiny_tire/tiny_tire_mounted"));
        KEPT_ALIVE.add(model);
        return model;
    }

    public static void init() {}
}
