package com.mementomoney.offroadstepup.components;

import com.mementomoney.offroadstepup.CreateOffroadStepUp;
import dev.ryanhcode.offroad.Offroad;
import dev.ryanhcode.offroad.content.components.TireLike;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

public class CustomTireLike {

    //public static final TireLike TINY_TIRE = new TireLike(9.0f / 16.0f, ResourceLocation.fromNamespaceAndPath("offroadstepup", "item/stick_three/stick_three"));
    public static final TireLike TINY_TIRE =
            new TireLike(9.0f / 16.0f, new Vec3(90,0,0), new Vec3(0, -0.5, 0),
                    ResourceLocation.fromNamespaceAndPath("offroadstepup", "item/tiny_tire/tiny_tire_mounted"));
}
