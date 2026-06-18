package com.shiver.moyus_buildling.block;

import com.shiver.moyus_buildling.MoyusBuildling;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockDeepslate extends Block {

    public BlockDeepslate(String name) {
        super(Material.ROCK);
        this.setTranslationKey(name);
        this.setRegistryName(name);
        this.setCreativeTab(MoyusBuildling.CREATIVE_TAB);
        this.setHardness(3.0F);
        this.setResistance(6.0F);
        this.setSoundType(SoundType.STONE);
    }
}
