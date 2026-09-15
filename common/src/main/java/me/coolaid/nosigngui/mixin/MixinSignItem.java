package me.coolaid.nosigngui.mixin;

import me.coolaid.nosigngui.NoSignGUI;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
//? if >=26.3 {
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.SignBlock;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?} else {
/*import net.minecraft.world.item.SignItem;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
*///?}
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

//? if >=26.3 {
@Mixin(SignBlock.class)
//?} else {
/*@Mixin(SignItem.class)
*///?}
public abstract class MixinSignItem {

    //? if >=26.3 {
    @Inject(method = "setPlacedBy", at = @At("HEAD"))
    private void onSetPlacedBy(
            Level level, BlockPos pos, BlockState placedState, LivingEntity placer, ItemStack itemStack, CallbackInfo info
    ) {
        if (level.isClientSide() && placer instanceof Player) {
            NoSignGUI.markPlacedSignForSkippedGui(pos);
        }
    }
    //?} else {
    /*
    @Inject(method = "updateCustomBlockEntityTag", at = @At("HEAD"))
    private void onUpdateCustomBlockEntityTag(
            BlockPos pos, Level level, Player player, ItemStack itemStack, BlockState placedState, CallbackInfoReturnable<Boolean> info
    ) {
        if (level.isClientSide() && player != null) {
            NoSignGUI.markPlacedSignForSkippedGui(pos);
        }
    }
    *///?}
}
