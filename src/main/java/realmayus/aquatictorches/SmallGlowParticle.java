package realmayus.aquatictorches;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class SmallGlowParticle extends SingleQuadParticle {
    private final SpriteSet sprites;

    protected SmallGlowParticle(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, SpriteSet sprites, RandomSource random) {
        super(level, x, y, z, sprites.first());
        this.sprites = sprites;
        this.setSize(0.02F, 0.02F); // Much smaller than default
        this.quadSize *= 0.3F; // Make the visual size 30% of normal
        this.lifetime = 20 + random.nextInt(20); // 1-2 seconds
        this.hasPhysics = true;
        this.friction = 0.98F;
        this.gravity = -0.1F; // Slight upward drift

        // Set color to a nice aquatic glow (cyan-ish)
        this.rCol = 0.3F + random.nextFloat() * 0.2F;
        this.gCol = 0.8F + random.nextFloat() * 0.2F;
        this.bCol = 0.9F + random.nextFloat() * 0.1F;
        this.alpha = 0.7F;
    }

    @Override
    public SingleQuadParticle.Layer getLayer() {
        return SingleQuadParticle.Layer.TRANSLUCENT;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(this.sprites);

        // Fade out over time
        if (this.age >= this.lifetime / 2) {
            this.alpha = 0.7F * (1.0F - (float)(this.age - this.lifetime / 2) / (float)(this.lifetime / 2));
        }

        // Add slight bobbing motion
        this.yd += Math.sin(this.age * 0.3F) * 0.002F;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType particleType, ClientLevel level, double x, double y, double z, double xd, double yd, double zd, RandomSource random) {
            return new SmallGlowParticle(level, x, y, z, xd, yd, zd, this.sprites, random);
        }
    }
}
