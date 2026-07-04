package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.objet.Rubis;

import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import net.minecraft.tags.ItemTags;

import net.minecraftforge.common.data.ExistingFileHelper;

import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;


public class GenerateurDEtiquetteDObjet extends ItemTagsProvider {
	public GenerateurDEtiquetteDObjet(PackOutput sortie, CompletableFuture<HolderLookup.Provider> fournisseurDeCherche, CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper fichier) {
		super(sortie, fournisseurDeCherche, p_275322_, RubisSaphirTopaze.modId, fichier);
	}

	@Override
	protected void addTags(HolderLookup.Provider fournisseur) {
		this.tag(ItemTags.TRIMMABLE_ARMOR)
			.add(
				Rubis.casqueEnRubis.get(),
				Rubis.plastronEnRubis.get(),
				Rubis.jambieresEnRubis.get(),
				Rubis.bottesEnRubis.get(),

				Rubis.casqueEnSaphir.get(),
				Rubis.plastronEnSaphir.get(),
				Rubis.jambieresEnSaphir.get(),
				Rubis.bottesEnSaphir.get(),

				Rubis.casqueEnTopaze.get(),
				Rubis.plastronEnTopaze.get(),
				Rubis.jambieresEnTopaze.get(),
				Rubis.bottesEnTopaze.get(),

				Rubis.casqueEnAmethyste.get(),
				Rubis.plastronEnAmethyste.get(),
				Rubis.jambieresEnAmethyste.get(),
				Rubis.bottesEnAmethyste.get()
			);
	}
}