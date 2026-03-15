package wehavecookies56.bonfires.data;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import wehavecookies56.bonfires.Bonfires;

import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class LastRestedHandler {

    public static void init() {
        MinecraftForge.EVENT_BUS.register(new LastRestedHandler());
    }

    @SubscribeEvent
    public void attachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(new ResourceLocation(Bonfires.modid, "last_rested"), new Provider());
        }
    }

    @SubscribeEvent
    public void playerClone(PlayerEvent.Clone event) {
        event.getOriginal().reviveCaps();
        final ILastRestedHandler original = getHandler(event.getOriginal());
        final ILastRestedHandler clone = getHandler(event.getEntity());

        if (original != null && clone != null) {
            clone.setLastRested(original.lastRested());
        }

        event.getOriginal().invalidateCaps();
    }

    public static ILastRestedHandler getHandler(Player player) {
        LazyOptional<ILastRestedHandler> lastRestedHandler = player.getCapability(CAPABILITY_LAST_RESTED, null);
        return lastRestedHandler.orElse(null);
    }

    public static final Capability<ILastRestedHandler> CAPABILITY_LAST_RESTED =
            CapabilityManager.get(new CapabilityToken<>() {});

    public interface ILastRestedHandler extends INBTSerializable<CompoundTag> {
        UUID lastRested();
        void setLastRested(UUID id);
    }

    public static class Default implements ILastRestedHandler {
        private UUID bonfire;

        @Override
        public CompoundTag serializeNBT() {
            final CompoundTag tag = new CompoundTag();
            if (lastRested() != null) {
                tag.putUUID("lastRested", lastRested());
            }
            return tag;
        }

        @Override
        public void deserializeNBT(CompoundTag tag) {
            if (tag.contains("lastRested")) {
                setLastRested(tag.getUUID("lastRested"));
            }
        }

        @Override
        public UUID lastRested() {
            return bonfire;
        }

        @Override
        public void setLastRested(UUID id) {
            bonfire = id;
        }
    }

    public static class Provider implements ICapabilityProvider, ICapabilitySerializable<CompoundTag> {
        private final ILastRestedHandler instance = new Default();

        @Nonnull
        @Override
        public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
            return CAPABILITY_LAST_RESTED.orEmpty(cap, LazyOptional.of(() -> instance));
        }

        @Override
        public CompoundTag serializeNBT() {
            return instance.serializeNBT();
        }

        @Override
        public void deserializeNBT(CompoundTag nbt) {
            instance.deserializeNBT(nbt);
        }
    }
}