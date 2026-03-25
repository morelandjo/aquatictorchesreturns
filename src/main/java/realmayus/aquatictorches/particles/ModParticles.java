package realmayus.aquatictorches.particles;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, "aquatictorches");

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SMALL_GLOW_INK = PARTICLE_TYPES.register("small_glow_ink",
        registryName -> new SimpleParticleType(false));
}
