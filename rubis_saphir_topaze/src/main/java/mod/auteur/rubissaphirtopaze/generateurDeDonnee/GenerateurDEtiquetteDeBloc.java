package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;
import mod.auteur.rubissaphirtopaze.objet.outil.Etiquette;

import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.Tags;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;


public class GenerateurDEtiquetteDeBloc extends BlockTagsProvider {
	public GenerateurDEtiquetteDeBloc(PackOutput sortie, CompletableFuture<HolderLookup.Provider> fournisseurDeCherche, @Nullable ExistingFileHelper fichier) {
		super(sortie, fournisseurDeCherche, "forge", fichier);
	}

	@Override
	protected void addTags(HolderLookup.Provider fournisseur) {
		this.tag(Etiquette.Bloc.detectionDeMetal).add(BlocDeRubis.mineraiDeRubis.get()).addTag(Tags.Blocks.ORES);

		this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
			.add(
				BlocDeRubis.mineraiDeRubis.get(),
				BlocDeRubis.mineraiDeRubisDesProfondeurs.get(),
				BlocDeRubis.blocDeRubis.get(),
				BlocDeRubis.mineraiDeSaphir.get(),
				BlocDeRubis.mineraiDeSaphirDesProfondeurs.get(),
				BlocDeRubis.blocDeSaphir.get(),
				BlocDeRubis.mineraiDeTopaze.get(),
				BlocDeRubis.blocDeTopaze.get(),
				BlocDeRubis.mineraiDAmethyste.get(),
				BlocDeRubis.blocDAmethyste.get(),
				BlocDeRubis.mineraiDExperience.get(),
				BlocDeRubis.mineraiDExperienceDesProfondeurs.get(),
				BlocDeRubis.mineraiDExperienceDuNether.get(),
				BlocDeRubis.mineraiDExperienceDeLEnd.get()
			);
		/*
		this.tag(BlockTags.MINEABLE_WITH_AXE)
			.add(
				Blocks.ACACIA_BUTTON,
				Blocks.ACACIA_DOOR,
				Blocks.ACACIA_FENCE,
				Blocks.ACACIA_FENCE_GATE,
				Blocks.ACACIA_LEAVES,
				Blocks.ACACIA_HANGING_SIGN,
				Blocks.ACACIA_LOG,
				Blocks.ACACIA_PLANKS,
				Blocks.ACACIA_PRESSURE_PLATE,
				Blocks.ACACIA_SAPLING,
				Blocks.ACACIA_SIGN,
				Blocks.ACACIA_SLAB,
				Blocks.ACACIA_STAIRS,
				Blocks.ACACIA_TRAPDOOR,
				Blocks.ACACIA_WALL_SIGN,
				Blocks.ACACIA_WALL_HANGING_SIGN,
				Blocks.ACACIA_WOOD,
				Blocks.POTTED_ACACIA_SAPLING,
				Blocks.STRIPPED_ACACIA_LOG,
				Blocks.STRIPPED_ACACIA_WOOD,

				Blocks.ACACIA
			);*/

		//this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add();

		this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
			.add(
				BlocDeRubis.mineraiDeRubis.get(),
				BlocDeRubis.mineraiDeRubisDesProfondeurs.get(),
				BlocDeRubis.blocDeRubis.get(),
				BlocDeRubis.mineraiDeSaphir.get(),
				BlocDeRubis.mineraiDeSaphirDesProfondeurs.get(),
				BlocDeRubis.blocDeSaphir.get(),
				BlocDeRubis.mineraiDExperience.get(),
				BlocDeRubis.mineraiDExperienceDesProfondeurs.get()
			);

		this.tag(Etiquette.Bloc.outilEnRubisNecessaire)
			.add(
				BlocDeRubis.mineraiDeTopaze.get(),
				BlocDeRubis.blocDeTopaze.get(),
				BlocDeRubis.mineraiDExperienceDuNether.get()
			);
		this.tag(Etiquette.Bloc.outilEnSaphirNecessaire)
			.add(
				BlocDeRubis.mineraiDeTopaze.get(),
				BlocDeRubis.blocDeTopaze.get(),
				BlocDeRubis.mineraiDExperienceDuNether.get()
			);
		this.tag(Etiquette.Bloc.outilEnTopazeNecessaire)
			.add(
				BlocDeRubis.mineraiDAmethyste.get(),
				BlocDeRubis.blocDAmethyste.get(),
				BlocDeRubis.mineraiDExperienceDeLEnd.get()
			);


/*		this.tag(BlockTags.FENCES).add(BlocDeRubis.barriereDeClotureEnRubis.get());
		this.tag(BlockTags.FENCE_GATES).add(BlocDeRubis.portailDeClotureEnRubis.get());
		this.tag(BlockTags.WALLS).add(BlocDeRubis.muretEnRubis.get());*/
	}
}