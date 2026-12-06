package cn.haojingblock.datagen.utils;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/**
 * 通用本地化条目：持有翻译键与两种语言的译文。
 * 调用方通过 of(...) 静态工厂来创建，不关心键的生成细节。
 */
public record LocalizedText(String key, String enUs, String zhCn) {
    // 方块
    public static LocalizedText of(Block block, String enUs, String zhCn) {
        return new LocalizedText(block.getDescriptionId(), enUs, zhCn);
    }
    // 物品
    public static LocalizedText of(Item item, String enUs, String zhCn) {
        return new LocalizedText(item.getDescriptionId(), enUs, zhCn);
    }
    // 纯文本（自定义翻译键）
    public static LocalizedText raw(String key, String enUs, String zhCn) {
        return new LocalizedText(key, enUs, zhCn);
    }
}