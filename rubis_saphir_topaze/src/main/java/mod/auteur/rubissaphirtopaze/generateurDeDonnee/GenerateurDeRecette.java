package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.objet.Rubis;
import mod.auteur.rubissaphirtopaze.objet.outil.OutilInstancie;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Consumer;


public class GenerateurDeRecette extends RecipeProvider implements IConditionBuilder {
	private static final List<ItemLike> listeDeRubisAFondre = List.of(BlocDeRubis.mineraiDeRubis.get()/*…*/);

	public GenerateurDeRecette(PackOutput sortie) {
		super(sortie);
	}

	@Override
	protected void buildRecipes(Consumer<FinishedRecipe> plume) {
		oreSmelting(plume, listeDeRubisAFondre, RecipeCategory.MISC, Rubis.rubis.get(), 0.25f, 200, "rubis");
		oreBlasting(plume, listeDeRubisAFondre, RecipeCategory.MISC, Rubis.rubis.get(), 0.25f, 100, "rubis");

		/*ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlocDeRubis.blocDeRubis.get())
			.pattern("###")
			.pattern("###")
			.pattern("###")
			.define('#', Rubis.rubis.get())
			.unlockedBy(getHasName(Rubis.rubis.get()), has(Rubis.rubis.get()))
			.save(plume);

		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Rubis.rubis.get(), 9)
			.requires(BlocDeRubis.blocDeRubis.get())
			.unlockedBy(getHasName(BlocDeRubis.blocDeRubis.get()), has(BlocDeRubis.blocDeRubis.get()))
			.save(plume);
		*/

		creerLaRecetteDuBloc(plume, BlocDeRubis.blocDeRubis, Rubis.rubis);
		creerLaRecetteDuBloc(plume, BlocDeRubis.blocDeSaphir, Rubis.saphir);
		creerLaRecetteDuBloc(plume, BlocDeRubis.blocDeTopaze, Rubis.topaze);
		creerLaRecetteDuBloc(plume, BlocDeRubis.blocDAmethyste, Rubis.amethyste);

		creerLaRecetteDuMineraiAffine(plume, Rubis.rubis, BlocDeRubis.blocDeRubis);
		creerLaRecetteDuMineraiAffine(plume, Rubis.saphir, BlocDeRubis.blocDeSaphir);
		creerLaRecetteDuMineraiAffine(plume, Rubis.topaze, BlocDeRubis.blocDeTopaze);
		creerLaRecetteDuMineraiAffine(plume, Rubis.amethyste, BlocDeRubis.blocDAmethyste);

		creerLaRecetteDeLEpee(plume, OutilInstancie.epeeEnRubis, Rubis.rubis);
		creerLaRecetteDeLaPioche(plume, OutilInstancie.piocheEnRubis, Rubis.rubis);
		creerLaRecetteDeLaHache(plume, OutilInstancie.hacheEnRubis, Rubis.rubis);
		creerLaRecetteDeLaPelle(plume, OutilInstancie.pelleEnRubis, Rubis.rubis);
		creerLaRecetteDeLaHoue(plume, OutilInstancie.houeEnRubis, Rubis.rubis);
		creerLaRecetteDeLEpee(plume, OutilInstancie.epeeEnSaphir, Rubis.saphir);
		creerLaRecetteDeLaPioche(plume, OutilInstancie.piocheEnSaphir, Rubis.saphir);
		creerLaRecetteDeLaHache(plume, OutilInstancie.hacheEnSaphir, Rubis.saphir);
		creerLaRecetteDeLaPelle(plume, OutilInstancie.pelleEnSaphir, Rubis.saphir);
		creerLaRecetteDeLaHoue(plume, OutilInstancie.houeEnSaphir, Rubis.saphir);
		creerLaRecetteDeLEpee(plume, OutilInstancie.epeeEnTopaze, Rubis.topaze);
		creerLaRecetteDeLaPioche(plume, OutilInstancie.piocheEnTopaze, Rubis.topaze);
		creerLaRecetteDeLaHache(plume, OutilInstancie.hacheEnTopaze, Rubis.topaze);
		creerLaRecetteDeLaPelle(plume, OutilInstancie.pelleEnTopaze, Rubis.topaze);
		creerLaRecetteDeLaHoue(plume, OutilInstancie.houeEnTopaze, Rubis.topaze);
		creerLaRecetteDeLEpee(plume, OutilInstancie.epeeEnAmethyste, Rubis.amethyste);
		creerLaRecetteDeLaPioche(plume, OutilInstancie.piocheEnAmethyste, Rubis.amethyste);
		creerLaRecetteDeLaHache(plume, OutilInstancie.hacheEnAmethyste, Rubis.amethyste);
		creerLaRecetteDeLaPelle(plume, OutilInstancie.pelleEnAmethyste, Rubis.amethyste);
		creerLaRecetteDeLaHoue(plume, OutilInstancie.houeEnAmethyste, Rubis.amethyste);

		creerLaRecetteDuCasque(plume, Rubis.casqueEnRubis, Rubis.rubis);
		creerLaRecetteDuPlastron(plume, Rubis.plastronEnRubis, Rubis.rubis);
		creerLaRecetteDesJambieres(plume, Rubis.jambieresEnRubis, Rubis.rubis);
		creerLaRecetteDesBottes(plume, Rubis.bottesEnRubis, Rubis.rubis);
		creerLaRecetteDuCasque(plume, Rubis.casqueEnSaphir, Rubis.saphir);
		creerLaRecetteDuPlastron(plume, Rubis.plastronEnSaphir, Rubis.saphir);
		creerLaRecetteDesJambieres(plume, Rubis.jambieresEnSaphir, Rubis.saphir);
		creerLaRecetteDesBottes(plume, Rubis.bottesEnSaphir, Rubis.saphir);
		creerLaRecetteDuCasque(plume, Rubis.casqueEnTopaze, Rubis.topaze);
		creerLaRecetteDuPlastron(plume, Rubis.plastronEnTopaze, Rubis.topaze);
		creerLaRecetteDesJambieres(plume, Rubis.jambieresEnTopaze, Rubis.topaze);
		creerLaRecetteDesBottes(plume, Rubis.bottesEnTopaze, Rubis.topaze);
		creerLaRecetteDuCasque(plume, Rubis.casqueEnAmethyste, Rubis.amethyste);
		creerLaRecetteDuPlastron(plume, Rubis.plastronEnAmethyste, Rubis.amethyste);
		creerLaRecetteDesJambieres(plume, Rubis.jambieresEnAmethyste, Rubis.amethyste);
		creerLaRecetteDesBottes(plume, Rubis.bottesEnAmethyste, Rubis.amethyste);



		// creerLaRecetteDuSeauDEauDesEnfers
/*		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Rubis.seauDEauDesEnfers.get())
			.pattern(" # ")
			.pattern("#o#")
			.pattern(" # ")
			.define('o', Items.WATER_BUCKET)
			.define('#', Rubis.topaze.get())
			.unlockedBy(getHasName(Rubis.topaze.get()), has(Rubis.topaze.get()))
			.save(plume);
*/
	}

