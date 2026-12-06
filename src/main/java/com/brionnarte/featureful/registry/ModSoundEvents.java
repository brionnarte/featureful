package com.brionnarte.featureful.registry;

import com.brionnarte.featureful.Featureful;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.List;
import java.util.stream.IntStream;

public class ModSoundEvents {
    public static final Holder<SoundEvent> MUSIC_DISC_CREEP = registerForHolder("music_disc.creep");
    public static final Holder<SoundEvent> TRIDENT_ATTACK = registerForHolder("item.trident.attack");
    public static final List<Holder<SoundEvent>> CONCH_SHELL_SOUND_VARIANTS = registerConchShellSoundVariants();
    public static final SoundEvent BABY_DEER_AMBIENT = registerSound("entity.baby_deer.ambient");
    public static final SoundEvent BABY_DEER_DEATH = registerSound("entity.baby_deer.death");
    public static final SoundEvent BABY_DEER_EAT = registerSound("entity.baby_deer.eat");
    public static final SoundEvent BABY_DEER_HURT = registerSound("entity.baby_deer.hurt");
    public static final SoundEvent BABY_DEER_LEAP = registerSound("entity.baby_deer.leap");
    public static final SoundEvent BABY_DEER_STEP = registerSound("entity.baby_deer.step");
    public static final SoundEvent DEER_AMBIENT = registerSound("entity.deer.ambient");
    public static final SoundEvent DEER_DEATH = registerSound("entity.deer.death");
    public static final SoundEvent DEER_EAT = registerSound("entity.deer.eat");
    public static final SoundEvent DEER_HURT = registerSound("entity.deer.hurt");
    public static final SoundEvent DEER_LEAP = registerSound("entity.deer.leap");
    public static final SoundEvent DEER_STEP = registerSound("entity.deer.step");
    public static final SoundEvent GLIDER_BOOST = registerSound("item.glider.boost");
    public static final SoundEvent GLIDER_GLIDING = registerSound("item.glider.gliding");
    public static final SoundEvent GLIDER_START_USING = registerSound("item.glider.start_using");
    public static final SoundEvent GLIDER_STOP_USING = registerSound("item.glider.stop_using");

    private static SoundEvent registerSound(String name) {
        Identifier identifier = Featureful.id(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    private static Holder<SoundEvent> registerForHolder(String name) {
        Identifier identifier = Featureful.id(name);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    private static List<Holder<SoundEvent>> registerConchShellSoundVariants() {
        return IntStream.range(0, 3).mapToObj(i -> registerForHolder("item.conch_shell.sound." + i)).toList();
    }

    public static void initialize() {
        Featureful.LOGGER.info("Registering Sound Events");
    }
}
