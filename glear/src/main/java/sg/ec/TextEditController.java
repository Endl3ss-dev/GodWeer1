package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.apache.commons.lang3.StringUtils;

public class TextEditController {
   private final TextEditController.InputType inputType;
   private Runnable commitCallback = null;
   private Runnable pendingCommit = null;
   private boolean focused = false;
   private boolean leftControlDown = false;
   private String text = "";
   private static final String DECIMAL_POINT = new String(".");
   private static final String DECIMAL_COMMA = new String(",");

   public Runnable getCommitCallback() {
      return this.commitCallback;
   }

   public void keyReleased(int keyCode) {
      if (this.focused && keyCode == 341) {
         this.leftControlDown = false;
      }
   }

   public float parseFloatOr(float fallback) {
      try {
         return Float.parseFloat(this.text);
      } catch (NumberFormatException var3) {
         return fallback;
      }
   }

   public boolean isLeftControlDown() {
      return this.leftControlDown;
   }

   public void keyPressed(int keyCode) {
      if (this.focused) {
         if (keyCode == 341) {
            this.leftControlDown = true;
         } else if (!this.text.isEmpty() && keyCode == 259) {
            this.text = this.text.substring(0, this.text.length() - 1);
         } else if (keyCode == 257 || keyCode == 256) {
            this.focused = false;
            this.commitPending();
         }
      }
   }

   public String getText() {
      return this.text;
   }

   public Runnable getPendingCommit() {
      return this.pendingCommit;
   }

   public void mouseClicked(float mouseX, float mouseY, float x, float y, float width, float height, String initialText, int button) {
      if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)x, (double)y, (double)width, (double)height) && button == 0) {
         this.text = initialText;
         this.focused = true;
         this.pendingCommit = this.commitCallback;
      } else {
         this.commitPending();
         this.focused = false;
      }
   }

   public TextEditController.InputType getInputType() {
      return this.inputType;
   }

   public void setFocused(boolean value) {
      this.focused = value;
   }

   public TextEditController(TextEditController.InputType type) {
      this.inputType = type;
   }

   public boolean isFocused() {
      return this.focused;
   }

   public void typeText(String value) {
      if (this.focused) {
         if (this.inputType == TextEditController.InputType.NUMBER) {
            if (StringUtils.isNumeric(value)) {
               this.text = this.text + value;
            } else if (value.equals(DECIMAL_POINT) || value.equals(DECIMAL_COMMA)) {
               this.text = this.text + ".";
            }
         } else if (this.inputType == TextEditController.InputType.STRING) {
            this.text = this.text + value;
         }
      }
   }

   public void setCommitCallback(Runnable callback) {
      this.commitCallback = callback;
   }

   private void commitPending() {
      if (this.pendingCommit != null) {
         this.pendingCommit.run();
         this.pendingCommit = null;
      }
   }

   public void setText(String value) {
      this.text = value;
   }

   public static enum InputType {
      NUMBER,
      STRING;
   }
}
