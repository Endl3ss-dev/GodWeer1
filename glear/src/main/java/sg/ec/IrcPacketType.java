package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPacketType {
   private final String name;
   private final IrcPacketDirection direction;
   private String data = "";

   public String getName() {
      return this.name;
   }

   public IrcPacketType(String name, IrcPacketDirection direction) {
      this.name = name;
      this.direction = direction;
   }

   @Override
   public boolean equals(Object other) {
      return other instanceof IrcPacketType type ? this.name.equals(type.getName()) && this.direction.equals(type.getDirection()) : super.equals(other);
   }

   public void setData(String data) {
      this.data = data;
   }

   public IrcPacketDirection getDirection() {
      return this.direction;
   }

   public IrcPacketType(String name, IrcPacketDirection direction, String data) {
      this.name = name;
      this.direction = direction;
      this.data = data;
   }

   public String getData() {
      return this.data;
   }
}
