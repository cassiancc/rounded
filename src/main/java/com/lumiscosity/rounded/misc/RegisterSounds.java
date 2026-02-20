package com.lumiscosity.rounded.misc;

import static com.lumiscosity.rounded.Rounded.MOD_ID;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class RegisterSounds {
    public static final Identifier TROUGH_FILL_ID = Identifier.fromNamespaceAndPath(MOD_ID, "trough_fill");
    public static final SoundEvent TROUGH_FILL = SoundEvent.createVariableRangeEvent(TROUGH_FILL_ID);
    public static final Identifier TROUGH_CONSUME_ID = Identifier.fromNamespaceAndPath(MOD_ID, "trough_consume");
    public static final SoundEvent TROUGH_CONSUME = SoundEvent.createVariableRangeEvent(TROUGH_CONSUME_ID);
    public static final Identifier TROUGH_RUSTLE_ID = Identifier.fromNamespaceAndPath(MOD_ID, "trough_rustle");
    public static final SoundEvent TROUGH_RUSTLE = SoundEvent.createVariableRangeEvent(TROUGH_RUSTLE_ID);

    public static void initSounds() {
        Registry.register(BuiltInRegistries.SOUND_EVENT, TROUGH_FILL_ID, TROUGH_FILL);
        Registry.register(BuiltInRegistries.SOUND_EVENT, TROUGH_CONSUME_ID, TROUGH_CONSUME);
        Registry.register(BuiltInRegistries.SOUND_EVENT, TROUGH_RUSTLE_ID, TROUGH_RUSTLE);
    }
}
