package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;

public record DiscordIpcPacket(DiscordIpcOpcode opcode, JsonObject data) {
}
