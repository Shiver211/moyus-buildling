package com.shiver.moyus_buildling.block;

import com.shiver.moyus_buildling.MoyusBuildling;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.Block;

public class BlockDeepslateStairs extends BlockStairs {

    public BlockDeepslateStairs(String name, Block modelBlock) {
        super(modelBlock.getDefaultState());
        this.setTranslationKey(name);
        this.setRegistryName(name);
        this.setCreativeTab(MoyusBuildling.CREATIVE_TAB);
        this.useNeighborBrightness = true;
    }
}
