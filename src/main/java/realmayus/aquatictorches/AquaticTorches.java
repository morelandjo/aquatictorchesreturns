package realmayus.aquatictorches;

import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import realmayus.aquatictorches.particles.ModParticles;

@Mod("aquatictorches")
public class AquaticTorches {
    private static final Logger LOGGER = LogUtils.getLogger();    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("aquatictorches");
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("aquatictorches");
      public static final DeferredBlock<AquaticTorchBlock> AQUATIC_TORCH = BLOCKS.register("aquatic_torch", 
        registryName -> new AquaticTorchBlock(ParticleTypes.FLAME, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH)
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
            .lightLevel(state -> 15)));
    
    public static final DeferredBlock<AquaticWallTorchBlock> AQUATIC_WALL_TORCH = BLOCKS.register("aquatic_wall_torch", 
        registryName -> new AquaticWallTorchBlock(ParticleTypes.FLAME, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH)
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
            .lightLevel(state -> 15)));    // Item will be registered in setup event to avoid circular dependency
    public static DeferredItem<StandingAndWallBlockItem> AQUATIC_TORCH_ITEM;    public AquaticTorches(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        ModParticles.PARTICLE_TYPES.register(modEventBus);
          // Register item after blocks are set up to avoid circular dependency
        AQUATIC_TORCH_ITEM = ITEMS.register("aquatic_torch", 
            registryName -> new StandingAndWallBlockItem(AQUATIC_TORCH.get(), AQUATIC_WALL_TORCH.get(), Direction.DOWN, 
                new Item.Properties().setId(ResourceKey.create(Registries.ITEM, registryName))));
        
        modEventBus.addListener(this::onCreativeModeTabBuildContents);
        modEventBus.addListener(this::onCommonSetup);
        
        // Create a separate instance for Forge events only
        NeoForge.EVENT_BUS.register(new ForgeEventHandler());
        
        LOGGER.info("Aquatic Torches loaded.");
        LOGGER.info("Registering block: {}", AQUATIC_TORCH.getId());
        LOGGER.info("Registering item: {}", AQUATIC_TORCH_ITEM.getId());
    }

    @SubscribeEvent
    public void onCommonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Common setup - checking item registration:");
        LOGGER.info("Aquatic torch block registered: {}", AQUATIC_TORCH.get());
        LOGGER.info("Aquatic torch item registered: {}", AQUATIC_TORCH_ITEM.get());
    }    @SubscribeEvent
    public void onCreativeModeTabBuildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(AQUATIC_TORCH_ITEM.get(), TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
    
    // Separate class for Forge events that need to be on the Forge event bus
    public static class ForgeEventHandler {        @SubscribeEvent
        public void onServerStarted(ServerStartedEvent event) {
            LOGGER.info("Server started - checking recipes:");
            RecipeManager recipeManager = event.getServer().getRecipeManager();
            ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath("aquatictorches", "aquatic_torch");
            
            // Check if recipe exists using getRecipes()
            boolean recipeFound = recipeManager.getRecipes().stream()
                .anyMatch(recipe -> recipe.id().equals(recipeId));
            
            if (recipeFound) {
                LOGGER.info("Recipe found: {}", recipeId);
            } else {
                LOGGER.error("Recipe NOT found: {}", recipeId);
                LOGGER.info("Available recipes containing 'aquatic': ");
                recipeManager.getRecipes().forEach(recipe -> {
                    if (recipe.id().toString().contains("aquatic")) {
                        LOGGER.info("  Found recipe: {}", recipe.id());
                    }
                });
            }
        }
    }
}
