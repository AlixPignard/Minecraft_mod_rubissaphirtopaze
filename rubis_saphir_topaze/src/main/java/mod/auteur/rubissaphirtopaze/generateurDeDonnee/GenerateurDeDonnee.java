package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;


@Mod.EventBusSubscriber(modid = RubisSaphirTopaze.modId, bus = Mod.EventBusSubscriber.Bus.MOD)
public class GenerateurDeDonnee {
	@SubscribeEvent
	public static void collecterLesDonnees(GatherDataEvent evenement) {
		DataGenerator generateur = evenement.getGenerator();
		PackOutput sortie = generateur.getPackOutput();
		ExistingFileHelper fichier = evenement.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> fournisseur = evenement.getLookupProvider();

		generateur.addProvider(evenement.includeServer(), new GenerateurDeRecette(sortie));
		generateur.addProvider(evenement.includeServer(), GenerateurDeGain.create(sortie));

		generateur.addProvider(evenement.includeServer(), new GenerateurDEtatDeBloc(sortie, fichier));
		generateur.addProvider(evenement.includeServer(), new GenerateurDeModeleDObjet(sortie, fichier));

		GenerateurDEtiquetteDeBloc generateurDEtiquetteDeBloc = generateur.addProvider(evenement.includeServer(), new GenerateurDEtiquetteDeBloc(sortie, fournisseur, fichier));
		generateur.addProvider(evenement.includeServer(), new GenerateurDEtiquetteDObjet(sortie, fournisseur, generateurDEtiquetteDeBloc.contentsGetter(), fichier));
	/*	GenerateurDEtiquetteDeBlocPourLEspaceDeNomForge generateurDEtiquetteDeBlocPourLEspaceDeNomForge = generateur.addProvider(evenement.includeServer(), new GenerateurDEtiquetteDeBlocPourLEspaceDeNomForge(sortie, fournisseur, fichier));
		generateur.addProvider(evenement.includeServer(), new GenerateurDEtiquetteDObjet(sortie, fournisseur, generateurDEtiquetteDeBlocPourLEspaceDeNomForge.contentsGetter(), fichier));
*/

		generateur.addProvider(evenement.includeServer(), new GenerateurDObjetGenereDansLeMonde(sortie, fournisseur));
	}
}