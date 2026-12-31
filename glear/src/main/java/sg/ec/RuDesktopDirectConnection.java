package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.Closeable;
import java.io.IOException;
import java.net.BindException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
public final class RuDesktopDirectConnection implements Closeable {
   private final Set<Closeable> И = new HashSet<>();
   private final CompletableFuture<Socket> field_41d__CompletableFuture_177i7g1 = new CompletableFuture<>();
   private final ServerSocket field_41d__ServerSocket_4nxoad;
   private final InetSocketAddress Щ;
   private final RuDesktopDirectConnection.SocketConnector З;
   private volatile boolean хЧ;
   private final ConcurrentHashMap<String, String> 必 = new ConcurrentHashMap<>();
   private static final String с4б = new String("Direct connection stopped");
   private static final String с4С = new String("Direct connection interrupted");
   private static final String с4д = new String("Direct connection stopped");
   private static final String с4И = new String("Dimasik-RuDesktop-punch");
   private static final String с49 = new String("Direct connection stopped");
   private static final String с4к = new String("Direct connection stopped");
   private static final String с43 = new String("LAN ");
   private static final String с4衣 = new String("NAT ");
   private static final long с4Х = 100L;
   private static final String с41 = new String("incoming");

   @Override
   public synchronized void close() {
      this.хЧ = true;
      this.field_41d__CompletableFuture_177i7g1.completeExceptionally(new IOException(с4к));

      for (Closeable var2 : this.И) {
         try {
            var2.close();
         } catch (IOException var4) {
         }
      }

      this.И.clear();
   }

   private synchronized void и(Closeable var1) throws IOException {
      if (this.хЧ) {
         var1.close();
         throw new IOException(с49);
      } else {
         this.И.add(var1);
      }
   }

   private void и(InetSocketAddress var1, InetSocketAddress var2, long var3) {
      р(() -> {
         while (this.щ(var3)) {
            Socket var5 = new Socket();

            try {
               this.и(var5);
               var5.setReuseAddress(true);
               if (var2 != null) {
                  var5.bind(var2);
               }

               var5.connect(var1, 1000);
               this.Ф(var5);
            } catch (IOException var8) {
               this.必.put((var2 == null ? с43 : с4衣) + var1, String.valueOf(var8.getMessage()));
               this.У(var5);
               if (var8 instanceof BindException) {
                  return;
               }
            }

            if (this.щ(var3)) {
               try {
                  Thread.sleep(100L);
               } catch (InterruptedException var7) {
                  Thread.currentThread().interrupt();
                  return;
               }
            }
         }
      });
   }

   InetSocketAddress method_438__InetSocketAddress_1b1wuq6() {
      return this.Щ;
   }

   private static void р(Runnable var0) {
      Thread.ofPlatform().daemon().name(с4И).start(var0);
   }

   private synchronized void У(Closeable var1) {
      this.И.remove(var1);

      try {
         var1.close();
      } catch (IOException var3) {
      }
   }

   private void Ф(Socket var1) throws IOException {
      Socket var2 = null;
      boolean var3 = false;

      try {
         this.и(var1);
         var1.setSoTimeout(3000);
         var1.setTcpNoDelay(true);
         var2 = this.З.С(var1);
         synchronized (this) {
            this.и(var2);
            if (var2 != var1) {
               this.И.remove(var1);
            }

            var3 = this.field_41d__CompletableFuture_177i7g1.complete(var2);
         }
      } finally {
         if (!var3) {
            if (var2 != null) {
               this.У(var2);
            }

            this.У(var1);
         }
      }
   }

   RuDesktopDirectConnection(InetSocketAddress var1, RuDesktopDirectConnection.SocketConnector var2) throws IOException {
      this.З = var2;
      this.field_41d__ServerSocket_4nxoad = new ServerSocket();

      try {
         this.field_41d__ServerSocket_4nxoad.setReuseAddress(true);
         this.field_41d__ServerSocket_4nxoad.bind(var1);
         this.field_41d__ServerSocket_4nxoad.setSoTimeout(250);
      } catch (IOException var4) {
         this.field_41d__ServerSocket_4nxoad.close();
         throw var4;
      }

      this.Щ = (InetSocketAddress)this.field_41d__ServerSocket_4nxoad.getLocalSocketAddress();
      this.И.add(this.field_41d__ServerSocket_4nxoad);
   }

   Socket и(InetSocketAddress var1, InetSocketAddress var2, int var3) throws IOException {
      long var4 = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos((long)var3);
      р(() -> {
         while (this.щ(var4)) {
            try {
               this.Ф(this.field_41d__ServerSocket_4nxoad.accept());
            } catch (SocketTimeoutException var41) {
            } catch (IOException var5) {
               this.必.put(с41, var5.getMessage());
            }
         }
      });
      if (var1 != null) {
         this.и(var1, null, var4);
      }

      if (var2 != null) {
         this.и(var2, this.Щ, var4);
      }

      Socket var7;
      try {
         Socket var6 = this.field_41d__CompletableFuture_177i7g1.get((long)var3, TimeUnit.MILLISECONDS);
         synchronized (this) {
            if (this.хЧ) {
               throw new IOException(с4б);
            }

            this.И.remove(var6);
            this.close();
         }

         var7 = var6;
      } catch (InterruptedException var16) {
         Thread.currentThread().interrupt();
         throw new IOException(с4С, var16);
      } catch (ExecutionException var17) {
         throw new IOException(с4д, var17.getCause());
      } catch (TimeoutException var181) {
         throw new IOException("Direct connection timeout: " + this.必);
      } finally {
         this.close();
      }

      return var7;
   }

   private boolean щ(long var1) {
      return !this.хЧ && !this.field_41d__CompletableFuture_177i7g1.isDone() && System.nanoTime() < var1;
   }

   @FunctionalInterface
   interface SocketConnector {
      Socket С(Socket var1) throws IOException;
   }
}
