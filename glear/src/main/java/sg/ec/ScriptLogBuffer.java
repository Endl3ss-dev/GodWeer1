package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.time.Instant;
import java.util.ArrayDeque;
import java.util.List;

public final class ScriptLogBuffer {
   private final ArrayDeque<ScriptLogBuffer.Entry> entries = new ArrayDeque<>();
   private long lastId;

   public synchronized List<ScriptLogBuffer.Entry> getSince(long afterId, String level) {
      return this.entries.stream().filter(var3x -> var3x.id() > afterId && (level.isEmpty() || level.equals(var3x.level()))).toList();
   }

   public synchronized long getLastId() {
      return this.lastId;
   }

   public synchronized void clear() {
      this.entries.clear();
   }

   public synchronized void append(String script, String level, String message) {
      String text = String.valueOf(message);
      this.entries.addLast(new ScriptLogBuffer.Entry(++this.lastId, Instant.now().toString(), script, level, text.substring(0, Math.min(4000, text.length()))));

      while (this.entries.size() > 500) {
         this.entries.removeFirst();
      }
   }

   public static record Entry(long id, String time, String script, String level, String message) {
   }
}
