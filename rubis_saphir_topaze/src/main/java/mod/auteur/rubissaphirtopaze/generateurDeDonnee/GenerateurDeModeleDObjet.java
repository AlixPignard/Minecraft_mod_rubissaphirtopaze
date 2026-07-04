package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.objet.Rubis;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;
import mod.auteur.rubissaphirtopaze.objet.outil.OutilInstancie;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;

import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.LinkedHashMap;


public class GenerateurDeModeleDObjet extends ItemModelProvider {
	public GenerateurDeModeleDObjet(PackOutput sortie, ExistingFileHelper fichier) {
		super(sortie, RubisSaphirTopaze.modId, fichier);
	}

	private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterial = new LinkedHashMap<>();
	static {
		trimMaterial.put(TrimMaterials.QUARTZ, 0.1F);
		trimMaterial.put(TrimMaterials.IRON, 0.2F);
		trimMaterial.put(TrimMaterials.NETHERITE, 0.3F);
		trimMaterial.put(TrimMaterials.REDSTONE, 0.4F);
		trimMaterial.put(TrimMaterials.COPPER, 0.5F);
		trimMaterial.put(TrimMaterials.GOLD, 0.6F);
		trimMaterial.put(TrimMaterials.EMERALD, 0.7F);
		trimMaterial.put(TrimMaterials.DIAMOND, 0.8F);
		trimMaterial.put(TrimMaterials.LAPIS, 0.9F);
		trimMaterial.put(TrimMaterials.AMETHYST, 1.0F);
	}

