package net.acaer.RepublicMod.client;

import net.acaer.RepublicMod.RepublicMod;
import net.acaer.RepublicMod.block.ModBlocks;
import net.minecraft.client.color.block.BlockTintSources;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import java.util.List;

@EventBusSubscriber(modid = RepublicMod.MODID, value = Dist.CLIENT)
public class ModBlockColors {

    @SubscribeEvent
    public static void registerBlockColors(
            RegisterColorHandlersEvent.BlockTintSources event) {

        event.register(
                List.of(BlockTintSources.foliage()),
                ModBlocks.RUBBER_LEAVES.get()
        );
    }
}