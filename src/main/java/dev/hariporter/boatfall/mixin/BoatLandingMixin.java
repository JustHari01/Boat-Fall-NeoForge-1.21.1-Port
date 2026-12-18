package dev.hariporter.boatfall.mixin;

import net.minecraft.world.entity.vehicle.Boat;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Boat.class)
abstract class BoatLandingMixin {
    // Port of Boat Fall 1.2.1's one status read: vanilla decides everything after this gate.
    @Redirect(method = "checkFallDamage(DZLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V",
        at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/vehicle/Boat;status:Lnet/minecraft/world/entity/vehicle/Boat$Status;",
            opcode = Opcodes.GETFIELD), require = 1, allow = 1)
    private Boat.Status boatfall$useNativeGroundedPath(Boat self) {
        return Boat.Status.ON_LAND;
    }
}
