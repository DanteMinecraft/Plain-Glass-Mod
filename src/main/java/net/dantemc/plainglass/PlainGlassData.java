package net.dantemc.plainglass;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class PlainGlassData {

    public static void gatherData(GatherDataEvent event) {

        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(
                event.includeClient(),
                new BlockStates(output, existingFileHelper)
        );
    }

    private static class BlockStates extends BlockStateProvider {

        public BlockStates(
                PackOutput output,
                ExistingFileHelper existingFileHelper
        ) {
            super(output, PlainGlass.MODID, existingFileHelper);
        }

        @Override
        protected void registerStatesAndModels() {

            for (DyeColor color : DyeColor.values()) {
                String name = color.getName() + "_stained_plain_glass";

                var model = models()
                        .cubeAll(
                                name,
                                modLoc("block/" + name)
                        )
                        .renderType("translucent");

                simpleBlockWithItem(
                        PlainGlass.PLAIN_GLASS.get(color).get(),
                        model
                );
            }
        }
    }
}