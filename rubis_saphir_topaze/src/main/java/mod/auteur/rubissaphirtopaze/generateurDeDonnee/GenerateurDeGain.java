package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.generateurDeDonnee.generateurDeGain.GenerateurDeGainDeBloc;

import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.Set;
import java.util.List;


public class GenerateurDeGain {
	public static LootTableProvider create(PackOutput sortie) {
		return new LootTableProvider(sortie, Set.of(), List.of(new LootTableProvider.SubProviderEntry(GenerateurDeGainDeBloc::new, LootContextParamSets.BLOCK)));
	}
}