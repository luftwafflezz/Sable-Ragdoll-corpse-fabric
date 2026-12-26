package dev.leo.ragdollcorpse.client;

import java.util.Optional;
import net.minecraft.core.GlobalPos;
import org.jetbrains.annotations.Nullable;

/** The corpse that recovery compasses point to. {@code CompassAngleStateMixin} reads it. */
public final class CorpseCompassClient {
   @Nullable
   private static volatile GlobalPos target;

   private CorpseCompassClient() {
   }

   public static void set(Optional<GlobalPos> newTarget) {
      target = newTarget.orElse(null);
   }

   @Nullable
   public static GlobalPos target() {
      return target;
   }
}