	protected static void oreSmelting(Consumer<FinishedRecipe> plume, List<ItemLike> ingredient, RecipeCategory categorie, ItemLike resultat, float experience, int tempsDeCuisson, String group) {
		oreCooking(plume, RecipeSerializer.SMELTING_RECIPE, ingredient, categorie, resultat, experience, tempsDeCuisson, group, "_from_smelting");
	}

	protected static void oreBlasting(Consumer<FinishedRecipe> plume, List<ItemLike> ingredient, RecipeCategory categorie, ItemLike resultat, float experience, int tempsDeCuisson, String group) {
		oreCooking(plume, RecipeSerializer.BLASTING_RECIPE, ingredient, categorie, resultat, experience, tempsDeCuisson, group, "_from_blasting");
	}

	protected static void oreCooking(Consumer<FinishedRecipe> plume, RecipeSerializer<? extends AbstractCookingRecipe> methodeDeCuisson, List<ItemLike> ingredients, RecipeCategory categorie, ItemLike resultat, float experience, int tempsDeCuisson, String group, String nomDeLaRecette) {
		for(ItemLike ingredient : ingredients) {
			SimpleCookingRecipeBuilder
				.generic(Ingredient.of(ingredient), categorie, resultat, experience, tempsDeCuisson, methodeDeCuisson)
				.group(group)
				.unlockedBy(getHasName(ingredient), has(ingredient))
				.save(plume, RubisSaphirTopaze.modId + ":" + getItemName(resultat) + nomDeLaRecette + "_" + getItemName(ingredient));
		}
	}





