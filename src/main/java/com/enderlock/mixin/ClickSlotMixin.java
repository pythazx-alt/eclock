package com.enderlock.mixin;

import com.enderlock.EnderLockClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class ClickSlotMixin {
    @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
    private void enderlock$block(int syncId, int slotId, int button, SlotActionType actionType,
                                 PlayerEntity player, CallbackInfo ci) {
        if (EnderLockClient.locked && EnderLockClient.isEnderChest(MinecraftClient.getInstance().currentScreen)) {
            ci.cancel();
        }
    }
}
