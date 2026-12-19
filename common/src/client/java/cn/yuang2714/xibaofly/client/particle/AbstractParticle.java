package cn.yuang2714.xibaofly.client.particle;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import java.util.Random;

public abstract class AbstractParticle {
    public static final int[] THROWING_TARGETS = new int[]
            {-100, -97, -90, -85, -70, -50, -20, -5, 5, 20, 50, 70, 85, 90, 97, 100};
    
    protected final Identifier texture;
    protected final int width, height;
    protected int x = 0, y = 0;
    protected boolean movingByClick;
    private boolean overflowed;
    
    /// 正常创建的粒子构造函数
    AbstractParticle(Identifier texture, int width, int height, boolean movingByClick) {
        this.texture = texture;
        this.width = width;
        this.height = height;
        this.movingByClick = movingByClick;
    }
    
    public final boolean mayStopGenerate() { return overflowed; }
    
    /// 统一处理越界
    public final void tick(Random rng) {
        move(rng);
        if (y >= height) {
            if (!movingByClick) overflowed = true;
            movingByClick = false;
            reset(rng);
        }
    }
    
    protected abstract void move(Random rng);
    
    protected abstract void reset(Random rng);
    
    public abstract void render(GuiGraphicsExtractor graphics);
}
