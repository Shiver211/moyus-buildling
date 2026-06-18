package com.shiver.moyus_buildling.block;

import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.shiver.moyus_buildling.Tags;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = Tags.MOD_ID)
public class ModModelManager {

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        registerModel(ModBlocks.deepslate);
        registerModel(ModBlocks.cobbled_deepslate);
        registerModel(ModBlocks.polished_deepslate);
        registerModel(ModBlocks.deepslate_bricks);
        registerModel(ModBlocks.deepslate_tiles);
        registerModel(ModBlocks.chiseled_deepslate);
        registerModel(ModBlocks.cracked_deepslate_bricks);
        registerModel(ModBlocks.cracked_deepslate_tiles);
        registerModel(ModBlocks.cobbled_deepslate_stairs);
        registerModel(ModBlocks.polished_deepslate_stairs);
        registerModel(ModBlocks.deepslate_brick_stairs);
        registerModel(ModBlocks.deepslate_tile_stairs);

        registerSlabModel(ModBlocks.cobbled_deepslate_slab, ModBlocks.cobbled_deepslate_double_slab);
        registerSlabModel(ModBlocks.polished_deepslate_slab, ModBlocks.polished_deepslate_double_slab);
        registerSlabModel(ModBlocks.deepslate_brick_slab, ModBlocks.deepslate_brick_double_slab);
        registerSlabModel(ModBlocks.deepslate_tile_slab, ModBlocks.deepslate_tile_double_slab);

        registerModel(ModBlocks.cobbled_deepslate_wall);
        registerModel(ModBlocks.polished_deepslate_wall);
        registerModel(ModBlocks.deepslate_brick_wall);
        registerModel(ModBlocks.deepslate_tile_wall);
    }

    private static void registerSlabModel(Block slab, Block doubleSlab) {
        ModelLoader.setCustomStateMapper(slab, new StateMap.Builder().ignore(BlockDeepslateSlab.VARIANT).build());
        ModelLoader.setCustomStateMapper(doubleSlab, new StateMap.Builder().ignore(BlockDeepslateSlab.VARIANT).build());
        registerModel(slab);
    }

    private static void registerModel(Block block) {
        ModelLoader.setCustomModelResourceLocation(
            Item.getItemFromBlock(block),
            0,
            new ModelResourceLocation(block.getRegistryName(), "inventory")
        );
    }
}
