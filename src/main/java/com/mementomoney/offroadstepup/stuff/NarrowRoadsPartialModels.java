package com.mementomoney.offroadstepup.stuff;

import com.mementomoney.offroadstepup.CreateOffroadStepUp;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;

public class NarrowRoadsPartialModels {
    public static final PartialModel TINY_TIRE = item("tiny_tire/tiny_tire_mounted");
    public static final PartialModel COMPACT_TELE_OUTER = block("compact_wheel_mount_parts/tele_outer");
    public static final PartialModel COMPACT_TELE_INNER = block("compact_wheel_mount_parts/tele_inner");
    public static final PartialModel COMPACT_TELE_MOUNT = block("compact_wheel_mount_parts/mount");
    public static final PartialModel COMPACT_SPRING_UPPER = block("compact_wheel_mount_parts/spring_upper");
    public static final PartialModel COMPACT_SPRING_MIDDLE = block("compact_wheel_mount_parts/spring_middle");
    public static final PartialModel COMPACT_SPRING_LOWER = block("compact_wheel_mount_parts/spring_lower");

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
