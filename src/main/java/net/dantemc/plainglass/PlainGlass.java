package net.dantemc.plainglass;

import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

import static net.minecraft.world.item.Items.BLACK_STAINED_GLASS;
import static net.minecraft.world.item.Items.PINK_STAINED_GLASS;

@Mod(PlainGlass.MODID)
public class PlainGlass {

    public static final String MODID = "plain_glass";

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(MODID);

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(MODID);

    // Creative Tab

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.COLORED_BLOCKS) {
            return;
        }

        ItemStack previous = PINK_STAINED_GLASS.getDefaultInstance();

        for (DyeColor color : CREATIVE_ORDER) {
            ItemStack plainGlass =
                    PLAIN_GLASS_ITEMS.get(color).get().getDefaultInstance();

            event.insertAfter(
                    previous,
                    plainGlass,
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );

            previous = plainGlass;
        }
    }

    // Blocks

    public static final Map<DyeColor, DeferredBlock<StainedGlassBlock>> PLAIN_GLASS = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            PLAIN_GLASS.put(
                    color,
                    BLOCKS.register(
                            color.getName() + "_stained_plain_glass",
                            () -> new StainedGlassBlock(
                                    color,
                                    BlockBehaviour.Properties.ofFullCopy(
                                            getVanillaGlass(color)
                                    )
                            )
                    )
            );
        }
    }

    // Items
    public static final Map<DyeColor, DeferredItem<BlockItem>> PLAIN_GLASS_ITEMS =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_stained_plain_glass";

            PLAIN_GLASS_ITEMS.put(
                    color,
                    ITEMS.registerSimpleBlockItem(
                            name,
                            PLAIN_GLASS.get(color)
                    )
            );
        }
    }

    //helpers

    private static Block getVanillaGlass(DyeColor color) {
        return switch (color) {
            case WHITE -> Blocks.WHITE_STAINED_GLASS;
            case ORANGE -> Blocks.ORANGE_STAINED_GLASS;
            case MAGENTA -> Blocks.MAGENTA_STAINED_GLASS;
            case LIGHT_BLUE -> Blocks.LIGHT_BLUE_STAINED_GLASS;
            case YELLOW -> Blocks.YELLOW_STAINED_GLASS;
            case LIME -> Blocks.LIME_STAINED_GLASS;
            case PINK -> Blocks.PINK_STAINED_GLASS;
            case GRAY -> Blocks.GRAY_STAINED_GLASS;
            case LIGHT_GRAY -> Blocks.LIGHT_GRAY_STAINED_GLASS;
            case CYAN -> Blocks.CYAN_STAINED_GLASS;
            case PURPLE -> Blocks.PURPLE_STAINED_GLASS;
            case BLUE -> Blocks.BLUE_STAINED_GLASS;
            case BROWN -> Blocks.BROWN_STAINED_GLASS;
            case GREEN -> Blocks.GREEN_STAINED_GLASS;
            case RED -> Blocks.RED_STAINED_GLASS;
            case BLACK -> Blocks.BLACK_STAINED_GLASS;
        };
    }

    private static final DyeColor[] CREATIVE_ORDER = {
            DyeColor.WHITE,
            DyeColor.LIGHT_GRAY,
            DyeColor.GRAY,
            DyeColor.BLACK,
            DyeColor.BROWN,
            DyeColor.RED,
            DyeColor.ORANGE,
            DyeColor.YELLOW,
            DyeColor.LIME,
            DyeColor.GREEN,
            DyeColor.CYAN,
            DyeColor.LIGHT_BLUE,
            DyeColor.BLUE,
            DyeColor.PURPLE,
            DyeColor.MAGENTA,
            DyeColor.PINK
    };

    public PlainGlass(IEventBus modEventBus, ModContainer modContainer) {

        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(PlainGlassData::gatherData);
    }

    public static void gatherData(GatherDataEvent event) {
        PlainGlassData.gatherData(event);
    }
}