	private void creerLaRecetteDuBloc(Consumer<FinishedRecipe> plume, RegistryObject<? extends Block> bloc, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, bloc.get())
			.pattern("###")
			.pattern("###")
			.pattern("###")
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDuMineraiAffine(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> mineraiAffine, RegistryObject<Block> materiau) {
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, mineraiAffine.get(), 9)
			.requires(materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}



	private void creerLaRecetteDeLEpee(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> epee, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, epee.get())
			.pattern("#")
			.pattern("#")
			.pattern("|")
			.define('#', materiau.get())
			.define('|', Items.STICK)
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDeLaPioche(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> pioche, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, pioche.get())
			.pattern("###")
			.pattern(" | ")
			.pattern(" | ")
			.define('#', materiau.get())
			.define('|', Items.STICK)
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDeLaHache(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> hache, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, hache.get())
			.pattern("##")
			.pattern("#|")
			.pattern(" |")
			.define('#', materiau.get())
			.define('|', Items.STICK)
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDeLaPelle(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> pelle, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, pelle.get())
			.pattern("#")
			.pattern("|")
			.pattern("|")
			.define('#', materiau.get())
			.define('|', Items.STICK)
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDeLaHoue(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> houe, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, houe.get())
			.pattern("##")
			.pattern(" |")
			.pattern(" |")
			.define('#', materiau.get())
			.define('|', Items.STICK)
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}


	private void creerLaRecetteDuCasque(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> casque, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, casque.get())
			.pattern("###")
			.pattern("# #")
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDuPlastron(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> plastron, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, plastron.get())
			.pattern("# #")
			.pattern("###")
			.pattern("###")
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDesJambieres(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> jambieres, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, jambieres.get())
			.pattern("###")
			.pattern("# #")
			.pattern("# #")
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDesBottes(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> bottes, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, bottes.get())
			.pattern("# #")
			.pattern("# #")
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}


/*
	private void creerLaRecetteDuSeauDEauDesEnfers(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> eauDesEnfers, RegistryObject<Item> materiau) {
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, eauDesEnfers.get())
			.pattern(" # ")
			.pattern("#o#")
			.pattern(" # ")
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}
*/





/*
	private void partieGeneriqueDeLaRecettePourLArmure(ShapedRecipeBuilder recette, Consumer<FinishedRecipe> plume, RegistryObject<Item> materiau) {
		recette
			.define('#', materiau.get())
			.unlockedBy(getHasName(materiau.get()), has(materiau.get()))
			.save(plume);
	}

	private void creerLaRecetteDuCasque2(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> objet, RegistryObject<Item> materiau) {
		partieGeneriqueDeLaRecettePourLArmure(
			ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, objet.get())
				.pattern("###")
				.pattern("# #"),
			plume,
			materiau);
	}

	private void creerLaRecetteDuPlastron2(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> objet, RegistryObject<Item> materiau) {
		partieGeneriqueDeLaRecettePourLArmure(
			ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, objet.get())
				.pattern("# #")
				.pattern("###")
				.pattern("###"),
			plume,
			materiau);
	}

	private void creerLaRecetteDesJambieres2(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> objet, RegistryObject<Item> materiau) {
		partieGeneriqueDeLaRecettePourLArmure(
			ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, objet.get())
				.pattern("###")
				.pattern("# #")
				.pattern("# #"),
			plume,
			materiau);
	}

	private void creerLaRecetteDesBottes2(Consumer<FinishedRecipe> plume, RegistryObject<? extends Item> objet, RegistryObject<Item> materiau) {
		partieGeneriqueDeLaRecettePourLArmure(
			ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, objet.get())
				.pattern("# #")
				.pattern("# #"),
			plume,
			materiau);
	}
*/
}