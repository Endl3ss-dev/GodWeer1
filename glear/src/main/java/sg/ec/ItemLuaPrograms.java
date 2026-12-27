package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.util.ArrayList;

public class ItemLuaPrograms {
   private static final String ЕСВ = new String("return");
   private static final String ЕСЬ = new String("return");
   private static final String ЕСУ = new String("return");
   private static final String ЕСб = new String("return");
   public static ArrayList<ItemLuaScript> handAddons = new ArrayList<>();
   public static ArrayList<ItemLuaScript> handRelativeAddons = new ArrayList<>();
   public static ArrayList<ItemLuaScript> itemAddons = new ArrayList<>();
   public static ArrayList<ItemModelLuaScript> itemModelAddons = new ArrayList<>();
   public static ItemLuaScript handPose;
   public static ItemLuaScript handRelativePose;
   public static ItemLuaScript itemPose;
   public static ItemModelLuaScript itemModel;

   static {
      try {
         handPose = new ItemLuaScript(ЕСВ);
         handRelativePose = new ItemLuaScript(ЕСЬ);
         itemPose = new ItemLuaScript(ЕСУ);
         itemModel = new ItemModelLuaScript(ЕСб);
      } catch (IOException var1) {
         throw new RuntimeException(var1);
      }
   }
}
