package cn.yuang2714.xibaofly.client.particle;

import cn.yuang2714.xibaofly.client.config.Stage;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParticleManager {
    private static final Random rng = new Random();
    private final List<AbstractParticle> particles;
    private boolean stopGenerate;
    private final int width, height;
    private final Identifier[] textures;
    private final Stage stage;
    
    public ParticleManager(int width, int height, Stage stage) {
        this.width = width;
        this.height = height;
        this.textures = stage.getTextures();
        this.stage = stage;
        stopGenerate = false;
        
        particles = new ArrayList<>();
    }
    
    public void tick() {
        particles.forEach(p -> {
            p.tick(rng);
            if (p.mayStopGenerate()) stopGenerate = true;
        });
        
        //控制雪花的数量
        if (!stopGenerate) {
            particles.add(createParticle(
                    textures[rng.nextInt(0, textures.length)],
                    width,
                    height
            ));
        }
    }
    
    public void onMouseClick(int eventX, int eventY) {
        for (int i = 0; i < 16; i++) {
            AbstractParticle chosen = createClickingParticle(textures[rng.nextInt(0, textures.length)], width, height, i, eventX, eventY);
            particles.add(chosen);
        }
    }
    
    public void render(GuiGraphicsExtractor graphics) {
        particles.forEach(p -> p.render(graphics));
    }
    
    public void clear() {
        particles.clear();
        stopGenerate = false;
    }
    
    public AbstractParticle createParticle(Identifier texture, int width, int height) {
        return switch (stage) {
            case XIBAO -> new XibaoParticle(texture, rng, width, height);
            case BEIBAO -> new BeibaoParticle(texture, rng, width, height);
        };
    }
    
    public AbstractParticle createClickingParticle(
            Identifier texture, int width, int height, int creationIndex, int clickedX, int clickedY
    ) {
        return switch (stage) {
            case XIBAO -> new XibaoParticle(texture, width, height, rng, clickedX, clickedY);
            case BEIBAO -> new BeibaoParticle(texture, width, height, creationIndex, rng, clickedX, clickedY);
        };
    }
    
    public int particleCount() {
        return particles.size();
    }
}
