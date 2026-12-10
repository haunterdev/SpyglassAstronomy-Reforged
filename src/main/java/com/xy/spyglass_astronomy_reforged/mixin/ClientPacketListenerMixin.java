package com.xy.spyglass_astronomy_reforged.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraftforge.client.ClientCommandHandler;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Runs clicked chat commands through Forge's client command dispatcher. Forge 1.20.1 only checks client commands in
 * sendCommand, while a RUN_COMMAND click event goes through sendUnsignedCommand straight to the server, so the
 * share links ("click here" on a shared constellation, star or planet) would reach the server as unknown commands.
 */
@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {
    @Inject(method = "sendUnsignedCommand(Ljava/lang/String;)Z", at = @At("HEAD"), cancellable = true)
    private void runClientCommand(String command, CallbackInfoReturnable<Boolean> cir) {
        if (command.startsWith("sga:") && ClientCommandHandler.runCommand(command)) {
            cir.setReturnValue(true);
        }
    }
}
