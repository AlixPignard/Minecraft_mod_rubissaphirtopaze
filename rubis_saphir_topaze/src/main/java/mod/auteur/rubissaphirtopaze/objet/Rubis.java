package mod.auteur.rubissaphirtopaze.objet;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
//import mod.auteur.rubissaphirtopaze.fluide.Fluide;
import mod.auteur.rubissaphirtopaze.objet.MateriauDArmure;
import mod.auteur.rubissaphirtopaze.objet.outil.Epee;
import mod.auteur.rubissaphirtopaze.objet.outil.Pioche;
import mod.auteur.rubissaphirtopaze.objet.outil.Hache;
import mod.auteur.rubissaphirtopaze.objet.outil.Pelle;
import mod.auteur.rubissaphirtopaze.objet.outil.Houe;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;

import net.minecraft.world.level.material.FlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;

import static net.minecraftforge.registries.ForgeRegistries.Keys.FLUIDS;


public class Rubis {
	public class Objet {
		public static final TagKey<Item> rubis = TagKey.create(Registries.ITEM, ResourceLocation.parse("rubis"));
		public static final TagKey<Item> saphir = TagKey.create(Registries.ITEM, ResourceLocation.parse("saphir"));
		public static final TagKey<Item> topaze = TagKey.create(Registries.ITEM, ResourceLocation.parse("topaze"));
		public static final TagKey<Item> amethyste = TagKey.create(Registries.ITEM, ResourceLocation.parse("amethyste"));
	}



	public static final DeferredRegister<Item> registreDObjet = DeferredRegister.create(ForgeRegistries.ITEMS, RubisSaphirTopaze.modId);

	public static final RegistryObject<Item> rubis = registreDObjet.register("rubis", () -> new Item(new Item.Properties()));
	public static final RegistryObject<Item> saphir = registreDObjet.register("saphir", () -> new Item(new Item.Properties()));
	public static final RegistryObject<Item> topaze = registreDObjet.register("topaze", () -> new Item(new Item.Properties()));
	public static final RegistryObject<Item> amethyste = registreDObjet.register("amethyste", () -> new Item(new Item.Properties()));

/*	public static final RegistryObject<Item> epeeEnRubis = registreDObjet.register("epee_en_rubis",
		() -> new SwordItem(NiveauDOutil.Niveau.rubis, 3, -2.4F, new Item.Properties()));*/

	public static final RegistryObject<Item> casqueEnRubis = registreDObjet.register("casque_en_rubis",
		() -> new ArmorItem(MateriauDArmure.rubis, ArmorItem.Type.HELMET, new Item.Properties()));
	public static final RegistryObject<Item> plastronEnRubis = registreDObjet.register("plastron_en_rubis",
		() -> new ArmorItem(MateriauDArmure.rubis, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
	public static final RegistryObject<Item> jambieresEnRubis = registreDObjet.register("jambieres_en_rubis",
		() -> new ArmorItem(MateriauDArmure.rubis, ArmorItem.Type.LEGGINGS, new Item.Properties()));
	public static final RegistryObject<Item> bottesEnRubis = registreDObjet.register("bottes_en_rubis",
		() -> new ArmorItem(MateriauDArmure.rubis, ArmorItem.Type.BOOTS, new Item.Properties()));
	public static final RegistryObject<Item> casqueEnSaphir = registreDObjet.register("casque_en_saphir",
		() -> new ArmorItem(MateriauDArmure.saphir, ArmorItem.Type.HELMET, new Item.Properties()));
	public static final RegistryObject<Item> plastronEnSaphir = registreDObjet.register("plastron_en_saphir",
		() -> new ArmorItem(MateriauDArmure.saphir, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
	public static final RegistryObject<Item> jambieresEnSaphir = registreDObjet.register("jambieres_en_saphir",
		() -> new ArmorItem(MateriauDArmure.saphir, ArmorItem.Type.LEGGINGS, new Item.Properties()));
	public static final RegistryObject<Item> bottesEnSaphir = registreDObjet.register("bottes_en_saphir",
		() -> new ArmorItem(MateriauDArmure.saphir, ArmorItem.Type.BOOTS, new Item.Properties()));
	public static final RegistryObject<Item> casqueEnTopaze = registreDObjet.register("casque_en_topaze",
		() -> new ArmorItem(MateriauDArmure.topaze, ArmorItem.Type.HELMET, new Item.Properties()));
	public static final RegistryObject<Item> plastronEnTopaze = registreDObjet.register("plastron_en_topaze",
		() -> new ArmorItem(MateriauDArmure.topaze, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
	public static final RegistryObject<Item> jambieresEnTopaze = registreDObjet.register("jambieres_en_topaze",
		() -> new ArmorItem(MateriauDArmure.topaze, ArmorItem.Type.LEGGINGS, new Item.Properties()));
	public static final RegistryObject<Item> bottesEnTopaze = registreDObjet.register("bottes_en_topaze",
		() -> new ArmorItem(MateriauDArmure.topaze, ArmorItem.Type.BOOTS, new Item.Properties()));
	public static final RegistryObject<Item> casqueEnAmethyste = registreDObjet.register("casque_en_amethyste",
		() -> new ArmorItem(MateriauDArmure.amethyste, ArmorItem.Type.HELMET, new Item.Properties()));
	public static final RegistryObject<Item> plastronEnAmethyste = registreDObjet.register("plastron_en_amethyste",
		() -> new ArmorItem(MateriauDArmure.amethyste, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
	public static final RegistryObject<Item> jambieresEnAmethyste = registreDObjet.register("jambieres_en_amethyste",
		() -> new ArmorItem(MateriauDArmure.amethyste, ArmorItem.Type.LEGGINGS, new Item.Properties()));
	public static final RegistryObject<Item> bottesEnAmethyste = registreDObjet.register("bottes_en_amethyste",
		() -> new ArmorItem(MateriauDArmure.amethyste, ArmorItem.Type.BOOTS, new Item.Properties()));

	public static final RegistryObject<Item> detecteurDeMetal = registreDObjet.register("detecteur_de_metal", () -> new DetecteurDeMetal(new Item.Properties().durability(5)));
	public static final RegistryObject<Item> fraise = registreDObjet.register("fraise", () -> new Item(new Item.Properties().food(Nourriture.fraise)));
	public static final RegistryObject<Item> pommeDePain = registreDObjet.register("pomme_de_pain", () -> new PommeDePain(new Item.Properties(), 40));




/*
	public static final RegistryObject<Item> seauDesEnfers = registreDObjet.register("seau_des_enfers",
			() -> new BucketItem(
				() -> Fluide.eauDesEnfers.get(),
					new Item.Properties()
					.craftRemainder(Items.BUCKET)
					.stacksTo(1)
				)
		);
*//*
	public static final RegistryObject<Item> seauDesEnfers = registreDObjet.register("seau_d_eau_des_enfers",
		() -> new Item(new Item.Properties().stacksTo(16)));
*/
/*
	public static final RegistryObject<Item> seauDEauDesEnfers = registreDObjet.register("seau_d_eau_des_enfers",
			() -> new BucketItem(
				() -> Fluide.eauDesEnfers.get(),
				new Item.Properties()
					//.craftRemainder(Items.BUCKET) <- évite la consommation de l'objet
					.stacksTo(1)
			)
		);
*/




	public static void register(IEventBus eventBus) {
		registreDObjet.register(eventBus);
	}
}