package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class CustomIrcPacketType {
   private final String name;
   private final CustomIrcAudience audience;
   private String data;

   public String getData() {
      return this.data;
   }

   public String getName() {
      return this.name;
   }

   public CustomIrcAudience getAudience() {
      return this.audience;
   }

   public void setData(String data) {
      this.data = data;
   }

   public CustomIrcPacketType(String name, CustomIrcAudience audience, String data) {
      this.name = name;
      this.audience = audience;
      this.data = data;
   }
}
