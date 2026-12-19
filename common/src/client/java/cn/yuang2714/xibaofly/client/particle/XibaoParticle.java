package cn.yuang2714.xibaofly.client.particle;

import java.util.Random;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/// 彩带飞翔粒子，抄的 Xibao++
public class XibaoParticle extends AbstractParticle {
    private int center, k, clickPointY;
    
    XibaoParticle(Identifier texture, Random rng, int width, int height) {
        super(texture, width, height, false);
        
        y = rng.nextInt(-200, 0);
        x = rng.nextInt(0, width); //随机X值
        center = x;
        
        //斜率
        int absK = rng.nextInt(4) + 1;
        k = rng.nextBoolean() ? absK : -absK;
    }
    
    XibaoParticle(Identifier texture, int width, int height, Random rng, int clickedX, int clickedY) {
        super(texture, width, height, true);
        
        x = clickedX;
        y = height - clickedY; //渲染是 height - y 反转，这里再反一次
        center = clickedX;
        int tempK = 0;
        while (tempK == 0) tempK = rng.nextInt(-20, 21);
        k = tempK;
        
        clickPointY = height - clickedY;
    }
    
    @Override
    protected void move(Random rng) {
        y++;
        if (movingByClick) y += Math.abs(k) / 5; //点击的时候额外加速
        
        //从点击位置开始，随时间按斜率向两侧散开
        x = center + (y - clickPointY) / k + rng.nextInt(-1, 2);
    }
    
    @Override
    protected void reset(Random rng) {
        y = rng.nextInt(-200, 0);
        center = rng.nextInt(0, width);
        clickPointY = 0;
        
        //斜率
        int absK = rng.nextInt(4) + 1;
        k = rng.nextBoolean() ? absK : -absK;
    }
    
    
    @Override
    public void render(GuiGraphicsExtractor graphics) {
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                texture,
                x,
                height - y, //倒观
                0,
                0,
                4,
                4,
                4,
                4
        );
    }
}
