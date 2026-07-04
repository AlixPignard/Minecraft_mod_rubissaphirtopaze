package mod.auteur.rubissaphirtopaze.generationDansLeMonde;

import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;


public class PlacementDeMinerai {
	public static List<PlacementModifier> placementDeMinerai(PlacementModifier p_195347_, PlacementModifier p_195348_) {
		return List.of(p_195347_, InSquarePlacement.spread(), p_195348_, BiomeFilter.biome());
	}

	public static List<PlacementModifier> placementDeMineraiCommun(int pCount, PlacementModifier pHeightRange) {
		return placementDeMinerai(CountPlacement.of(pCount), pHeightRange);
	}

	public static List<PlacementModifier> placementDeMineraiRare(int pChance, PlacementModifier pHeightRange) {
		return placementDeMinerai(RarityFilter.onAverageOnceEvery(pChance), pHeightRange);
	}
}
