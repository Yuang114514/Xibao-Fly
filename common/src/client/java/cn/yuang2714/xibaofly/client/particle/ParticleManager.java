package cn.yuang2714.xibaofly.client.particle;

import cn.yuang2714.xibaofly.client.config.Stage;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParticleManager {
    private static final Random rng = new Random();
    private List<AbstractParticle> particles;
    private boolean stopGenerate = false;
    private final int width, height;
    private final Identifier[] textures;
    private final Stage stage;
    
    public ParticleManager(int width, int height, Stage stage) {
        this.width = width;
        this.height = height;
        this.textures = stage.getTextures();
        this.stage = stage;
        
        particles = new ArrayList<>();
    }
    
    public void tick() {
        if (particles == null) return;
        
        particles.forEach(p -> {
            p.tick(rng);
            if (p.mayStopGenerate()) stopGenerate = true;
        });
        
        //控制雪花的数量
        if (! stopGenerate) {
            particles.add(createParticle(
                    textures[rng.nextInt(0, textures.length)],
                    width,
                    height
            ));
        }
    }
    
    public void onMouseClick(int eventX, int eventY) {
        if (particles == null) return;
        
        for (int i = 0; i < 16; i++) {
            AbstractParticle chosen = createParticle(textures[rng.nextInt(0, textures.length)], width, height);
            chosen.onMouseClick(eventX, eventY, i, rng);
            particles.add(chosen);
        }
    }
    
    public void render(GuiGraphicsExtractor graphics) {
        if (particles == null) return;
        
        particles.forEach(p -> p.render(graphics));
    }
    
    public void clear() {
        if (particles != null) particles.clear();
        particles = null;
        stopGenerate = false;
    }
    
    public void clearParticles() {
        if (particles == null) return;
        
        particles.clear();
    }
    
    public AbstractParticle createParticle(Identifier texture, int width, int height) {
        return switch (stage) {
            case XIBAO -> new XibaoParticle(texture, rng, width, height);
            case BEIBAO -> new BeibaoParticle(texture, rng, width, height);
        };
    }
}
