package cn.haojingblock.datagen;

import cn.haojingblock.datagen.utils.LocalizedText;
import cn.haojingblock.registry.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModLangProvider extends FabricLanguageProvider {

    // 所有翻译集中在这里：方块、物品、纯文本都可以混在一起
    private static final List<LocalizedText> ENTRIES = List.of(
            LocalizedText.of(ModBlocks.BREAKABLE_LIGHT_BLOCK,"Breakable Light","可破坏的光源方块"),

            //LocalizedText.of(ModItems.SOME_ITEM, "Some Item", "某个物品"),
            LocalizedText.raw(
                    "modmenu.nameTranslation.block_expansion",
                    "Haojing Block Expansion",
                    "镐京方块拓展"
            ),
            LocalizedText.raw(
                    "modmenu.summaryTranslation.block_expansion",
                    "Adds more functional blocks.",
                    "添加了更多功能方块。"
            ),
            LocalizedText.raw(
                    "modmenu.descriptionTranslation.block_expansion",
                    "Haojing Block Expansion is a mod that introduces" +
                            " various practical and decorative blocks, starting with the breakable light block.",
                    "镐京方块扩展是一个添加各类实用与装饰方块的模组，目前已包含可破坏光源方块。"
            )
    );

    private final String languageCode;

    public ModLangProvider(FabricDataOutput output,
                           CompletableFuture<HolderLookup.Provider> registryLookup,
                           String languageCode) {
        super(output, languageCode, registryLookup);
        this.languageCode = languageCode;
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder builder) {
        for (LocalizedText entry : ENTRIES) {
            String text = switch (languageCode) {
                case "en_us" -> entry.enUs();
                case "zh_cn" -> entry.zhCn();
                default -> null;
            };
            if (text != null) {
                builder.add(entry.key(), text);
            }
        }
    }

    public static List<String> supportedLanguages() {
        return List.of("en_us", "zh_cn");
    }
}