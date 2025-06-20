package realmayus.aquatictorches.client;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import realmayus.aquatictorches.particles.ModParticles;
import realmayus.aquatictorches.particles.SmallGlowInkParticle;

@EventBusSubscriber(modid = "aquatictorches", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    
    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.SMALL_GLOW_INK.get(), SmallGlowInkParticle.Provider::new);
    }
}
