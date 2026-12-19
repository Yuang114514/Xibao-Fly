package cn.yuang2714.xibaofly.client;

import cn.yuang2714.xibaofly.client.config.ConfigException;
import cn.yuang2714.xibaofly.client.config.FileBasedConfig;
import cn.yuang2714.xibaofly.client.config.Stage;
import cn.yuang2714.xibaofly.client.particle.ParticleManager;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.Music;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class XibaoDisconnectedScreen extends DisconnectedScreen {
    private Stage stage;
    private Identifier background;
    private Music bgm;
    private boolean isMusicPlaying = true;
    private boolean showParticles;
    
    private ParticleManager particleManager;
    private Button clearButton, renderParticleButton;
    public XibaoDisconnectedScreen(Screen parent, Component title, DisconnectionDetails details, Component buttonText) {
        super(parent, title, details, buttonText);
        stage = Stage.valueOf(FileBasedConfig.get("stage", "xibao"));
        background = stage.getBackground();
        bgm = stage.getMusic();
        showParticles = FileBasedConfig.get("particles", "false").equals("true");
    }
    
    @Override
    protected void init() {
        super.init();
        
        particleManager = new ParticleManager(width, height, stage);
        
        addRenderableWidget(Button
                .builder(
                        Component.translatable("gui.xibao-fly.stop_music"),
                        this::stopOrPlayMusic
                ).bounds(
                        width / 2 - 200,
                        height - 20,
                        100,
                        20
                ).build());
        clearButton = Button
                .builder(
                        Component.translatable("gui.xibao-fly.clear", stage.getParticleName()),
                        this::clearParticles
                ).bounds(
                        width / 2 - 100,
                        height - 20,
                        100,
                        20
                ).build();
        addRenderableWidget(clearButton);
        renderParticleButton = Button
                .builder(
                        Component.translatable("gui.xibao-fly.render", stage.getParticleName()),
                        this::renderOrHideParticles
                ).bounds(
                        width / 2,
                        height - 20,
                        100,
                        20
                ).build();
        addRenderableWidget(renderParticleButton);
        addRenderableWidget(Button
                .builder(
                        Component.translatable("gui.xibao-fly.change_stage"),
                        this::changeStage
                ).bounds(
                        width / 2 + 100,
                        height - 20,
                        100,
                        20
                ).build());
    }
    
    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        //Do nothing
    }
    
    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        //背景图片
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                background,
                0,
                0,
                0,
                0,
                width,
                height,
                width,
                height
        );
        
        super.extractRenderState(graphics, mouseX, mouseY, a);
        
        //粒子
        particleManager.render(graphics);
    }
    
    @Override
    public @Nullable Music getBackgroundMusic() {
        return isMusicPlaying ? bgm : null;
    }
    
    @Override
    public void tick() {
        super.tick();
        particleManager.tick();
    }
    
    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent event, boolean doubleClick) {
        if (!super.mouseClicked(event, doubleClick)) particleManager.onMouseClick((int) event.x(), (int) event.y());
        return true;
    }
    
    void stopOrPlayMusic(Button btn) {
        if (isMusicPlaying) {
            btn.setMessage(Component.translatable("gui.xibao-fly.play_music"));
            isMusicPlaying = false;
        } else {
            btn.setMessage(Component.translatable("gui.xibao-fly.stop_music"));
            isMusicPlaying = true;
        }
    }
    
    void clearParticles(Button btn) {
        particleManager.clearParticles();
    }
    
    void renderOrHideParticles(Button btn) {
        if (showParticles) {
            btn.setMessage(Component.translatable("gui.xibao-fly.render", stage.getParticleName()));
            showParticles = false;
            particleManager.clear();
        } else {
            btn.setMessage(Component.translatable("gui.xibao-fly.hide", stage.getParticleName()));
            showParticles = true;
            particleManager = new ParticleManager(width, height, stage);
        }
    }
    
    void changeStage(Button btn) {
        if (FileBasedConfig.get("stage", "xibao").equals("xibao")) {
            FileBasedConfig.set("stage", "beibao");
        } else if (FileBasedConfig.get("stage", "xibao").equals("beibao")) {
            FileBasedConfig.set("stage", "xibao");
        }
        
        stage = stage.opposite();
        updateStageElements();
        
        clearButton.setMessage(Component.translatable("gui.xibao-fly.clear", stage.getParticleName()));
        renderParticleButton.setMessage(Component.translatable(
                showParticles ? "gui.xibao-fly.hide" : "gui.xibao-fly.render",
                stage.getParticleName()
        ));
        
        particleManager = new ParticleManager(width, height, stage);
    }
    
    private void updateStageElements() {
        background = stage.getBackground();
        bgm = stage.getMusic();
    }
    
    @Override
    public void removed() {
        particleManager.clear();
        FileBasedConfig.set("particles", String.valueOf(showParticles));
        super.removed();
    }
}
