package cargocat.poofsound;

import cargocat.poofsound.config.PoofConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class PoofSoundClient implements ClientModInitializer {
	// minecraftclient got renamed to minecraft, so i changed it here.
	public static Minecraft minecraftClient = Minecraft.getInstance();
    @Override
    public void onInitializeClient() {
        PoofConfig.HANDLER.load();
        PoofConfig poofConfigInstance = PoofConfig.HANDLER.instance();

        ClientTickEvents.END_CLIENT_TICK.register((client) -> {
			// the world is called level now, this took me a bit to find.
			if (client.level == null || PoofSound.recentlyDiedEntities.isEmpty()) {
                return;
            }

            PoofSound.recentlyDiedEntities.entrySet().removeIf(entry -> {
                Entity entity = client.level.getEntity(entry.getKey());

                if (entity != null) {
                    entry.setValue(entity.position());
                    return false;
                } else {
                    if (!poofConfigInstance.poofSoundsEnabled) {
                        return true;
                    }
                    Vec3 entityPos = entry.getValue();
					// these are the new sound classes i needed for 26.2.
					client.getSoundManager().play(new SimpleSoundInstance(
                            PoofSound.POOF_SOUND_EVENT,
                            SoundSource.AMBIENT,
                            poofConfigInstance.poofVolume / 100.0f, 1.0f, RandomSource.create(),
                            entityPos.x, entityPos.y, entityPos.z
                    ));
                    return true;
                }
            });
        });

        PoofSound.LOGGER.info("Initialized Poof Sounds client!");
    }
}
