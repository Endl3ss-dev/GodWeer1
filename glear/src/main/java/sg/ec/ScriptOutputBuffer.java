package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedHashSet;

public class ScriptOutputBuffer {
   private ArrayList<String> lines = new ArrayList<>();

   @ScriptMemberName("out")
   public void append(String line) {
      this.lines.add(line);
   }

   public void clear() {
      this.lines.clear();
   }

   public static <T> ArrayList<T> deduplicate(ArrayList<T> values) {
      LinkedHashSet unique = new LinkedHashSet<>(values);
      values.clear();
      values.addAll(unique);
      return values;
   }

   public ArrayList<String> getLines() {
      return deduplicate(this.lines);
   }
}
