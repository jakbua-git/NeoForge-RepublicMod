package net.acaer.RepublicMod.item;

import net.acaer.RepublicMod.RepublicMod;
import net.acaer.RepublicMod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RepublicMod.MODID);

    public static final Supplier<CreativeModeTab> ROOTECH_ITEMS_TAB = CREATIVE_MODE_TAB.register("rootech_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BAUXITE_CLUMP.get()))
                    .title(Component.translatable("creativetab.rootech.rootech_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BAUXITE_CLUMP);
                        output.accept(ModItems.TIN_RAW);

                        output.accept(ModItems.ALUMINIUM_DUST);
                        output.accept(ModItems.BAUXITE_DUST);
                        output.accept(ModItems.IRON_DUST);
                        output.accept(ModItems.STEEL_DUST);
                        output.accept(ModItems.TIN_DUST);
                        output.accept(ModItems.GOLD_DUST);
                        output.accept(ModItems.COPPER_DUST);

                        output.accept((ModItems.ALUMINIUM_NUGGET));
                        output.accept((ModItems.STEEL_NUGGET));
                        output.accept((ModItems.TIN_NUGGET));

                        output.accept(ModItems.ALUMINIUM_INGOT);
                        output.accept(ModItems.STEEL_INGOT);
                        output.accept(ModItems.TIN_INGOT);

                        output.accept(ModItems.RUBBER);

                        output.accept(ModBlocks.COPPER_WIRE);
                        output.accept(ModBlocks.COPPER_WIRE_INSULATED);
                    }).build());

    public static final Supplier<CreativeModeTab> ROOTECH_BLOCK_TAB = CREATIVE_MODE_TAB.register("rootech_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.STEEL_BLOCK.get()))
                    .withTabsBefore(Identifier.fromNamespaceAndPath(
                            RepublicMod.MODID, "rootech_items_tab"))
                    .title(Component.translatable("creativetab.rootech.rootech_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.ALUMINIUM_BLOCK);
                        output.accept(ModBlocks.STEEL_BLOCK);
                        output.accept(ModBlocks.TIN_BLOCK);
                        output.accept(ModBlocks.TIN_ORE);
                        output.accept(ModBlocks.BAUXITE_ORE);
                        output.accept(ModBlocks.IRON_FURNACE);
                        output.accept(ModBlocks.MACERATOR);
                        output.accept(ModBlocks.MACHINE_BLOCK);
                        output.accept(ModBlocks.RAW_TIN_BLOCK);
                        output.accept(ModBlocks.RAW_BAUXITE_BLOCK);
                        output.accept(ModBlocks.RUBBER_PLANKS);
                        output.accept(ModBlocks.RUBBER_LOG);
                        output.accept(ModBlocks.RUBBER_LEAVES);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