	@Override
	protected void registerModels() {
		objetSimple(Rubis.rubis);
		objetSimple(Rubis.saphir);
		objetSimple(Rubis.topaze);
		objetSimple(Rubis.amethyste);
		objetSimple(Rubis.detecteurDeMetal);
		objetSimple(Rubis.fraise);
		objetSimple(Rubis.pommeDePain);

		objetTenuEnMain(OutilInstancie.epeeEnRubis);
		objetTenuEnMain(OutilInstancie.piocheEnRubis);
		objetTenuEnMain(OutilInstancie.hacheEnRubis);
		objetTenuEnMain(OutilInstancie.pelleEnRubis);
		objetTenuEnMain(OutilInstancie.houeEnRubis);
		objetTenuEnMain(OutilInstancie.epeeEnSaphir);
		objetTenuEnMain(OutilInstancie.piocheEnSaphir);
		objetTenuEnMain(OutilInstancie.hacheEnSaphir);
		objetTenuEnMain(OutilInstancie.pelleEnSaphir);
		objetTenuEnMain(OutilInstancie.houeEnSaphir);
		objetTenuEnMain(OutilInstancie.epeeEnTopaze);
		objetTenuEnMain(OutilInstancie.piocheEnTopaze);
		objetTenuEnMain(OutilInstancie.hacheEnTopaze);
		objetTenuEnMain(OutilInstancie.pelleEnTopaze);
		objetTenuEnMain(OutilInstancie.houeEnTopaze);
		objetTenuEnMain(OutilInstancie.epeeEnAmethyste);
		objetTenuEnMain(OutilInstancie.piocheEnAmethyste);
		objetTenuEnMain(OutilInstancie.hacheEnAmethyste);
		objetTenuEnMain(OutilInstancie.pelleEnAmethyste);
		objetTenuEnMain(OutilInstancie.houeEnAmethyste);

		trimmedArmorItem(Rubis.casqueEnRubis);
		trimmedArmorItem(Rubis.plastronEnRubis);
		trimmedArmorItem(Rubis.jambieresEnRubis);
		trimmedArmorItem(Rubis.bottesEnRubis);
		trimmedArmorItem(Rubis.casqueEnSaphir);
		trimmedArmorItem(Rubis.plastronEnSaphir);
		trimmedArmorItem(Rubis.jambieresEnSaphir);
		trimmedArmorItem(Rubis.bottesEnSaphir);
		trimmedArmorItem(Rubis.casqueEnTopaze);
		trimmedArmorItem(Rubis.plastronEnTopaze);
		trimmedArmorItem(Rubis.jambieresEnTopaze);
		trimmedArmorItem(Rubis.bottesEnTopaze);
		trimmedArmorItem(Rubis.casqueEnAmethyste);
		trimmedArmorItem(Rubis.plastronEnAmethyste);
		trimmedArmorItem(Rubis.jambieresEnAmethyste);
		trimmedArmorItem(Rubis.bottesEnAmethyste);


		blocSansEspaceDeNomParticulier(BlocDeRubis.escalierEnRubis, BlocDeRubis.blocDeRubis);
		blocSansEspaceDeNomParticulier(BlocDeRubis.dalleEnRubis, BlocDeRubis.blocDeRubis);
		blocSansEspaceDeNomParticulier(BlocDeRubis.plaqueDePressionEnRubis, BlocDeRubis.blocDeRubis);
		blocSansEspaceDeNomParticulier(BlocDeRubis.portailDeClotureEnRubis, BlocDeRubis.blocDeRubis);
		objetDeBlocSimple(BlocDeRubis.porteEnRubis);
		barriereDeCloture(BlocDeRubis.barriereDeClotureEnRubis, BlocDeRubis.blocDeRubis);
		bouton(BlocDeRubis.boutonEnRubis, BlocDeRubis.blocDeRubis);
		muret(BlocDeRubis.muretEnRubis, BlocDeRubis.blocDeRubis);
		trappe(BlocDeRubis.trappeEnRubis, BlocDeRubis.blocDeRubis);

		blocSansEspaceDeNomParticulier(BlocDeRubis.escalierEnSaphir, BlocDeRubis.blocDeSaphir);
		blocSansEspaceDeNomParticulier(BlocDeRubis.dalleEnSaphir, BlocDeRubis.blocDeSaphir);
		blocSansEspaceDeNomParticulier(BlocDeRubis.plaqueDePressionEnSaphir, BlocDeRubis.blocDeSaphir);
		blocSansEspaceDeNomParticulier(BlocDeRubis.portailDeClotureEnSaphir, BlocDeRubis.blocDeSaphir);
		objetDeBlocSimple(BlocDeRubis.porteEnSaphir);
		barriereDeCloture(BlocDeRubis.barriereDeClotureEnSaphir, BlocDeRubis.blocDeSaphir);
		bouton(BlocDeRubis.boutonEnSaphir, BlocDeRubis.blocDeSaphir);
		muret(BlocDeRubis.muretEnSaphir, BlocDeRubis.blocDeSaphir);
		trappe(BlocDeRubis.trappeEnSaphir, BlocDeRubis.blocDeSaphir);

		blocSansEspaceDeNomParticulier(BlocDeRubis.escalierEnTopaze, BlocDeRubis.blocDeTopaze);
		blocSansEspaceDeNomParticulier(BlocDeRubis.dalleEnTopaze, BlocDeRubis.blocDeTopaze);
		blocSansEspaceDeNomParticulier(BlocDeRubis.plaqueDePressionEnTopaze, BlocDeRubis.blocDeTopaze);
		blocSansEspaceDeNomParticulier(BlocDeRubis.portailDeClotureEnTopaze, BlocDeRubis.blocDeTopaze);
		objetDeBlocSimple(BlocDeRubis.porteEnTopaze);
		barriereDeCloture(BlocDeRubis.barriereDeClotureEnTopaze, BlocDeRubis.blocDeTopaze);
		bouton(BlocDeRubis.boutonEnTopaze, BlocDeRubis.blocDeTopaze);
		muret(BlocDeRubis.muretEnTopaze, BlocDeRubis.blocDeTopaze);
		trappe(BlocDeRubis.trappeEnTopaze, BlocDeRubis.blocDeTopaze);

		blocSansEspaceDeNomParticulier(BlocDeRubis.escalierEnAmethyste, BlocDeRubis.blocDAmethyste);
		blocSansEspaceDeNomParticulier(BlocDeRubis.dalleEnAmethyste, BlocDeRubis.blocDAmethyste);
		blocSansEspaceDeNomParticulier(BlocDeRubis.plaqueDePressionEnAmethyste, BlocDeRubis.blocDAmethyste);
		blocSansEspaceDeNomParticulier(BlocDeRubis.portailDeClotureEnAmethyste, BlocDeRubis.blocDAmethyste);
		objetDeBlocSimple(BlocDeRubis.porteEnAmethyste);
		barriereDeCloture(BlocDeRubis.barriereDeClotureEnAmethyste, BlocDeRubis.blocDAmethyste);
		bouton(BlocDeRubis.boutonEnAmethyste, BlocDeRubis.blocDAmethyste);
		muret(BlocDeRubis.muretEnAmethyste, BlocDeRubis.blocDAmethyste);
		trappe(BlocDeRubis.trappeEnAmethyste, BlocDeRubis.blocDAmethyste);
	}

