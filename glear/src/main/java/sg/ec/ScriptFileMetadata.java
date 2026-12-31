package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.file.Path;

public record ScriptFileMetadata(
   Path file, String relativePath, String name, String author, String description, boolean shared, String format, long size, long modified
) {
   public String displayName() {
      return this.name != null && !this.name.isBlank() ? this.name : this.file.getFileName().toString();
   }

   public String displayAuthor() {
      return this.author != null && !this.author.isBlank() ? this.author : "неизвестен";
   }
}
