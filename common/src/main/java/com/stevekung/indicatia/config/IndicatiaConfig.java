package com.stevekung.indicatia.config;

import com.google.gson.FieldNamingPolicy;
import com.stevekung.indicatia.Indicatia;

import net.minecraft.network.chat.Component;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import dev.isxander.yacl3.platform.YACLPlatform;

public class IndicatiaConfig
{
    public static final ConfigClassHandler<IndicatiaConfig> HANDLER = ConfigClassHandler.createBuilder(IndicatiaConfig.class)
            .id(Indicatia.id("config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .appendGsonBuilder(builder -> builder.setFieldNamingPolicy(FieldNamingPolicy.IDENTITY))
                    .setPath(YACLPlatform.getConfigDir().resolve("indicatia.json"))
                    .build())
            .build();

    static
    {
        HANDLER.load();
    }

    public static YetAnotherConfigLib build()
    {
        return YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("config.indicatia.title"))
                .category(general())
                .save(HANDLER::save)
                .build();
    }

    public static ConfigCategory general()
    {
        return ConfigCategory.createBuilder().name(Component.translatable("config.category.indicatia.general.title"))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.enableAlternateChatKey"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.enableAlternateChatKey.tooltip")))
                        .binding(
                                HANDLER.defaults().enableAlternateChatKey,
                                () -> HANDLER.instance().enableAlternateChatKey,
                                val -> HANDLER.instance().enableAlternateChatKey = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.displayPotionDurationOnTopRightPotionHUD"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.displayPotionDurationOnTopRightPotionHUD.tooltip")))
                        .binding(
                                HANDLER.defaults().displayPotionDurationOnTopRightPotionHUD,
                                () -> HANDLER.instance().displayPotionDurationOnTopRightPotionHUD,
                                val -> HANDLER.instance().displayPotionDurationOnTopRightPotionHUD = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.confirmationOnDisconnect"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.confirmationOnDisconnect.tooltip")))
                        .binding(
                                HANDLER.defaults().confirmationOnDisconnect,
                                () -> HANDLER.instance().confirmationOnDisconnect,
                                val -> HANDLER.instance().confirmationOnDisconnect = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.enableEnchantedRenderingOnSkulls"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.enableEnchantedRenderingOnSkulls.tooltip")))
                        .binding(
                                HANDLER.defaults().enableEnchantedRenderingOnSkulls,
                                () -> HANDLER.instance().enableEnchantedRenderingOnSkulls,
                                val -> HANDLER.instance().enableEnchantedRenderingOnSkulls = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.enableEnchantedRenderingOnAllBlockEntities"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.enableEnchantedRenderingOnAllBlockEntities.tooltip")))
                        .binding(
                                HANDLER.defaults().enableEnchantedRenderingOnAllBlockEntities,
                                () -> HANDLER.instance().enableEnchantedRenderingOnAllBlockEntities,
                                val -> HANDLER.instance().enableEnchantedRenderingOnAllBlockEntities = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.enableReloadResourcesButton"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.enableReloadResourcesButton.tooltip")))
                        .binding(
                                HANDLER.defaults().enableReloadResourcesButton,
                                () -> HANDLER.instance().enableReloadResourcesButton,
                                val -> HANDLER.instance().enableReloadResourcesButton = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.saveLastSearchInRecipeBook"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.saveLastSearchInRecipeBook.tooltip")))
                        .binding(
                                HANDLER.defaults().saveLastSearchInRecipeBook,
                                () -> HANDLER.instance().saveLastSearchInRecipeBook,
                                val -> HANDLER.instance().saveLastSearchInRecipeBook = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("config.option.indicatia.general.phantomIndicator"))
                        .description(OptionDescription.of(Component.translatable("config.option.indicatia.general.phantomIndicator.tooltip")))
                        .binding(
                                HANDLER.defaults().phantomIndicator,
                                () -> HANDLER.instance().phantomIndicator,
                                val -> HANDLER.instance().phantomIndicator = val
                        )
                        .controller(BooleanControllerBuilder::create)
                        .build()
                )
                .build();
    }

    @SerialEntry
    public boolean enableAlternateChatKey = true;

    @SerialEntry
    public boolean displayPotionDurationOnTopRightPotionHUD = true;

    @SerialEntry
    public boolean confirmationOnDisconnect = true;

    @SerialEntry
    public boolean enableEnchantedRenderingOnSkulls = true;

    @SerialEntry
    public boolean enableEnchantedRenderingOnAllBlockEntities = true;

    @SerialEntry
    public boolean enableReloadResourcesButton = true;

    @SerialEntry
    public boolean saveLastSearchInRecipeBook = true;

    @SerialEntry
    public boolean phantomIndicator = true;
}