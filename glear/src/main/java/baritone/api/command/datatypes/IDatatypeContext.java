package baritone.api.command.datatypes;

import baritone.api.IBaritone;
import baritone.api.command.argument.IArgConsumer;

public interface IDatatypeContext {
   IArgConsumer getConsumer();

   IBaritone getBaritone();
}
