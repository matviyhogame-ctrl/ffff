package com.nypogody.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import java.util.List;

/** In-game ClickGUI. Controls are visual prototypes in this beta. */
public final class NyClickGuiScreen extends Screen {
    private final List<Module> modules = new ArrayList<>();
    private float smoothAlpha;
    private String category = "VISUALS";
    private int scroll;
    private static final int PANEL_W = 430, PANEL_H = 270;
    public NyClickGuiScreen() {
        super(Text.literal("NY POGODY VISUALS"));
        modules.add(new Module("Fullbright", "VISUALS"));
        modules.add(new Module("Custom Crosshair", "VISUALS"));
        modules.add(new Module("Hit Particles", "VISUALS"));
        modules.add(new Module("ViewModel", "VISUALS"));
        modules.add(new Module("Time Changer", "VISUALS"));
        modules.add(new Module("Weather Changer", "VISUALS"));
        modules.add(new Module("FPS Counter", "HUD"));
        modules.add(new Module("Coordinates", "HUD"));
        modules.add(new Module("Keystrokes", "HUD"));
        modules.add(new Module("Zoom", "MOVEMENT"));
        modules.add(new Module("Custom FOV", "MOVEMENT"));
    }
    @Override protected void init() {
        int x=(width-PANEL_W)/2, y=(height-PANEL_H)/2, tabX=x+18;
        for (String tab : new String[]{"VISUALS","HUD","MOVEMENT"}) {
            final String chosen=tab;
            addDrawableChild(ButtonWidget.builder(Text.literal(tab), b->{category=chosen;scroll=0;rebuild();}).dimensions(tabX,y+54,112,22).build());
            tabX+=118;
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("CLOSE"),b->close()).dimensions(x+PANEL_W-78,y+PANEL_H-34,60,20).build());
        int row=0;
        for (Module m:modules) if(m.category.equals(category)) {
            final Module module=m; int yy=y+91+row*34-scroll;
            if(yy>=y+82 && yy<y+PANEL_H-48)
                addDrawableChild(ButtonWidget.builder(Text.literal(m.name+(m.enabled?"   ON":"   OFF")),b->{module.enabled=!module.enabled;rebuild();}).dimensions(x+24,yy,PANEL_W-48,27).build());
            row++;
        }
    }
    private void rebuild(){clearChildren();init();}
    @Override public void render(DrawContext ctx,int mouseX,int mouseY,float delta){
        smoothAlpha=MathHelper.lerp(Math.min(1f,delta*0.12f+0.015f),smoothAlpha,1f);
        int a=(int)(smoothAlpha*255),x=(width-PANEL_W)/2,y=(height-PANEL_H)/2;
        ctx.fill(0,0,width,height,(int)(0x99050810*smoothAlpha));
        ctx.fill(x-1,y-1,x+PANEL_W+1,y+PANEL_H+1,(a<<24)|0xFF3440);
        ctx.fill(x,y,x+PANEL_W,y+PANEL_H,(a<<24)|0x11131B);
        ctx.fill(x,y,x+PANEL_W,y+3,(a<<24)|0xFF344C);
        ctx.drawText(textRenderer,"NY POGODY",x+20,y+17,0xFFFFF5F6,false);
        ctx.drawText(textRenderer,"VISUALS / CHASE EDITION",x+20,y+32,0xFF9A9BA6,false);
        ctx.drawText(textRenderer,"RIGHT SHIFT  •  CLOSE",x+PANEL_W-158,y+20,0xFF777985,false);
        super.render(ctx,mouseX,mouseY,delta);
        ctx.drawText(textRenderer,"Ну, погоди...",x+20,y+PANEL_H-27,0xFFB7A0A5,false);
    }
    @Override public boolean shouldPause(){return false;}
    private static final class Module { final String name,category; boolean enabled; Module(String n,String c){name=n;category=c;} }
}