	private ItemModelBuilder objetSimple(RegistryObject<Item> objet) {
		return withExistingParent(
			objet.getId().getPath(),
			ResourceLocation.parse("item/generated"))
				.texture(
					"layer0",
					ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "item/" + objet.getId().getPath()));
	}

	private ItemModelBuilder objetDeBlocSimple(RegistryObject<Block> objet) {
		return withExistingParent(
				objet.getId().getPath(),
				ResourceLocation.parse("item/generated"))
				.texture(
						"layer0",
						ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "item/" + objet.getId().getPath()));
	}

	private ItemModelBuilder objetTenuEnMain(RegistryObject<? extends Item> objet) {
		return withExistingParent(objet.getId().getPath(),
			ResourceLocation.parse("item/handheld"))
				.texture(
				"layer0",
					ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "item/" + objet.getId().getPath()));
	}

	private void trimmedArmorItem(RegistryObject<Item> objetDeRegistre) {
		final String modId = RubisSaphirTopaze.modId;

		if (objetDeRegistre.get() instanceof ArmorItem objetDArmure) {
			trimMaterial.entrySet().forEach(entree -> {
				ResourceKey<TrimMaterial> trimMaterial = entree.getKey();
				float trimValue = entree.getValue();

				String typeDArmure =
					switch (objetDArmure.getEquipmentSlot()) {
						case HEAD -> "casque";
						case CHEST -> "plastron";
						case LEGS -> "jambieres";
						case FEET -> "bottes";
						default -> "";
					};

				String cheminDeLObjetDArmure = "item/" + objetDArmure;
				String trimPath = "trims/items/" + typeDArmure + "_trim_" + trimMaterial.location().getPath();
				String currentTrimName = cheminDeLObjetDArmure + "_" + trimMaterial.location().getPath() + "_trim";
				ResourceLocation armorItemResLoc = ResourceLocation.fromNamespaceAndPath(modId, cheminDeLObjetDArmure);
				ResourceLocation trimResLoc = ResourceLocation.parse(trimPath);
				ResourceLocation trimNameResLoc = ResourceLocation.fromNamespaceAndPath(modId, currentTrimName);

				// This is used for making the ExistingFileHelper acknowledge that this texture exist, so this …
				// avoid an IllegalArgumentException
				existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

				// Trimmed objetDArmure files
				getBuilder(currentTrimName)
					.parent(new ModelFile.UncheckedModelFile("item/generated"))
					.texture("layer0", armorItemResLoc)
					.texture("layer1", trimResLoc);

				// Non-trimmed armorItem file (normal variant)
				this.withExistingParent(
					objetDeRegistre
						.getId()
						.getPath(),
					mcLoc("item/generated"))
						.override()
						.model(new ModelFile.UncheckedModelFile(trimNameResLoc))
						.predicate(mcLoc("trim_type"), trimValue).end()
						.texture(
							"layer0",
							ResourceLocation.fromNamespaceAndPath(
								modId,
								"item/" + objetDeRegistre.getId().getPath()));
			});
		}
	}


	public void blocSansEspaceDeNomParticulier(RegistryObject<Block> bloc, RegistryObject<Block> blocDeTexture) {
		this.withExistingParent(RubisSaphirTopaze.modId + ":" + ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath(), modLoc("block/" + ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath()));//"block/stairs_inventory"))
//			.texture("texture", ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "block/" + ForgeRegistries.BLOCKS.getKey(blocDeTexture.get()).getPath()));
	}

	public void barriereDeCloture(RegistryObject<Block> bloc, RegistryObject<Block> blocDeTexture) {
		this.withExistingParent(ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath(), mcLoc("block/fence_inventory"))
			.texture("texture", ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "block/" + ForgeRegistries.BLOCKS.getKey(blocDeTexture.get()).getPath()));
	}

	public void bouton(RegistryObject<Block> bloc, RegistryObject<Block> blocDeTexture) {
		this.withExistingParent(ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath(), mcLoc("block/button_inventory"))
			.texture("texture", ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "block/" + ForgeRegistries.BLOCKS.getKey(blocDeTexture.get()).getPath()));
	}

	public void muret(RegistryObject<Block> bloc, RegistryObject<Block> blocDeTexture) {
		this.withExistingParent(ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath(), mcLoc("block/wall_inventory"))
			.texture("wall", ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "block/" + ForgeRegistries.BLOCKS.getKey(blocDeTexture.get()).getPath()));
	}

	public void trappe(RegistryObject<Block> bloc, RegistryObject<Block> blocDeTexture) {
		this.withExistingParent(ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath(), modLoc("block/" + ForgeRegistries.BLOCKS.getKey(bloc.get()).getPath() + "_bottom"));
	}
}