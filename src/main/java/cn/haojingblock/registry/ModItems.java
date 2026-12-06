package cn.haojingblock.registry;

import cn.haojingblock.HaojingBlockExpansion;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static void initialize() {}

    public static <T extends Item> T register(String name,
                                              Function<Item.Properties, T> itemFactory,
                                              Item.Properties settings) {
        ResourceKey<Item> itemKey = keyOfItem(name);
        T item = itemFactory.apply(settings.setId(itemKey));
        return Registry.register(BuiltInRegistries.ITEM, itemKey, item);
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                HaojingBlockExpansion.id(name)
        );
    }
}
