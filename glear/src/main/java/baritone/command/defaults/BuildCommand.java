package baritone.command.defaults;


import baritone.Baritone;
import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.datatypes.RelativeBlockPos;
import baritone.api.command.datatypes.RelativeFile;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandInvalidStateException;
import baritone.api.utils.BetterBlockPos;
import baritone.utils.schematic.SchematicSystem;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Stream;
import org.apache.commons.io.FilenameUtils;

public class BuildCommand extends Command {
   private final File schematicsDir;

   @Override
   public Stream<String> tabComplete(String var1, IArgConsumer var2) throws CommandException {
      if (var2.hasExactlyOne()) {
         return RelativeFile.tabComplete(var2, this.schematicsDir);
      } else if (var2.has(2)) {
         var2.get();
         return var2.tabCompleteDatatype(RelativeBlockPos.INSTANCE);
      } else {
         return Stream.empty();
      }
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Build a schematic from a file.",
         "",
         "Usage:",
         "> build <filename> - Loads and builds '<filename>.schematic'",
         "> build <filename> <x> <y> <z> - Custom position"
      );
   }

   @Override
   public String getShortDesc() {
      return "Build a schematic";
   }

   public BuildCommand(IBaritone var1) {
      super(var1, "build");
      this.schematicsDir = new File(var1.getPlayerContext().minecraft().gameDirectory, "schematics");
   }

   @Override
   public void execute(String var1, IArgConsumer var2) throws CommandException {
      File var3 = var2.<File, File, RelativeFile>getDatatypePost(RelativeFile.INSTANCE, this.schematicsDir).getAbsoluteFile();
      File sx = var3;
      if (FilenameUtils.getExtension(var3.getAbsolutePath()).isEmpty()) {
         sx = new File(var3.getAbsolutePath() + "." + Baritone.settings().schematicFallbackExtension.value);
      }

      if (!sx.exists()) {
         if (var3.exists()) {
            throw new CommandInvalidStateException(
               String.format(
                  "Cannot load %s because I do not know which schematic format that is. Please rename the file to include the correct file extension.", sx
               )
            );
         } else {
            throw new CommandInvalidStateException("Cannot find " + sx);
         }
      } else if (!SchematicSystem.INSTANCE.getByFile(sx).isPresent()) {
         StringJoiner sxx = new StringJoiner(", ");
         SchematicSystem.INSTANCE.getFileExtensions().forEach(sxx::add);
         throw new CommandInvalidStateException(String.format("Unsupported schematic format. Reckognized file extensions are: %s", sxx));
      } else {
         BetterBlockPos sxx = this.ctx.playerFeet();
         BetterBlockPos sxxx;
         if (var2.hasAny()) {
            var2.requireMax(3);
            sxxx = var2.getDatatypePost(RelativeBlockPos.INSTANCE, sxx);
         } else {
            var2.requireMax(0);
            sxxx = sxx;
         }

         boolean sxxxx = this.baritone.getBuilderProcess().build(sx.getName(), sx, sxxx);
         if (!sxxxx) {
            throw new CommandInvalidStateException("Couldn't load the schematic. Either your schematic is corrupt or this is a bug.");
         } else {
            this.logDirect(String.format("Successfully loaded schematic for building\nOrigin: %s", sxxx));
         }
      }
   }
}
