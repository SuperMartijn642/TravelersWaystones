package com.supermartijn642.travelerswaystones.mixin;

import com.supermartijn642.travelerswaystones.content.WaystoneEventsImpl;
import com.supermartijn642.travelerswaystones.content.WaystoneTypeRegistry;
import net.minecraft.server.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Main.class)
public class ServerMainMixin {

    @Inject(
        method = "main",
        at = @At(
            value = "NEW",
            target = "net/minecraft/server/notifications/NotificationManager"
        )
    )
    private static void freezeWaystoneRegistry(CallbackInfo ci){
        WaystoneTypeRegistry.freeze();
        WaystoneEventsImpl.freeze();
    }
}
