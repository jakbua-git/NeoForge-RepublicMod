package net.acaer.RepublicMod.item;


import net.acaer.RepublicMod.RepublicMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RepublicMod.MODID);

    public static final DeferredItem<Item> IRON_DUST = registerItem("iron_dust");
    public static final DeferredItem<Item> COPPER_DUST = registerItem("copper_dust");
    public static final DeferredItem<Item> GOLD_DUST = registerItem("gold_dust");

    public static final DeferredItem<Item> BAUXITE_CLUMP = registerItem("bauxite_clump");
    public static final DeferredItem<Item> BAUXITE_DUST = registerItem("bauxite_dust");

    public static final DeferredItem<Item> RUBBER = registerItem("rubber");

    public static final DeferredItem<Item> ALUMINIUM_NUGGET = registerItem("aluminium_nugget");
    public static final DeferredItem<Item> ALUMINIUM_DUST = registerItem("aluminium_dust");
    public static final DeferredItem<Item> ALUMINIUM_INGOT = registerItem("aluminium_ingot");

    public static final DeferredItem<Item> STEEL_NUGGET = registerItem("steel_nugget");
    public static final DeferredItem<Item> STEEL_DUST = registerItem("steel_dust");
    public static final DeferredItem<Item> STEEL_INGOT = registerItem("steel_ingot");


    public static final DeferredItem<Item> TIN_RAW = registerItem("tin_raw");
    public static final DeferredItem<Item> TIN_NUGGET = registerItem("tin_nugget");
    public static final DeferredItem<Item> TIN_DUST = registerItem("tin_dust");
    public static final DeferredItem<Item> TIN_INGOT = registerItem("tin_ingot");

    public static final DeferredItem<Item> GOLD_PLATE = registerItem("gold_plate");

    private static DeferredItem<Item> registerItem(String name) {
        return ITEMS.registerItem(name, Item::new);
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
