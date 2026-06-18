package com.shiver.moyus_buildling.block;

import com.shiver.moyus_buildling.MoyusBuildling;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class BlockDeepslateWall extends Block {

    public static final PropertyBool UP = PropertyBool.create("up");
    public static final PropertyBool NORTH = PropertyBool.create("north");
    public static final PropertyBool SOUTH = PropertyBool.create("south");
    public static final PropertyBool EAST = PropertyBool.create("east");
    public static final PropertyBool WEST = PropertyBool.create("west");

    private static final AxisAlignedBB[] AABB_BY_INDEX = new AxisAlignedBB[] {
        new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 0.75),
        new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.0, 1.0),
        new AxisAlignedBB(0.0, 0.0, 0.25, 0.75, 1.0, 0.75),
        new AxisAlignedBB(0.0, 0.0, 0.25, 0.75, 1.0, 1.0),
        new AxisAlignedBB(0.25, 0.0, 0.0, 0.75, 1.0, 0.75),
        new AxisAlignedBB(0.3125, 0.0, 0.0, 0.6875, 0.875, 1.0),
        new AxisAlignedBB(0.0, 0.0, 0.0, 0.75, 1.0, 0.75),
        new AxisAlignedBB(0.0, 0.0, 0.0, 0.75, 1.0, 1.0),
        new AxisAlignedBB(0.25, 0.0, 0.25, 1.0, 1.0, 0.75),
        new AxisAlignedBB(0.25, 0.0, 0.25, 1.0, 1.0, 1.0),
        new AxisAlignedBB(0.0, 0.0, 0.25, 1.0, 1.0, 0.75),
        new AxisAlignedBB(0.0, 0.0, 0.25, 1.0, 1.0, 1.0),
        new AxisAlignedBB(0.25, 0.0, 0.0, 1.0, 1.0, 0.75),
        new AxisAlignedBB(0.25, 0.0, 0.0, 1.0, 1.0, 1.0),
        new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.75),
        new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)
    };

    public BlockDeepslateWall(String name, Block modelBlock) {
        super(Material.ROCK);
        this.setTranslationKey(name);
        this.setRegistryName(name);
        this.setCreativeTab(MoyusBuildling.CREATIVE_TAB);
        this.setHardness(modelBlock.getDefaultState().getBlockHardness(null, BlockPos.ORIGIN));
        this.setResistance(modelBlock.getDefaultState().getBlockHardness(null, BlockPos.ORIGIN) * 5.0F / 3.0F);
        this.setSoundType(modelBlock.getSoundType());
        this.setDefaultState(this.blockState.getBaseState()
            .withProperty(UP, false)
            .withProperty(NORTH, false)
            .withProperty(SOUTH, false)
            .withProperty(EAST, false)
            .withProperty(WEST, false));
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, UP, NORTH, SOUTH, EAST, WEST);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return this.getDefaultState();
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return 0;
    }

    @Override
    public void getSubBlocks(CreativeTabs itemIn, NonNullList<ItemStack> items) {
        items.add(new ItemStack(this));
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isPassable(IBlockAccess worldIn, BlockPos pos) {
        return false;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        state = this.getActualState(state, source, pos);
        return AABB_BY_INDEX[getAABBIndex(state)];
    }

    @Override
    public void addCollisionBoxToList(IBlockState state, World worldIn, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entityIn, boolean isActualState) {
        if (!isActualState) {
            state = this.getActualState(state, worldIn, pos);
        }
        addCollisionBoxToList(pos, entityBox, collidingBoxes, AABB_BY_INDEX[getAABBIndex(state)]);
    }

    private static int getAABBIndex(IBlockState state) {
        int i = 0;
        if (state.getValue(NORTH)) i |= 1 << 0;
        if (state.getValue(EAST)) i |= 1 << 1;
        if (state.getValue(SOUTH)) i |= 1 << 2;
        if (state.getValue(WEST)) i |= 1 << 3;
        return i;
    }

    @Override
    public IBlockState getActualState(IBlockState state, IBlockAccess worldIn, BlockPos pos) {
        boolean north = canWallConnectTo(worldIn, pos, EnumFacing.NORTH);
        boolean south = canWallConnectTo(worldIn, pos, EnumFacing.SOUTH);
        boolean east = canWallConnectTo(worldIn, pos, EnumFacing.EAST);
        boolean west = canWallConnectTo(worldIn, pos, EnumFacing.WEST);
        boolean straight = north && south && !east && !west || !north && !south && east && west;
        
        return state
            .withProperty(NORTH, north)
            .withProperty(SOUTH, south)
            .withProperty(EAST, east)
            .withProperty(WEST, west)
            .withProperty(UP, !straight);
    }

    private boolean canWallConnectTo(IBlockAccess world, BlockPos pos, EnumFacing facing) {
        BlockPos neighbor = pos.offset(facing);
        IBlockState state = world.getBlockState(neighbor);
        Block block = state.getBlock();
        return block instanceof BlockDeepslateWall || block instanceof BlockFenceGate || (block.isFullBlock(state) && state.isFullCube());
    }

    @Override
    public boolean shouldSideBeRendered(IBlockState blockState, IBlockAccess blockAccess, BlockPos pos, EnumFacing side) {
        return side != EnumFacing.UP || super.shouldSideBeRendered(blockState, blockAccess, pos, side);
    }
}
