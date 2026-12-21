package net.acaer.RepublicMod.block;

import net.acaer.RepublicMod.RepublicMod;
import net.acaer.RepublicMod.item.ModItems;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TintedParticleLeavesBlock;
import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RepublicMod.MODID);

    private static BlockBehaviour.Properties metalProperties() {
        return BlockBehaviour.Properties.of()
                .strength(5f,6f)
                .requiresCorrectToolForDrops()
                .sound(SoundType.IRON);
    }

    public static final DeferredBlock<Block> STEEL_BLOCK = registerBlock("steel_block", Block::new, ModBlocks::metalProperties);
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block", Block::new, ModBlocks::metalProperties);
    public static final DeferredBlock<Block> ALUMINIUM_BLOCK = registerBlock("aluminium_block", Block::new, ModBlocks::metalProperties);
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block", Block::new, ModBlocks::metalProperties);
    public static final DeferredBlock<Block> RAW_BAUXITE_BLOCK = registerBlock("raw_bauxite_block", Block::new, ModBlocks::metalProperties);

    public static final DeferredBlock<RubberLogBlock> RUBBER_LOG =
            registerBlock("rubber_log", RubberLogBlock::new,
                    () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG));

    public static final DeferredBlock<Block> RUBBER_PLANKS =
            registerBlock("rubber_planks", Block::new,
                    () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS));

    public static final DeferredBlock<TintedParticleLeavesBlock> RUBBER_LEAVES =
            registerBlock("rubber_leaves",
                    properties -> new TintedParticleLeavesBlock(0.01F, properties),
                    () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));

    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore",
                properties -> new DropExperienceBlock(ConstantInt.of(0), properties),
                () -> BlockBehaviour.Properties.of()
                        .strength(4.5f, 3f)
                        .requiresCorrectToolForDrops()
                        .sound(SoundType.STONE));


    public static final DeferredBlock<Block> BAUXITE_ORE = registerBlock("bauxite_ore",
                properties -> new DropExperienceBlock(ConstantInt.of(0), properties),
            () -> BlockBehaviour.Properties.of()
                    .strength(4.5f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE));

    public static final DeferredBlock<IronFurnaceBlock> IRON_FURNACE =
            registerBlock("iron_furnace",
                    IronFurnaceBlock::new,
                    ModBlocks::metalProperties);

    public static final DeferredBlock<MachineBlock> MACERATOR =
            registerBlock("macerator", MachineBlock::new, ModBlocks::metalProperties);

    public static final DeferredBlock<MachineBlock> MACHINE_BLOCK =
            registerBlock("machine_block", MachineBlock::new, ModBlocks::metalProperties);

    public static final DeferredBlock<CopperWireBlock> COPPER_WIRE =
            registerBlock("copper_wire",
                    properties -> new CopperWireBlock(properties, 2.0),
                    () -> BlockBehaviour.Properties.of()
                            .strength(0.5f)
                            .sound(SoundType.COPPER)
                            .noOcclusion());

    public static final DeferredBlock<CopperWireBlock> COPPER_WIRE_INSULATED =
            registerBlock("copper_wire_insulated",
                    properties -> new CopperWireBlock(properties, 3.0),
                    () -> BlockBehaviour.Properties.of()
                            .strength(0.5f)
                            .sound(SoundType.COPPER)
                            .noOcclusion());

    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name,
            Function<BlockBehaviour.Properties, T> factory,
            Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, factory, properties);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerSimpleBlockItem(name, block);
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ModBlockEntities.register(eventBus);
    }
}
