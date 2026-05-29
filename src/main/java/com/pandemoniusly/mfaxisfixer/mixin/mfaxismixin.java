package com.pandemoniusly.mfaxisfixer.mixin;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.common.Mod;

import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.simibubi.create.foundation.collision.*;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mixin(targets = "com.simibubi.create.foundation.collision.ContinuousOBBCollider$ContinuousSeparationManifold")
public class mfaxismixin {
// The value here should match an entry in the META-INF/neoforge.mods.toml file
    @Shadow
    Vec3 axis;

    @Shadow
    Vec3 normalAxis;

    @Inject(method = "reset", at = @At("TAIL"))
    private void sepcheckreset(CallbackInfo ci) {
        this.axis = Vec3.ZERO;
        this.normalAxis = Vec3.ZERO;
    }
    @Inject(method = "separate", at = @At("HEAD"), cancellable = true)
    private void sepcheckseparate(CallbackInfoReturnable<Boolean> cir) {
        if (this.axis == null)
        {
            this.axis = Vec3.ZERO;
            this.normalAxis = Vec3.ZERO;
            cir.setReturnValue(false);
        }
    }
}