package com.shiver.moyus_buildling;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.shiver.moyus_buildling.block.ModBlocks;

public class ModCreativeTab extends CreativeTabs {

    public ModCreativeTab() {
        super(Tags.MOD_ID);
    }

    @Override
    public ItemStack createIcon() {
        return new ItemStack(ModBlocks.deepslate_bricks);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public boolean hasSearchBar() {
        return false;
    }
}
