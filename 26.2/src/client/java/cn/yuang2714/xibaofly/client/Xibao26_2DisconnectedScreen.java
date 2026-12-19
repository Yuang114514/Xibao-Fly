package cn.yuang2714.xibaofly.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

public class Xibao26_2DisconnectedScreen extends XibaoDisconnectedScreen {
    public Xibao26_2DisconnectedScreen(
            Screen parent, Component title,
            DisconnectionDetails details, Component buttonText
    ) {
        super(parent, title, details, buttonText);
    }
    
    @Override
    public void extractBackground(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        //Do nothing
    }
    
    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        renderBeforeSuper(graphics);
        super.extractRenderState(graphics, mouseX, mouseY, a);
        renderAfterSuper(graphics);
    }
}
