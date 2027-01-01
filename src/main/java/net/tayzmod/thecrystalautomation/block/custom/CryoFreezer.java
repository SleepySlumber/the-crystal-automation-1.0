package net.tayzmod.thecrystalautomation.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.tayzmod.thecrystalautomation.item.ModItems;
import org.jspecify.annotations.Nullable;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.Prediction;



import static net.minecraft.world.level.levelgen.structure.Structure.simpleCodec;

public class CryoFreezer extends BaseEntityBlock {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;



    public CryoFreezer(Properties properties) {
        super(properties);
    }

    /*facing*/
    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return null;
    }

    @Override
    public void playerDestroy(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack destroyedWith) {
        super.playerDestroy(level, player, pos, state, blockEntity, destroyedWith);
    }


    @Override
    protected InteractionResult useItemOn(
            ItemStack itemStack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult
    ) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        ItemStack result = ItemStack.EMPTY;

        if (itemStack.is(Items.BLAZE_ROD)) {
            result = new ItemStack(Items.BREEZE_ROD);
        }

        if (itemStack.is(Items.MAGMA_CREAM)) {
            result = new ItemStack(Items.SLIME_BALL);
        }

        if (itemStack.is(Items.SLIME_BALL)) {
            result = new ItemStack(Items.SNOWBALL);
        }

        if (itemStack.is(Items.MILK_BUCKET)) {
            result = new ItemStack(ModItems.ICECREAM);
        }

        if (result.isEmpty()) {
            return InteractionResult.PASS;
        }

        if (!player.getAbilities().instabuild) {
            itemStack.shrink(1);
        }

        player.getInventory().placeItemBackInInventory(
                result, Prediction.SERVER_ONLY
        );


        return InteractionResult.SUCCESS;
        }
    }


