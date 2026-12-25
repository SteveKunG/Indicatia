package com.stevekung.indicatia;

import com.stevekung.indicatia.config.IndicatiaConfig;
import com.stevekung.indicatia.utils.FlashbackHelper;
import com.stevekung.indicatia.utils.Platform;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.Stats;

public class Indicatia
{
    public static final String MOD_ID = "indicatia";
    public static KeyMapping KEY_ALT_OPEN_CHAT;
    public static final IndicatiaConfig CONFIG = IndicatiaConfig.HANDLER.instance();

    public static final boolean isFlashbackLoaded = Platform.isModLoaded("flashback");
    private static final WidgetSprites RELOAD_BUTTON_SPRITES = new WidgetSprites(id("widget/reload"), id("widget/reload_highlighted"));
    private static final Component RELOAD_COMPONENT = Component.translatable("menu.reload_resources");
    private static final Identifier PHANTOM_INDICATOR_SPRITE = Indicatia.id("hud/phantom_indicator");
    private static final Identifier PHANTOM_INDICATOR_OVERLAY_SPRITE = Indicatia.id("hud/phantom_indicator_overlay");

    public static String lastSearchStatic = "";

    public static boolean canAddReloadButton(Screen screen)
    {
        return Indicatia.CONFIG.enableReloadResourcesButton && screen instanceof PackSelectionScreen && screen.getTitle().equals(Component.translatable("resourcePack.title"));
    }

    public static ImageButton getReloadResourcesButton(Screen screen, Minecraft minecraft)
    {
        var imageButton = new ImageButton(20, 20, RELOAD_BUTTON_SPRITES, _ -> minecraft.reloadResourcePacks(), Indicatia.RELOAD_COMPONENT);
        imageButton.setTooltip(Tooltip.create(RELOAD_COMPONENT));
        Indicatia.repositionReloadResourcesButton(imageButton, screen);
        return imageButton;
    }

    public static void repositionReloadResourcesButton(ImageButton imageButton, Screen screen)
    {
        imageButton.setPosition(screen.width / 2 + 155, screen.height - 26);
    }

    public static void tickPhantomIndicator(Minecraft minecraft)
    {
        if (Indicatia.CONFIG.phantomIndicator && !minecraft.isPaused() && minecraft.player != null && minecraft.player.tickCount % 1200 == 0)
        {
            Indicatia.requestStats(minecraft);
        }
    }

    public static void requestStats(Minecraft minecraft)
    {
        var connection = minecraft.getConnection();

        if (connection != null)
        {
            connection.send(new ServerboundClientCommandPacket(ServerboundClientCommandPacket.Action.REQUEST_STATS));
        }
    }

    public static void renderPhantomIndicator(GuiGraphicsExtractor guiGraphics, Minecraft minecraft)
    {
        if (Indicatia.CONFIG.phantomIndicator && (FlashbackHelper.isShowHotbar() || minecraft.gameMode.canHurtPlayer()))
        {
            var width = guiGraphics.guiWidth() / 2;
            var timeSinceRest = minecraft.player.getStats().getValue(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));
            var phantomStartSpawnTick = 72000;
            var textureSize = 18;
            var v = textureSize - (int) (textureSize * (1.0F - (float) Math.min(timeSinceRest, phantomStartSpawnTick) / phantomStartSpawnTick));

            guiGraphics.blitSprite(GuiPipeline.TEXTURED, PHANTOM_INDICATOR_SPRITE, textureSize, textureSize, 0, textureSize - v, width - 120, guiGraphics.guiHeight() - 28 - v, textureSize, v);
            guiGraphics.blitSprite(GuiPipeline.TEXTURED, PHANTOM_INDICATOR_OVERLAY_SPRITE, textureSize, textureSize, 0, 0, width - 120, guiGraphics.guiHeight() - 46, textureSize, textureSize);
        }
    }

    public static Identifier id(String path)
    {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}