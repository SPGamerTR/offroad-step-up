package com.mementomoney.offroadstepup.stuff;

import com.mementomoney.offroadstepup.components.CustomTireLike;
import com.simibubi.create.foundation.data.AssetLookup;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.ryanhcode.offroad.content.items.tire.TireItem;
import dev.ryanhcode.offroad.index.OffroadDataComponents;

import static com.mementomoney.offroadstepup.CreateOffroadStepUp.REGISTRATE;

public class ItemsRegister {

    public static final ItemEntry<TireItem> TINY_TIRE =
            REGISTRATE.item("tiny_tire", TireItem::new)
                    .properties(x -> x.component(OffroadDataComponents.TIRE, CustomTireLike.TINY_TIRE))
                    .model(AssetLookup.itemModelWithPartials())
                    .register();

    public static void register() {
    }
}
