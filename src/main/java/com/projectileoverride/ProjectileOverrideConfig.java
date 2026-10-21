package com.projectileoverride;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(ProjectileOverrideConfig.CONFIG_GROUP)
public interface ProjectileOverrideConfig extends Config
{
	public static final String CONFIG_GROUP = "projectileoverride";

    @ConfigItem(
        keyName = "akkha",
        name = "Akkha",
        description = "Projectile override for Akkha"
    )
    default BossProjectiles Akkha() 
	{
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "bork",
		name = "Bork",
		description = "Projectile override for The Smorks attacks within the Fractured Archive"
	)
	default BossProjectiles Bork()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "cerberus",
		name = "Cerberus",
		description = "Projectile override for Cerberus"
	)
	default BossProjectiles Cerberus() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "dks",
		name = "DKS",
		description = "Projectile override for the Dagganoth Kings"
	)
	default BossProjectiles DagganothKings() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "dagonhai-elder",
		name = "Dagon'hai Elder",
		description = "Projectile override for Dagon'hai Elder within the Fractured Archive"
	)
	default BossProjectiles DagonhaiElder()
	{
		return BossProjectiles.DEFAULT;
	}

    @ConfigItem(
        keyName = "demonic-gorilla",
        name = "Demonic Gorilla",
        description = "Projectile override for demonic gorillas"
    )
    default BossProjectiles DemonicGorillas()
    {
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "dom",
		name = "Doom",
		description = "Projectile override for Doom of Mokhaiotl"
	)
	default BossProjectiles DoomOfMokhaiotl()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "dom-rocks",
		name = "Doom rocks",
		description = "Projectile override for Doom of Mokhaiotl rocks"
	)
	default BossProjectiles DoomOfMokhaiotlRocks()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "hueycoatl",
		name = "Hueycoatl",
		description = "Projectile override for Hueycoatl"
	)
	default BossProjectiles Hueycoatl() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "hunllefnormal",
		name = "Hunllef",
		description = "Projectile override for normal Hunllef"
	)
	default BossProjectiles HunllefNormal() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "hunllefcorrupted",
		name = "Hunllef (Corrupted)",
		description = "Projectile override for corrupted Hunllef"
	)
	default BossProjectiles HunllefCorrupted() 
	{
		return BossProjectiles.DEFAULT;
	}

    @ConfigItem(
        keyName = "hdyra",
        name = "Hydra",
        description = "Projectile override for Alchemical Hydra and smaller hydras"
    )
    default BossProjectiles AlchemicalHydra() 
	{
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "inferno",
		name = "Inferno",
		description = "Projectile override for the blobs in the Inferno"
	)
	default BossProjectiles Inferno() 
	{
		return BossProjectiles.DEFAULT;
	}

    @ConfigItem(
        keyName = "kalphite-queen",
        name = "Kalphite Queen",
        description = "Projectile override for the Kalphite Queen"
    )
    default BossProjectiles KalphiteQueen() 
	{
        return BossProjectiles.DEFAULT;
    }

    @ConfigItem(
        keyName = "kree-arra",
        name = "Kree Arra",
        description = "Projectile override for Kree Arra"
    )
    default BossProjectiles KreeArra() 
	{
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "leviathan",
		name = "Leviathan",
		description = "Projectile override for Leviathan"
	)
	default BossProjectiles Leviathan() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "maggot-king",
		name = "Maggot King",
		description = "Projectile override for Maggot King"
	)
	default BossProjectiles MaggotKing() 
	{
		return BossProjectiles.DEFAULT;
	}

    @ConfigItem(
        keyName = "manticore",
        name = "Manticore",
        description = "Projectile override for Manticores within the Fortis Colosseum"
    )
    default BossProjectiles Manticore() 
	{
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "moia",
		name = "Moia",
		description = "Projectile override for Moia within the Fractured Archive"
	)
	default BossProjectiles Moia()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "ocellus",
		name = "Ocellus",
		description = "Projectile override for Ocellus within the Fractured Archive"
	)
	default BossProjectiles Ocellus()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "olm",
		name = "Olm",
		description = "Projectile override for the prayer-disabling orbs of Olm in the Chambers of Xeric"
	)
	default BossProjectiles Olm() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "olm-autos",
		name = "Olm autos",
		description = "Projectile override for the standard magic and ranged attacks of Olm in the Chambers of Xeric"
	)
	default BossProjectiles OlmAutos()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "scurrius",
		name = "Scurrius",
		description = "Projectile override for Scurrius"
	)
	default BossProjectiles Scurrius() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "sotetseg",
		name = "Sotetseg",
		description = "Projectile override for Sotetseg in the Theatre of Blood"
	)
	default BossProjectiles Sotetseg() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
        keyName = "tormented-demon",
        name = "Tormented Demon",
        description = "Projectile override for Tormented Demons within the Ancient Guthixian Temple"
    )
    default BossProjectiles TormentedDemon() 
	{
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "vardorvis",
		name = "Vardorvis",
		description = "Projectile override for Vardorvis"
	)
	default BossProjectiles Vardorvis() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "wardens",
		name = "Wardens",
		description = "Projectile override for Wardens in the Tombs of Amascut"
	)
	default BossProjectiles Wardens() 
	{
		return BossProjectiles.DEFAULT;
	}

    @ConfigItem(
        keyName = "wardens-divine",
        name = "Wardens divine",
        description = "Projectile override for the divine projectiles of the Wardens in the Tombs of Amascut"
    )
    default BossProjectiles WardensDivine() 
	{
        return BossProjectiles.DEFAULT;
    }

	@ConfigItem(
		keyName = "whisperer",
		name = "Whisperer",
		description = "Projectile override for the Whisperer"
	)
	default BossProjectiles Whisperer() 
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "xarth",
		name = "Xarth",
		description = "Projectile override for Xarth within the Fractured Archive"
	)
	default BossProjectiles Xarth()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "zebak",
		name = "Zebak",
		description = "Projectile override for regular Zebak attacks"
	)
	default BossProjectiles Zebak()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "zebak-rocks",
		name = "Zebak rocks",
		description = "Projectile override for the rocks and jugs attacks of Zebak"
	)
	default BossProjectiles ZebakRocks()
	{
		return BossProjectiles.DEFAULT;
	}

	@ConfigItem(
		keyName = "zulrah",
		name = "Zulrah",
		description = "Projectile override for Zulrah"
	)
	default BossProjectiles Zulrah() 
	{
		return BossProjectiles.DEFAULT;
	}
}
