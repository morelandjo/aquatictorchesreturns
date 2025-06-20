package realmayus.aquatictorches.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;

public class SmallGlowInkParticle extends TextureSheetParticle {
    
    protected SmallGlowInkParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.friction = 0.96F;
        this.speedUpWhenYMotionIsBlocked = true;
        this.xd *= 0.1D;
        this.yd *= 0.1D;
        this.zd *= 0.1D;
        this.xd += xSpeed;
        this.yd += ySpeed;
        this.zd += zSpeed;
        
        // Make it smaller than the original glow squid ink
        this.quadSize = 0.1F * (this.random.nextFloat() * 0.5F + 0.5F);
        
        this.lifetime = (int)(64.0D / (Math.random() * 0.8D + 0.2D));
        
        if (this.random.nextBoolean()) {
            this.setColor(0.29F + this.random.nextFloat() * 0.2F, 0.5F + this.random.nextFloat() * 0.3F, 0.6F + this.random.nextFloat() * 0.2F);
        } else {
            this.setColor(0.4F + this.random.nextFloat() * 0.3F, 0.6F + this.random.nextFloat() * 0.2F, 0.8F + this.random.nextFloat() * 0.2F);
        }
    }

    public void tick() {
        super.tick();
        if (!this.removed) {
            if (this.age > this.lifetime / 2) {
                this.setAlpha(1.0F - ((float)this.age - (float)(this.lifetime / 2)) / (float)this.lifetime);
            }

            BlockPos blockPos = BlockPos.containing(this.x, this.y, this.z);
            if (this.level.getBlockState(blockPos).isCollisionShapeFullBlock(this.level, blockPos)) {
                this.remove();
            }
        }
    }
    
    @Override
    public net.minecraft.client.particle.ParticleRenderType getRenderType() {
        return net.minecraft.client.particle.ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }
    
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) {
            this.sprites = spriteSet;
        }

        public Particle createParticle(SimpleParticleType particleType, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            SmallGlowInkParticle particle = new SmallGlowInkParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
            particle.pickSprite(this.sprites);
            return particle;
        }
    }
}
