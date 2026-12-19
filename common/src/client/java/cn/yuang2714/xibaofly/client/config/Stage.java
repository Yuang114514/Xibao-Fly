package cn.yuang2714.xibaofly.client.config;

import cn.yuang2714.xibaofly.client.XibaoCore;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.Music;

public enum Stage {
    XIBAO(
            XibaoCore.xibao,
            new Identifier[] {
                    Identifier.fromNamespaceAndPath(XibaoCore.MOD_ID, "textures/particles/red_snow.png"),
                    Identifier.fromNamespaceAndPath(XibaoCore.MOD_ID, "textures/particles/yellow_snow.png")
            },
            Identifier.fromNamespaceAndPath(XibaoCore.MOD_ID, "textures/backgrounds/xibao.png"),
            Component.translatable("gui.xibao-fly.flowers")
    ),
    BEIBAO(
            XibaoCore.beibao,
            new Identifier[] {
                    Identifier.fromNamespaceAndPath(XibaoCore.MOD_ID, "textures/particles/white_snow.png")
            },
            Identifier.fromNamespaceAndPath(XibaoCore.MOD_ID, "textures/backgrounds/beibao.png"),
            Component.translatable("gui.xibao-fly.snows")
    );
    
    private final Music music;
    private final Identifier[] textures;
    private final Identifier background;
    private final Component particleName;
    
    Stage(Music music, Identifier[] textures, Identifier background, Component particleName) {
        this.music = music;
        this.textures = textures;
        this.background = background;
        this.particleName = particleName;
    }
    
    public Music getMusic() {
        return music;
    }
    
    public Identifier[] getTextures() {
        return textures;
    }
    
    public Identifier getBackground() {
        return background;
    }
    
    public Component getParticleName() {
        return particleName;
    }
    
    public Stage opposite() {
        return switch (this) {
            case XIBAO -> BEIBAO;
            case BEIBAO -> XIBAO;
        };
    }
}
