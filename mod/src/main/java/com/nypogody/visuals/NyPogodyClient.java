package com.nypogody.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.io.*;
import java.nio.file.Path;
import java.util.Properties;

public final class NyPogodyClient implements ClientModInitializer {
 public static final String[] CATEGORIES={"VISUALS","HUD","MOVEMENT"};
 public static final String[] MODULES={"Fullbright","Custom Crosshair","FPS Counter","Coordinates","Keystrokes","Zoom"};
 public static final String[] DESCRIPTIONS={"Максимальная яркость мира","Кастомный красный прицел","Счётчик кадров","XYZ координаты игрока","Интерактивные WASD клавиши","Удерживай C для приближения"};
 public static final boolean[] DEFAULTS={false,true,true,false,true,true};
 private static final boolean[] enabled=DEFAULTS.clone();
 private static final Path CONFIG=FabricLoader.getInstance().getConfigDir().resolve("ny-pogody-visuals.properties");
 private static KeyBinding openGui; private static double oldGamma=1; private static boolean gammaSaved;
 private static int oldFov=70; private static boolean zooming;
 @Override public void onInitializeClient(){
  load();
  openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.ny_pogody.open_gui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,"category.ny_pogody"));
  ClientTickEvents.END_CLIENT_TICK.register(c->{while(openGui.wasPressed())if(c.currentScreen==null)c.setScreen(new NyClickGuiScreen());tick(c);});
  HudRenderCallback.EVENT.register((ctx,tickDelta)->hud(MinecraftClient.getInstance(),ctx));
 }
 public static boolean isEnabled(int i){return enabled[i];}
 public static void toggle(int i){enabled[i]=!enabled[i];save();}
 private static void tick(MinecraftClient c){
  if(c.player==null){gammaSaved=false;zooming=false;return;}
  if(enabled[0]){if(!gammaSaved){oldGamma=c.options.getGamma().getValue();gammaSaved=true;}c.options.getGamma().setValue(16.0);}
  else if(gammaSaved){c.options.getGamma().setValue(oldGamma);gammaSaved=false;}
  boolean z=enabled[5]&&c.currentScreen==null&&InputUtil.isKeyPressed(c.getWindow(),GLFW.GLFW_KEY_C);
  if(z&&!zooming)oldFov=c.options.getFov().getValue();
  if(z)c.options.getFov().setValue(Math.max(30,oldFov/3));
  else if(zooming)c.options.getFov().setValue(oldFov);
  zooming=z;
 }
 private static void hud(MinecraftClient c,DrawContext d){
  if(c.player==null||c.options.hudHidden)return;int y=8;
  if(enabled[2]){d.drawText(c.textRenderer,c.getCurrentFps()+" FPS",8,y,0xFFFF5268,true);y+=13;}
  if(enabled[3]){var p=c.player.getBlockPos();d.drawText(c.textRenderer,"XYZ  "+p.getX()+"  "+p.getY()+"  "+p.getZ(),8,y,0xFFEAEAF0,true);y+=13;}
  if(enabled[4]){int x=8,b=y+5;key(d,c,"W",x+18,b-18,GLFW.GLFW_KEY_W);key(d,c,"A",x,b,GLFW.GLFW_KEY_A);key(d,c,"S",x+18,b,GLFW.GLFW_KEY_S);key(d,c,"D",x+36,b,GLFW.GLFW_KEY_D);}
  if(enabled[1]){int x=d.getScaledWindowWidth()/2,yc=d.getScaledWindowHeight()/2;d.fill(x-7,yc,x-2,yc+1,0xFFFF4058);d.fill(x+2,yc,x+7,yc+1,0xFFFF4058);d.fill(x,yc-7,x+1,yc-2,0xFFFF4058);d.fill(x,yc+2,x+1,yc+7,0xFFFF4058);}
 }
 private static void key(DrawContext d,MinecraftClient c,String s,int x,int y,int k){boolean down=InputUtil.isKeyPressed(c.getWindow(),k);d.fill(x,y,x+16,y+16,down?0xFFFF4058:0xB91A1B24);d.drawCenteredTextWithShadow(c.textRenderer,Text.literal(s),x+8,y+4,0xFFFFFFFF);}
 private static void load(){Properties p=new Properties();try(InputStream in=java.nio.file.Files.newInputStream(CONFIG)){p.load(in);for(int i=0;i<MODULES.length;i++)enabled[i]=Boolean.parseBoolean(p.getProperty(MODULES[i],""+DEFAULTS[i]));}catch(IOException ignored){}}
 private static void save(){Properties p=new Properties();for(int i=0;i<MODULES.length;i++)p.setProperty(MODULES[i],""+enabled[i]);try{java.nio.file.Files.createDirectories(CONFIG.getParent());try(OutputStream o=java.nio.file.Files.newOutputStream(CONFIG)){p.store(o,"NY POGODY VISUALS");}}catch(IOException ignored){}}
}