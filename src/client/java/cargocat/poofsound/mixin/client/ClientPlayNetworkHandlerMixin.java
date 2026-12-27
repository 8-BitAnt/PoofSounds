package cargocat.poofsound.mixin.client;

import cargocat.poofsound.PoofSound;
import cargocat.poofsound.PoofSoundClient;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// 26.2 calls the client packet handler clientpacketlistener now.
@Mixin(ClientPacketListener.class)
public class ClientPlayNetworkHandlerMixin {
	// death events go through handleentityevent now, not onentitystatus.
	@Inject(at = @At("HEAD"), method = "handleEntityEvent")
	public void onEntityStatus(ClientboundEntityEventPacket packet, CallbackInfo ci) {
		// i check for the death event here so it doesnt play for other stuff.
		if (packet.getEventId() == EntityEvent.DEATH) {
			PoofSoundClient.minecraftClient.execute(() -> {
				ClientLevel world = PoofSoundClient.minecraftClient.level;

				if (world == null) return;
				Entity entity = packet.getEntity(world);
				if (entity == null) return;
				if (!(entity instanceof LivingEntity)) return;
				if (entity.getType().builtInRegistryHolder().is(PoofSound.TAG_KEY_NO_POOF_SOUND)) return;
				PoofSound.recentlyDiedEntities.put(entity.getId(), entity.position());
			});
		}
	}
}
