package cn.yuang2714.xibaofly.client.particle;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.Random;


/// 雪花飘落の粒子，自研
public class BeibaoParticle extends AbstractParticle {
    private int center, range, target, clickY; //X坐标、Y坐标、正弦函数的中心、正弦函数的摆幅，被掷出时的目标x增量，点击事件Y值
    
    BeibaoParticle(Identifier texture, Random rng, int width, int height) {
        super(texture, width, height, false);
        
        y = rng.nextInt(-200, 0);
        x = rng.nextInt(0, width); //随机X值
        center = x;
        range = rng.nextInt(-2, 3);
    }
    
    BeibaoParticle(Identifier texture, int width, int height, int creationIndex, Random rng, int clickedX, int clickedY) {
        super(texture, width, height, true);
        x = clickedX;
        y = clickedY;
        clickY = clickedY;
        center = clickedX;
        target = (THROWING_TARGETS[creationIndex] / 3) + rng.nextInt(-5, 6);
    }
    
    @Override
    protected void move(Random rng) {
        //更新Y值
        if (movingByClick) {
            y += rng.nextInt(0, 3);
        } else {
            y++;
        }
        
        //更新X值，应用正弦摆动，应用指数函数模拟的抛物
        x = (int) (center + range * Math.sin((double) y / 8))
                + ( y > 0 ? (target * (y - clickY) / ((y - clickY) + 8)) : 0);
        
        center += rng.nextInt(-1, 2); //随机扰动正弦函数的参数
        range = rng.nextInt(-1, 2);
    }
    
    @Override
    protected void reset(Random rng) {
        y = rng.nextInt(-200, 0);
        center = rng.nextInt(0, width);
        target = 0;
        clickY = 0;
    }
    
    @Override
    public void render(GuiGraphicsExtractor graphics) {
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                texture,
                x,
                y,
                0,
                0,
                4,
                4,
                4,
                4
        );
    }
}
