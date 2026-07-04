package mod.auteur.rubissaphirtopaze.objet.outil;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;

import net.minecraft.world.item.Item;

import net.minecraftforge.registries.*;
import net.minecraftforge.eventbus.api.IEventBus;


public class OutilInstancie {
/*	public static final class Keys {
		public static final ResourceKey<Registry<Item>> outil = key("outil");

		private static <T> ResourceKey<Registry<T>> key(String name)
		{
			return ResourceKey.createRegistryKey(ResourceLocation.parse(name));
		}
	}

	public static final IForgeRegistry<Outil> outil = RegistryManager.ACTIVE.getRegistry(Keys.outil.location());
	public static final DeferredRegister<Outil> registreDOutil = DeferredRegister.create(outil, RubisSaphirTopaze.modId);

	public static void register(IEventBus eventBus) {
		registreDOutil.register(eventBus);
	}
*/
	public static final DeferredRegister<Item> registreDOutil = DeferredRegister.create(ForgeRegistries.ITEMS, RubisSaphirTopaze.modId);

	public static void register(IEventBus eventBus) {
		registreDOutil.register(eventBus);
	}



	public static final RegistryObject<? extends Item> epeeEnRubis = registreDOutil.register("epee_en_rubis",
			() -> new Epee.OutilDeConstructionDEpee().constructionDeLOutil(NiveauDOutil.Niveau.rubis));
	public static final RegistryObject<? extends Item> piocheEnRubis = registreDOutil.register("pioche_en_rubis",
			() -> new Pioche.OutilDeConstructionDePioche().constructionDeLOutil(NiveauDOutil.Niveau.rubis));
	public static final RegistryObject<? extends Item> hacheEnRubis = registreDOutil.register("hache_en_rubis",
			() -> new Hache.OutilDeConstructionDeHache().constructionDeLOutil(NiveauDOutil.Niveau.rubis));
	public static final RegistryObject<? extends Item> pelleEnRubis = registreDOutil.register("pelle_en_rubis",
			() -> new Pelle.OutilDeConstructionDePelle().constructionDeLOutil(NiveauDOutil.Niveau.rubis));
	public static final RegistryObject<? extends Item> houeEnRubis = registreDOutil.register("houe_en_rubis",
			() -> new Houe.OutilDeConstructionDeHoue().constructionDeLOutil(NiveauDOutil.Niveau.rubis));
	public static final RegistryObject<? extends Item> epeeEnSaphir = registreDOutil.register("epee_en_saphir",
			() -> new Epee.OutilDeConstructionDEpee().constructionDeLOutil(NiveauDOutil.Niveau.rubis));
	public static final RegistryObject<? extends Item> piocheEnSaphir = registreDOutil.register("pioche_en_saphir",
			() -> new Pioche.OutilDeConstructionDePioche().constructionDeLOutil(NiveauDOutil.Niveau.saphir));
	public static final RegistryObject<? extends Item> hacheEnSaphir = registreDOutil.register("hache_en_saphir",
			() -> new Hache.OutilDeConstructionDeHache().constructionDeLOutil(NiveauDOutil.Niveau.saphir));
	public static final RegistryObject<? extends Item> pelleEnSaphir = registreDOutil.register("pelle_en_saphir",
			() -> new Pelle.OutilDeConstructionDePelle().constructionDeLOutil(NiveauDOutil.Niveau.saphir));
	public static final RegistryObject<? extends Item> houeEnSaphir = registreDOutil.register("houe_en_saphir",
			() -> new Houe.OutilDeConstructionDeHoue().constructionDeLOutil(NiveauDOutil.Niveau.saphir));
	public static final RegistryObject<? extends Item> epeeEnTopaze = registreDOutil.register("epee_en_topaze",
			() -> new Epee.OutilDeConstructionDEpee().constructionDeLOutil(NiveauDOutil.Niveau.topaze));
	public static final RegistryObject<? extends Item> piocheEnTopaze = registreDOutil.register("pioche_en_topaze",
			() -> new Pioche.OutilDeConstructionDePioche().constructionDeLOutil(NiveauDOutil.Niveau.topaze));
	public static final RegistryObject<? extends Item> hacheEnTopaze = registreDOutil.register("hache_en_topaze",
			() -> new Hache.OutilDeConstructionDeHache().constructionDeLOutil(NiveauDOutil.Niveau.topaze));
	public static final RegistryObject<? extends Item> pelleEnTopaze = registreDOutil.register("pelle_en_topaze",
			() -> new Pelle.OutilDeConstructionDePelle().constructionDeLOutil(NiveauDOutil.Niveau.topaze));
	public static final RegistryObject<? extends Item> houeEnTopaze = registreDOutil.register("houe_en_topaze",
			() -> new Houe.OutilDeConstructionDeHoue().constructionDeLOutil(NiveauDOutil.Niveau.topaze));
	public static final RegistryObject<? extends Item> epeeEnAmethyste = registreDOutil.register("epee_en_amethyste",
			() -> new Epee.OutilDeConstructionDEpee().constructionDeLOutil(NiveauDOutil.Niveau.amethyste));
	public static final RegistryObject<? extends Item> piocheEnAmethyste = registreDOutil.register("pioche_en_amethyste",
			() -> new Pioche.OutilDeConstructionDePioche().constructionDeLOutil(NiveauDOutil.Niveau.amethyste));
	public static final RegistryObject<? extends Item> hacheEnAmethyste = registreDOutil.register("hache_en_amethyste",
			() -> new Hache.OutilDeConstructionDeHache().constructionDeLOutil(NiveauDOutil.Niveau.amethyste));
	public static final RegistryObject<? extends Item> pelleEnAmethyste = registreDOutil.register("pelle_en_amethyste",
			() -> new Pelle.OutilDeConstructionDePelle().constructionDeLOutil(NiveauDOutil.Niveau.amethyste));
	public static final RegistryObject<? extends Item> houeEnAmethyste = registreDOutil.register("houe_en_amethyste",
			() -> new Houe.OutilDeConstructionDeHoue().constructionDeLOutil(NiveauDOutil.Niveau.amethyste));

}