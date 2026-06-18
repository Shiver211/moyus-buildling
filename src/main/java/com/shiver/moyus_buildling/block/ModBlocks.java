package com.shiver.moyus_buildling.block;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSlab;
import net.minecraft.block.BlockSlab;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.shiver.moyus_buildling.Tags;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public class ModBlocks {

    // Base blocks
    public static Block deepslate;
    public static Block cobbled_deepslate;
    public static Block polished_deepslate;
    public static Block deepslate_bricks;
    public static Block deepslate_tiles;
    public static Block chiseled_deepslate;
    public static Block cracked_deepslate_bricks;
    public static Block cracked_deepslate_tiles;

    // Stairs
    public static Block cobbled_deepslate_stairs;
    public static Block polished_deepslate_stairs;
    public static Block deepslate_brick_stairs;
    public static Block deepslate_tile_stairs;

    // Slabs (double slabs are needed for the half slabs)
    public static Block cobbled_deepslate_slab;
    public static Block cobbled_deepslate_double_slab;
    public static Block polished_deepslate_slab;
    public static Block polished_deepslate_double_slab;
    public static Block deepslate_brick_slab;
    public static Block deepslate_brick_double_slab;
    public static Block deepslate_tile_slab;
    public static Block deepslate_tile_double_slab;

    // Walls
    public static Block cobbled_deepslate_wall;
    public static Block polished_deepslate_wall;
    public static Block deepslate_brick_wall;
    public static Block deepslate_tile_wall;

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        // Base blocks
        deepslate = new BlockDeepslate("deepslate");
        cobbled_deepslate = new BlockDeepslate("cobbled_deepslate");
        polished_deepslate = new BlockDeepslate("polished_deepslate");
        deepslate_bricks = new BlockDeepslate("deepslate_bricks");
        deepslate_tiles = new BlockDeepslate("deepslate_tiles");
        chiseled_deepslate = new BlockDeepslate("chiseled_deepslate");
        cracked_deepslate_bricks = new BlockDeepslate("cracked_deepslate_bricks");
        cracked_deepslate_tiles = new BlockDeepslate("cracked_deepslate_tiles");

        // Stairs
        cobbled_deepslate_stairs = new BlockDeepslateStairs("cobbled_deepslate_stairs", cobbled_deepslate);
        polished_deepslate_stairs = new BlockDeepslateStairs("polished_deepslate_stairs", polished_deepslate);
        deepslate_brick_stairs = new BlockDeepslateStairs("deepslate_brick_stairs", deepslate_bricks);
        deepslate_tile_stairs = new BlockDeepslateStairs("deepslate_tile_stairs", deepslate_tiles);

        // Slabs
        cobbled_deepslate_slab = new BlockDeepslateSlab.Half("cobbled_deepslate_slab");
        cobbled_deepslate_double_slab = new BlockDeepslateSlab.Double("cobbled_deepslate_double_slab");
        polished_deepslate_slab = new BlockDeepslateSlab.Half("polished_deepslate_slab");
        polished_deepslate_double_slab = new BlockDeepslateSlab.Double("polished_deepslate_double_slab");
        deepslate_brick_slab = new BlockDeepslateSlab.Half("deepslate_brick_slab");
        deepslate_brick_double_slab = new BlockDeepslateSlab.Double("deepslate_brick_double_slab");
        deepslate_tile_slab = new BlockDeepslateSlab.Half("deepslate_tile_slab");
        deepslate_tile_double_slab = new BlockDeepslateSlab.Double("deepslate_tile_double_slab");

        // Walls
        cobbled_deepslate_wall = new BlockDeepslateWall("cobbled_deepslate_wall", cobbled_deepslate);
        polished_deepslate_wall = new BlockDeepslateWall("polished_deepslate_wall", polished_deepslate);
        deepslate_brick_wall = new BlockDeepslateWall("deepslate_brick_wall", deepslate_bricks);
        deepslate_tile_wall = new BlockDeepslateWall("deepslate_tile_wall", deepslate_tiles);

        // Register all blocks
        event.getRegistry().registerAll(
            deepslate,
            cobbled_deepslate,
            polished_deepslate,
            deepslate_bricks,
            deepslate_tiles,
            chiseled_deepslate,
            cracked_deepslate_bricks,
            cracked_deepslate_tiles,
            cobbled_deepslate_stairs,
            polished_deepslate_stairs,
            deepslate_brick_stairs,
            deepslate_tile_stairs,
            cobbled_deepslate_slab,
            cobbled_deepslate_double_slab,
            polished_deepslate_slab,
            polished_deepslate_double_slab,
            deepslate_brick_slab,
            deepslate_brick_double_slab,
            deepslate_tile_slab,
            deepslate_tile_double_slab,
            cobbled_deepslate_wall,
            polished_deepslate_wall,
            deepslate_brick_wall,
            deepslate_tile_wall
        );
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        // Register item blocks for all blocks
        event.getRegistry().registerAll(
            createItemBlock(deepslate),
            createItemBlock(cobbled_deepslate),
            createItemBlock(polished_deepslate),
            createItemBlock(deepslate_bricks),
            createItemBlock(deepslate_tiles),
            createItemBlock(chiseled_deepslate),
            createItemBlock(cracked_deepslate_bricks),
            createItemBlock(cracked_deepslate_tiles),
            createItemBlock(cobbled_deepslate_stairs),
            createItemBlock(polished_deepslate_stairs),
            createItemBlock(deepslate_brick_stairs),
            createItemBlock(deepslate_tile_stairs),
            createItemSlab(cobbled_deepslate_slab, (BlockSlab) cobbled_deepslate_slab, (BlockSlab) cobbled_deepslate_double_slab),
            createItemSlab(polished_deepslate_slab, (BlockSlab) polished_deepslate_slab, (BlockSlab) polished_deepslate_double_slab),
            createItemSlab(deepslate_brick_slab, (BlockSlab) deepslate_brick_slab, (BlockSlab) deepslate_brick_double_slab),
            createItemSlab(deepslate_tile_slab, (BlockSlab) deepslate_tile_slab, (BlockSlab) deepslate_tile_double_slab),
            createItemBlock(cobbled_deepslate_wall),
            createItemBlock(polished_deepslate_wall),
            createItemBlock(deepslate_brick_wall),
            createItemBlock(deepslate_tile_wall)
        );
    }

    private static ItemSlab createItemSlab(Block block, BlockSlab singleSlab, BlockSlab doubleSlab) {
        ItemSlab itemSlab = new ItemSlab(block, singleSlab, doubleSlab);
        itemSlab.setRegistryName(block.getRegistryName());
        return itemSlab;
    }

    private static ItemBlock createItemBlock(Block block) {
        ItemBlock itemBlock = new ItemBlock(block);
        itemBlock.setRegistryName(block.getRegistryName());
        return itemBlock;
    }
}
