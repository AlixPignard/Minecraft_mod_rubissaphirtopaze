package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;
import mod.auteur.rubissaphirtopaze.objet.outil.Etiquette;

import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.Tags;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;


public class GenerateurDEtiquetteDeBlocPourLEspaceDeNomForge extends BlockTagsProvider {
	public GenerateurDEtiquetteDeBlocPourLEspaceDeNomForge(PackOutput sortie, CompletableFuture<HolderLookup.Provider> fournisseurDeCherche, @Nullable ExistingFileHelper fichier) {
		super(sortie, fournisseurDeCherche, "forge", fichier);
	}

	@Override
	protected void addTags(HolderLookup.Provider fournisseur) {
		this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
			.add(
				BlocDeRubis.mineraiDeRubis.get(),
				BlocDeRubis.blocDeRubis.get(),
				BlocDeRubis.mineraiDeSaphir.get(),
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

		//this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add();

		this.tag(Etiquette.Bloc.outilEnRubisNecessaire)
			.add(
				BlocDeRubis.mineraiDeTopaze.get(),
				BlocDeRubis.blocDeTopaze.get()
			);
		this.tag(Etiquette.Bloc.outilEnSaphirNecessaire)
			.add(
				BlocDeRubis.mineraiDeTopaze.get(),
				BlocDeRubis.blocDeTopaze.get()
			);
		this.tag(Etiquette.Bloc.outilEnTopazeNecessaire)
			.add(
				BlocDeRubis.mineraiDAmethyste.get(),
				BlocDeRubis.blocDAmethyste.get()
			);


/*		this.tag(BlockTags.FENCES).add(BlocDeRubis.barriereDeClotureEnRubis.get());
		this.tag(BlockTags.FENCE_GATES).add(BlocDeRubis.portailDeClotureEnRubis.get());
		this.tag(BlockTags.WALLS).add(BlocDeRubis.muretEnRubis.get());*/
	}
}