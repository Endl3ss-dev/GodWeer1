package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public record CrystalBreakTarget(EndCrystal crystal, float enemyDamage, float selfDamage) {
}
