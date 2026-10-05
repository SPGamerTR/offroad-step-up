package com.mementomoney.offroadstepup.stuff;

import com.mementomoney.offroadstepup.CreateOffroadStepUp;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;

public class NaRoPartialModels {

    public static final PartialModel
            TINY_TIRE = item("tiny_tire/tiny_tire_mounted");

    private static PartialModel block(final String path) {
        return PartialModel.of(CreateOffroadStepUp.path("block/" + path));
    }
    private static PartialModel entity(final String path) {
        return PartialModel.of(CreateOffroadStepUp.path("entity/" + path));
    }
    private static PartialModel item(final String path) {
        return PartialModel.of(CreateOffroadStepUp.path("item/" + path));
    }

    public static void init() {}
}
