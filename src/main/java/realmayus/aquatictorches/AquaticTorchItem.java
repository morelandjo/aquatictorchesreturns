package realmayus.aquatictorches;

import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;

public class AquaticTorchItem extends StandingAndWallBlockItem {
    public AquaticTorchItem(DeferredBlock<? extends Block> standingBlock, DeferredBlock<? extends Block> wallBlock, Item.Properties properties) {
        super(standingBlock.get(), wallBlock.get(), Direction.UP, properties);
    }
}
