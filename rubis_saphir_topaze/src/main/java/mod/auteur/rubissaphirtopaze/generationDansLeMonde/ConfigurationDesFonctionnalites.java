package mod.auteur.rubissaphirtopaze.generationDansLeMonde;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraftforge.common.Tags;

import java.util.List;


public class ConfigurationDesFonctionnalites {
	// la clé doit être différente pour le monde classique, les enfers et le monde de la fin
	public static final ResourceKey<ConfiguredFeature<?, ?>> cleDeMineraiDeRubis = registerKey("minerai_de_rubis");
	public static final ResourceKey<ConfiguredFeature<?, ?>> cleDeMineraiDeSaphir = registerKey("minerai_de_saphir");
	public static final ResourceKey<ConfiguredFeature<?, ?>> cleDeMineraiDeTopazeDuNether = registerKey("minerai_de_topaze_du_nether");
	public static final ResourceKey<ConfiguredFeature<?, ?>> cleDeMineraiDAmethysteDeLEnd = registerKey("minerai_d_amethyste_de_l_end");

	// erreur dans le code source : boostrap à la place de bootstrap
	public static void boostrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
		RuleTest rocheRemplacable = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
		RuleTest rocheDesProfondeursRemplacable = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
		RuleTest solDuNetherRemplacable = new TagMatchTest(Tags.Blocks.NETHERRACK);
		RuleTest rocheDeLEndRemplacable = new TagMatchTest(Tags.Blocks.END_STONES);

		List<OreConfiguration.TargetBlockState> mineraiDeRubis =
			List.of(
					OreConfiguration.target(rocheRemplacable, BlocDeRubis.mineraiDeRubis.get().defaultBlockState()),
					OreConfiguration.target(rocheDesProfondeursRemplacable, BlocDeRubis.mineraiDeRubisDesProfondeurs.get().defaultBlockState())
				);

		List<OreConfiguration.TargetBlockState> mineraiDeSaphir =
			List.of(
					OreConfiguration.target(rocheRemplacable, BlocDeRubis.mineraiDeSaphir.get().defaultBlockState()),
					OreConfiguration.target(rocheDesProfondeursRemplacable, BlocDeRubis.mineraiDeSaphirDesProfondeurs.get().defaultBlockState())
				);

		List<OreConfiguration.TargetBlockState> mineraiDeTopaze =
			List.of(
					OreConfiguration.target(solDuNetherRemplacable, BlocDeRubis.mineraiDeTopaze.get().defaultBlockState())
				);

		List<OreConfiguration.TargetBlockState> mineraiDAmethyste =
			List.of(
					OreConfiguration.target(rocheDeLEndRemplacable, BlocDeRubis.mineraiDAmethyste.get().defaultBlockState())
				);

		// taille du fillon = 4
		register(context, cleDeMineraiDeRubis, Feature.ORE, new OreConfiguration(mineraiDeRubis,4));
		register(context, cleDeMineraiDeSaphir, Feature.ORE, new OreConfiguration(mineraiDeSaphir, 4));
		register(context, cleDeMineraiDeTopazeDuNether, Feature.ORE, new OreConfiguration(mineraiDeTopaze, 4));
		register(context, cleDeMineraiDAmethysteDeLEnd, Feature.ORE, new OreConfiguration(mineraiDAmethyste, 4));
	}





	public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, name));
	}

	private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
		context.register(key, new ConfiguredFeature<>(feature, configuration));
	}
}
