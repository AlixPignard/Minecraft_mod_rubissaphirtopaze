package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.generationDansLeMonde.ConfigurationDesFonctionnalites;
import mod.auteur.rubissaphirtopaze.generationDansLeMonde.FonctionnaliteDePlacement;
import mod.auteur.rubissaphirtopaze.generationDansLeMonde.OutilDeModificationDeBiome;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;


public class GenerateurDObjetGenereDansLeMonde extends DatapackBuiltinEntriesProvider {
	public static final RegistrySetBuilder BUILDER =
		new RegistrySetBuilder()
			.add(Registries.CONFIGURED_FEATURE, ConfigurationDesFonctionnalites::boostrap)
			.add(Registries.PLACED_FEATURE, FonctionnaliteDePlacement::bootstrap)
			.add(ForgeRegistries.Keys.BIOME_MODIFIERS, OutilDeModificationDeBiome::bootstrap);


	public GenerateurDObjetGenereDansLeMonde(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries, BUILDER, Set.of(RubisSaphirTopaze.modId));
	}
}
