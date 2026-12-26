package dev.leo.ragdollcorpse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.leo.ragdollcorpse.client.CorpseCompassClient;
import net.minecraft.client.renderer.item.properties.numeric.CompassAngleState;
import net.minecraft.core.GlobalPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CompassAngleState.class)
abstract class CompassAngleStateMixin {
   @Shadow
   @Final
   private CompassAngleState.CompassTarget compassTarget;

   @ModifyExpressionValue(
      method = "calculate",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/properties/numeric/CompassAngleState$CompassTarget;get(Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/ItemOwner;)Lnet/minecraft/core/GlobalPos;"
      )
   )
   private GlobalPos ragdollCorpse$pointToCorpse(GlobalPos original) {
      GlobalPos corpse = CorpseCompassClient.target();
      return this.compassTarget == CompassAngleState.CompassTarget.RECOVERY && corpse != null ? corpse : original;
   }
}
