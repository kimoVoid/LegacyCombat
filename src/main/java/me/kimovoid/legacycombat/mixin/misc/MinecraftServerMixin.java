package me.kimovoid.legacycombat.mixin.misc;

import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftServer.class)
public class MinecraftServerMixin {

    @Inject(method = "getServerModName", at = @At("RETURN"), cancellable = true)
    private void setBranding(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue("LegacyCombat");
    }
}
