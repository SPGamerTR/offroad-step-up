package com.mementomoney.offroadstepup.stuff;

import com.mementomoney.offroadstepup.components.CustomTireLike;
import com.simibubi.create.foundation.data.AssetLookup;
import com.tterrag.registrate.util.entry.ItemEntry;
import dev.ryanhcode.offroad.content.items.tire.TireItem;
import dev.ryanhcode.offroad.index.OffroadDataComponents;
import net.minecraft.world.item.Item;

import static com.mementomoney.offroadstepup.CreateOffroadStepUp.REGISTRATE;

public class ItemsRegister {

    public static final ItemEntry<TireItem> TINY_TIRE =
            REGISTRATE.item("tiny_tire", TireItem::new)
                    .properties(x -> x
                            .component(OffroadDataComponents.TIRE, CustomTireLike.TINY_TIRE))
                    .model(AssetLookup.itemModelWithPartials())
                    .register();

//    public static final ItemEntry<Item> STICK_TWO =
//            REGISTRATE.item("stick_two", Item::new)
//                    .properties(x -> x
//                            .component(OffroadDataComponents.TIRE, CustomTireLike.TINY_TIRE))
//                    .register();

    public static void register() {
    }
}
