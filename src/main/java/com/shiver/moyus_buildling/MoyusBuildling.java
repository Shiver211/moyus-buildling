package com.shiver.moyus_buildling;

import com.shiver.moyus_buildling.block.ModBlocks;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION)
public class MoyusBuildling {

    public static final Logger LOGGER = LogManager.getLogger(Tags.MOD_NAME);
    public static final ModCreativeTab CREATIVE_TAB = new ModCreativeTab();

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        LOGGER.info("{} is loaded!", Tags.MOD_NAME);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        registerSmeltingRecipes();
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
    }

    private void registerSmeltingRecipes() {
        GameRegistry.addSmelting(
            new ItemStack(ModBlocks.deepslate_bricks),
            new ItemStack(ModBlocks.cracked_deepslate_bricks),
            0.1F
        );
        GameRegistry.addSmelting(
            new ItemStack(ModBlocks.deepslate_tiles),
            new ItemStack(ModBlocks.cracked_deepslate_tiles),
            0.1F
        );
    }
}
