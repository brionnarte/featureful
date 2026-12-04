package com.brionnarte.featureful.common.item;

import com.brionnarte.featureful.data.bootstrap.ModInstruments;
import com.brionnarte.featureful.registry.ModMobEffects;
import com.google.common.collect.Maps;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.InstrumentItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.InstrumentComponent;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Optional;

public class ConchShellItem extends InstrumentItem {
    public static final HashMap<ResourceKey<Instrument>, WeatherParameters> WEATHER_PARAMETERS_FOR_INSTRUMENT = Util.make(Maps.newHashMap(), map -> {
        map.put(ModInstruments.POUR_CONCH_SHELL, WeatherParameters.RAIN);
        map.put(ModInstruments.ROAR_CONCH_SHELL, WeatherParameters.THUNDER);
        map.put(ModInstruments.SHINE_CONCH_SHELL, WeatherParameters.CLEAR);
    });

    public ConchShellItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean releaseUsing(ItemStack itemStack, Level level, LivingEntity entity, int remainingTime) {
        if (!entity.hasEffect(MobEffects.CONDUIT_POWER)) {
            return false;
        }
        InstrumentComponent instrumentComponent = itemStack.get(DataComponents.INSTRUMENT);
        if (instrumentComponent == null) {
            return false;
        }
        Optional<ResourceKey<Instrument>> instrumentResourceKey = instrumentComponent.instrument().unwrapKey();
        if (instrumentResourceKey.isPresent()) {
            ResourceKey<Instrument> instrument = instrumentResourceKey.get();
            if (WEATHER_PARAMETERS_FOR_INSTRUMENT.containsKey(instrument)) {
                this.performWeatherChange(entity, level, level.getRandom(), WEATHER_PARAMETERS_FOR_INSTRUMENT.get(instrument));
                return true;
            }
        }
        return false;
    }

    protected void performWeatherChange(LivingEntity cause, Level level, RandomSource random, WeatherParameters parameters) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.getWeatherData().setClearWeatherTime(parameters.clearTime().sample(random));
            serverLevel.getWeatherData().setRainTime(parameters.weatherTime().sample(random));
            serverLevel.getWeatherData().setRaining(parameters.raining());
            serverLevel.getWeatherData().setThundering(parameters.thundering());
        }
        MobEffectInstance effect = new MobEffectInstance(ModMobEffects.LORD_OF_THE_SKIES, 24000, 0, true, true);
        cause.addEffect(effect);
        cause.removeEffect(MobEffects.CONDUIT_POWER);

        if (!level.isClientSide()) return;
        for (Player player : level.players()) {
            player.sendOverlayMessage(Component.translatable("item.featureful.conch_shell.message_" + parameters.name()));
        }
    }
}
