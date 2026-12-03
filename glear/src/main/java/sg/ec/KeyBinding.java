package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.atomic.AtomicLong;

public class KeyBinding {
   private static final AtomicLong revision = new AtomicLong();
   private KeyBindMode mode;
   private int keyCode;

   public KeyBindMode getMode() {
      return this.mode;
   }

   public KeyBinding(KeyBindMode mode, int keyCode) {
      this.mode = mode;
      this.keyCode = keyCode;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   public void setKeyCode(int keyCode) {
      if (this.keyCode != keyCode) {
         this.keyCode = keyCode;
         revision.incrementAndGet();
      }
   }

   public static long getRevision() {
      return revision.get();
   }

   public void setMode(KeyBindMode mode) {
      this.mode = mode;
   }
}
