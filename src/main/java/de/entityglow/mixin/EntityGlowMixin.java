package de.entityglow.mixin;

import de.entityglow.EntityGlowClient;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityGlowMixin {
    @Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true)
    private void entityglow$setGlowing(CallbackInfoReturnable<Boolean> cir) {
        if (EntityGlowClient.enabled && (Object) this instanceof LivingEntity) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true)
    private void entityglow$setOutlineColor(CallbackInfoReturnable<Integer> cir) {
        if (!EntityGlowClient.enabled) {
            return;
        }

        Entity entity = (Entity) (Object) this;

        if (entity instanceof Player) {
            cir.setReturnValue(0xFF3030);
        } else if (entity instanceof LivingEntity) {
            cir.setReturnValue(0x3080FF);
        }
    }
}
