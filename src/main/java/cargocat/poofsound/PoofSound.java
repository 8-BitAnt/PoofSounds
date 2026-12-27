package cargocat.poofsound;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public class PoofSound implements ModInitializer {
	public static final String MOD_ID = "poofsound";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	// 26.2 has this new identifier name so i changed the old call here.
	public static final Identifier POOF_SOUND_ID = Identifier.fromNamespaceAndPath(MOD_ID, "poof");
	// i had to use the new sound event factory for this version.
	public static final SoundEvent POOF_SOUND_EVENT = SoundEvent.createVariableRangeEvent(POOF_SOUND_ID);
	public static final HashMap<Integer, Vec3> recentlyDiedEntities = new HashMap<>();
	// this is still the mob blacklist, but the registry name changed in 26.2.
	public static final TagKey<EntityType<?>> TAG_KEY_NO_POOF_SOUND = TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "no_poof_sound"));

	@Override
	public void onInitialize() {
		// registering sounds uses built in registries now, so i switched it here.
		Registry.register(BuiltInRegistries.SOUND_EVENT, POOF_SOUND_ID, POOF_SOUND_EVENT);
		LOGGER.info("Initialized Poof Sounds!");
	}
}
