package me.kimovoid.legacycombat.mixin.attackfrequency;

import com.llamalad7.mixinextras.sugar.Local;
import me.kimovoid.legacycombat.LegacyCombat;
import net.minecraft.world.entity.LivingEntity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Shadow public float lastHurt;

    @Redirect(
            method = "handleDamageEvent",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/entity/LivingEntity;invulnerableDuration:I",
                    opcode = Opcodes.GETFIELD
            )
    )
    private int setAttackFrequency(LivingEntity instance) {
        return LegacyCombat.CONFIG.attackFrequency;
    }

    @Redirect(
            method = "hurtServer",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/entity/LivingEntity;invulnerableDuration:I",
                    opcode = Opcodes.GETFIELD
            )
    )
    private int setInvulnerableDuration(LivingEntity instance) {
        return LegacyCombat.CONFIG.attackFrequency;
    }

    @Redirect(
            method = "hurtServer",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/entity/LivingEntity;invulnerableDuration:I",
                    opcode = Opcodes.GETFIELD,
                    ordinal = 0
            )
    )
    private int applyDynamicHitreg(LivingEntity instance, @Local(argsOnly = true) float damage) {
        if (damage <= this.lastHurt || !LegacyCombat.CONFIG.dynamicHitreg) {
            return instance.invulnerableDuration;
        }

        /*
          If the damage dealt is higher than the last damage taken, give the
          invulnerability timer a margin to apply a real hit so it feels faster.
         */
        return instance.invulnerableDuration - LegacyCombat.CONFIG.dynamicHitregMargin;
    }
}
