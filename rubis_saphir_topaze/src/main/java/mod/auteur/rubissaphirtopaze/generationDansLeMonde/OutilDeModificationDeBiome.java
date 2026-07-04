package mod.auteur.rubissaphirtopaze.generationDansLeMonde;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;


public class OutilDeModificationDeBiome {
	// ajouter différence rubis et saphir → biome chaud et biome froid

	public static final ResourceKey<BiomeModifier> ajouterLeMineraiDeRubis = registerKey("ajouter_le_minerai_de_rubis");
	public static final ResourceKey<BiomeModifier> ajouterLeMineraiDeSaphir = registerKey("ajouter_le_minerai_de_saphir");
	public static final ResourceKey<BiomeModifier> ajouterLeMineraiDeTopaze = registerKey("ajouter_le_minerai_de_topaze");
	public static final ResourceKey<BiomeModifier> ajouterLeMineraiDAmethyste = registerKey("ajouter_le_minerai_d_amethyste");

	public static void bootstrap(BootstapContext<BiomeModifier> context) {
		HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
		HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

		context.register(
				ajouterLeMineraiDeRubis,
				new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
					biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
					HolderSet.direct(placedFeatures.getOrThrow(FonctionnaliteDePlacement.cleDePlacementDuMineraiDeRubis)),
					GenerationStep.Decoration.UNDERGROUND_ORES
				)
			);

		context.register(
				ajouterLeMineraiDeSaphir,
				new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
					biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
					HolderSet.direct(placedFeatures.getOrThrow(FonctionnaliteDePlacement.cleDePlacementDuMineraiDeSaphir)),
					GenerationStep.Decoration.UNDERGROUND_ORES
				)
			);

		context.register(
				ajouterLeMineraiDeTopaze,
				new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
					biomes.getOrThrow(BiomeTags.IS_NETHER),
					HolderSet.direct(placedFeatures.getOrThrow(FonctionnaliteDePlacement.cleDePlacementDuMineraiDeTopazeDuNether)),
					GenerationStep.Decoration.UNDERGROUND_ORES
				)
			);

		context.register(
				ajouterLeMineraiDAmethyste,
				new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
					biomes.getOrThrow(BiomeTags.IS_END),
					HolderSet.direct(placedFeatures.getOrThrow(FonctionnaliteDePlacement.cleDePlacementDuMineraiDAmethysteDeLEnd)),
					GenerationStep.Decoration.UNDERGROUND_ORES
				)
			);
	}





	private static ResourceKey<BiomeModifier> registerKey(String name) {
		return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, name));
	}
}
