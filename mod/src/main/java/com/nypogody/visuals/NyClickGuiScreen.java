package com.nypogody.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class NyClickGuiScreen extends Screen {
 private static final int W=520,H=340; private String category="VISUALS";private double anim;private int scroll;
 public NyClickGuiScreen(){super(Text.literal("NY POGODY VISUALS"));}
 @Override public void render(DrawContext c,int mx,int my,float delta){
  anim+=(1-anim)*Math.min(1,delta*.22+.035);int a=(int)(anim*255),x=(width-W)/2,y=(height-H)/2;
  c.fill(0,0,width,height,((int)(anim*150)<<24)|0x05060B);fill(c,x-1,y-1,x+W+1,y+H+1,0xFF542630,a);fill(c,x,y,x+W,y+H,0xFF101117,a);fill(c,x,y,x+4,y+H,0xFFFF4058,a);
  c.drawText(textRenderer,"NY POGODY",x+22,y+17,0xFFFFF4F5,true);c.drawText(textRenderer,"VISUALS CLIENT  /  CHASE EDITION",x+22,y+32,0xFF92939E,false);c.drawText(textRenderer,"RIGHT SHIFT  •  ESC",x+W-132,y+22,0xFF777985,false);
  int tx=x+20;for(String t:NyPogodyClient.CATEGORIES){boolean s=category.equals(t);fill(c,tx,y+57,tx+112,y+84,s?0xFF42202A:0xFF1A1B23,a);if(s)fill(c,tx,y+81,tx+112,y+84,0xFFFF4058,a);c.drawCenteredTextWithShadow(textRenderer,Text.literal(t),tx+56,y+66,s?0xFFFF7183:0xFF9B9CA6);tx+=118;}
  int row=0;for(int i=0;i<NyPogodyClient.MODULES.length;i++){String cat=i<2?"VISUALS":i<5?"HUD":"MOVEMENT";if(!cat.equals(category))continue;int ry=y+98+row++*43-scroll;if(ry<y+91||ry>y+H-58)continue;boolean on=NyPogodyClient.isEnabled(i);boolean hover=mx>=x+20&&mx<=x+W-20&&my>=ry&&my<=ry+36;fill(c,x+20,ry,x+W-20,ry+36,hover?0xFF29252E:0xFF1A1B22,a);c.drawText(textRenderer,NyPogodyClient.MODULES[i],x+32,ry+7,0xFFF1EEF0,true);c.drawText(textRenderer,NyPogodyClient.DESCRIPTIONS[i],x+32,ry+21,0xFF858691,false);fill(c,x+W-78,ry+9,x+W-32,ry+27,on?0xFF71303C:0xFF30313A,a);c.drawCenteredTextWithShadow(textRenderer,Text.literal(on?"ON":"OFF"),x+W-55,ry+14,on?0xFFFFA0AA:0xFFB6B6BF);}
  fill(c,x+20,y+H-43,x+W-20,y+H-42,0xFF30313A,a);c.drawText(textRenderer,"Ну, погоди!  •  Настройки сохраняются автоматически",x+22,y+H-29,0xFF888994,false);c.drawText(textRenderer,"ESC TO CLOSE",x+W-105,y+H-29,0xFFB9A0A5,false);
 }
 private static void fill(DrawContext c,int x1,int y1,int x2,int y2,int color,int alpha){c.fill(x1,y1,x2,y2,((alpha&255)<<24)|(color&0xFFFFFF));}
 @Override public boolean mouseClicked(double mx,double my,int button){if(button!=0)return super.mouseClicked(mx,my,button);int x=(width-W)/2,y=(height-H)/2,tx=x+20;for(String t:NyPogodyClient.CATEGORIES){if(mx>=tx&&mx<=tx+112&&my>=y+57&&my<=y+84){category=t;scroll=0;return true;}tx+=118;}int row=0;for(int i=0;i<NyPogodyClient.MODULES.length;i++){String cat=i<2?"VISUALS":i<5?"HUD":"MOVEMENT";if(!cat.equals(category))continue;int ry=y+98+row++*43-scroll;if(mx>=x+20&&mx<=x+W-20&&my>=ry&&my<=ry+36){NyPogodyClient.toggle(i);return true;}}return super.mouseClicked(mx,my,button);}
 @Override public boolean mouseScrolled(double x,double y,double h,double v){scroll=Math.max(0,Math.min(100,scroll-(int)(v*24)));return true;}
 @Override public boolean keyPressed(int key,int scan,int mods){if(key==GLFW.GLFW_KEY_ESCAPE||key==GLFW.GLFW_KEY_RIGHT_SHIFT){close();return true;}return super.keyPressed(key,scan,mods);}
 @Override public boolean shouldPause(){return false;}
}