package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.Identifier;

public record HatDefinition(String key, String displayName, Identifier texture, CosmeticModel model) {
}
