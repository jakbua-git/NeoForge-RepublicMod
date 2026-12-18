package net.acaer.RepublicMod.item;


import net.acaer.RepublicMod.RepublicMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RepublicMod.MODID);

    public static final DeferredItem<Item> DUST_IRON = registerItem("dust_iron");

    public static final DeferredItem<Item> CLUMP_BAUXITE = registerItem("clump_bauxite");
    public static final DeferredItem<Item> DUST_BAUXITE = registerItem("dust_bauxite");

    public static final DeferredItem<Item> DUST_ALUMINIUM = registerItem("dust_aluminium");
    public static final DeferredItem<Item> INGOT_ALUMINIUM = registerItem("ingot_aluminium");

    public static final DeferredItem<Item> DUST_STEEL = registerItem("dust_steel");
    public static final DeferredItem<Item> INGOT_STEEL = registerItem("ingot_steel");

    public static final DeferredItem<Item> DUST_TIN = registerItem("dust_tin");
    public static final DeferredItem<Item> INGOT_TIN = registerItem("ingot_tin");

    private static DeferredItem<Item> registerItem(String name) {
        return ITEMS.registerItem(name, Item::new);
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
