package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;

public class ThemePalette {
   private final String name;
   private final String author;
   private final boolean editable;
   private int[] colors;
   private static final String UNKNOWN_AUTHOR = new String("Unknown");

   public void setColors(int[] colors) {
      this.colors = Arrays.copyOf(colors, colors.length);
   }

   public String getName() {
      return this.name;
   }

   public ThemePalette(String name, String author, boolean editable, int[] colors) {
      this.name = name;
      this.author = author == null ? UNKNOWN_AUTHOR : author;
      this.editable = editable;
      this.colors = Arrays.copyOf(colors, colors.length);
   }

   public int[] getColors() {
      return this.colors;
   }

   public String getAuthor() {
      return this.author;
   }

   public boolean isEditable() {
      return this.editable;
   }

   public int[] copyColors() {
      return Arrays.copyOf(this.colors, this.colors.length);
   }
}
