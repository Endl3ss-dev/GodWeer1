package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ProxyEndpoint {
   private final ProxyEndpoint.Type type;
   private final String host;
   private final int port;
   private final String Щк;
   private final String Щ3;

   public int getPort() {
      return this.port;
   }

   public String хд() {
      return this.Щк;
   }

   public String getHost() {
      return this.host;
   }

   public ProxyEndpoint.Type getType() {
      return this.type;
   }

   public String х1() {
      return this.Щ3;
   }

   public ProxyEndpoint(ProxyEndpoint.Type type, String host, int port, String value1, String value2) {
      this.type = type;
      this.host = host;
      this.port = port;
      this.Щк = value1;
      this.Щ3 = value2;
   }

   public static enum Type {
      HTTP,
      SOCKS4,
      SOCKS5;
   }
}
