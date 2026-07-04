package mod.auteur.rubissaphirtopaze.objet.outil;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.objet.Rubis;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.LazyLoadedValue;

import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Supplier;

import org.jetbrains.annotations.NotNull;


public class NiveauDOutil {

	public enum Niveau implements Tier {
		rubis(5, 2000, 9.0F, 4.0F, 12,
			() -> Ingredient.of(Rubis.Objet.rubis),
			Etiquette.Bloc.outilEnRubisNecessaire),
		saphir(5, 2000, 9.0F, 4.0F, 12,
			() -> Ingredient.of(Rubis.Objet.saphir),
			Etiquette.Bloc.outilEnSaphirNecessaire),
		topaze(6, 2500, 10.0F, 5.0F, 14,
			() -> Ingredient.of(Rubis.Objet.topaze),
			Etiquette.Bloc.outilEnTopazeNecessaire),
		amethyste(7, 3000, 11.0F, 6.0F, 16,
			() -> Ingredient.of(Rubis.Objet.amethyste),
			Etiquette.Bloc.outilEnAmethysteNecessaire);


		private final int niveau;
		private final int nombreDUtilisation;
		private final float vitesse;
		private final float bonusDeDegatDAttaque;
		private final int valeurDEnchantement;
		private final LazyLoadedValue<Ingredient> objetDeReparation;
		@NotNull
		TagKey<Block> etiquette;

		private Niveau(int niveau, int nombreDUtilisation, float vitesse, float bonusDeDegatDAttaque, int valeurDEnchantement, Supplier<Ingredient> objetDeReparation, TagKey<Block> etiquette) {
			this.niveau = niveau;
			this.nombreDUtilisation = nombreDUtilisation;
			this.vitesse = vitesse;
			this.bonusDeDegatDAttaque = bonusDeDegatDAttaque;
			this.valeurDEnchantement = valeurDEnchantement;
			this.objetDeReparation = new LazyLoadedValue<Ingredient>(objetDeReparation);
			this.etiquette = etiquette;
		}

		@Override
		public int getUses() {
			return this.nombreDUtilisation;
		}

		@Override
		public float getSpeed() {
			return this.vitesse;
		}

		@Override
		public float getAttackDamageBonus() {
			return this.bonusDeDegatDAttaque;
		}

		@Deprecated
		public int getLevel() {
			return this.niveau;
		}

		@Override
		public int getEnchantmentValue() {
			return valeurDEnchantement;
		}

		@Override
		public Ingredient getRepairIngredient() {
			return objetDeReparation.get();
		}

/*
		@org.jetbrains.annotations.Nullable
		public net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> getTag() {
			return net.minecraftforge.common.ForgeHooks.getTagFromVanillaTier(this);
		}
*/
/*
		@NotNull
		public TagKey<Block> getTag() {
			return this.etiquette;
		}
*/
	}

	ResourceLocation diamant = ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "diamant");
	ResourceLocation rubis = ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "rubis");
	ResourceLocation saphir = ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "saphir");
	ResourceLocation topaze = ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "topaze");
	ResourceLocation amethyste = ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "amethyste");
/*
	ResourceLocation fer = ResourceLocation.parse("iron");
	ResourceLocation diamant = ResourceLocation.parse("diamond");
	ResourceLocation rubis = ResourceLocation.parse("rubis");
	ResourceLocation saphir = ResourceLocation.parse("saphir");
	ResourceLocation topaze = ResourceLocation.parse("topaze");
	ResourceLocation amethyste = ResourceLocation.parse("amethyste");
*/
	public final Tier niveauRubis =
		TierSortingRegistry.registerTier(
			Niveau.rubis,
			rubis,
			List.of(diamant),
			List.of(topaze)
		);

	public final Tier niveauSaphir =
		TierSortingRegistry.registerTier(
			Niveau.saphir,
			saphir,
			List.of(diamant),
			List.of(topaze)
		);

	public final Tier niveauTopaze =
		TierSortingRegistry.registerTier(
			Niveau.topaze,
			topaze,
			List.of(rubis, saphir),
			List.of(amethyste)
		);

	public final Tier niveauAmethyste =
	TierSortingRegistry.registerTier(
		Niveau.amethyste,
		amethyste,
		List.of(topaze),
		List.of()
	);
/*
	public static final Tier rubis = new ForgeTier(4, 2000, 9.0F, 4.0F, 12,
			Etiquette.Bloc.outilEnRubisNecessaire, () -> Ingredient.of(Rubis.rubis.get()));
	public static final Tier saphir = new ForgeTier(4, 2000, 9.0F, 4.0F, 12,
			Etiquette.Bloc.outilEnSaphirNecessaire, () -> Ingredient.of(Rubis.saphir.get()));
	public static final Tier topaze = new ForgeTier(4, 2000, 9.0F, 4.0F, 12,
			Etiquette.Bloc.outilEnTopazeNecessaire, () -> Ingredient.of(Rubis.topaze.get()));
	public static final Tier amethyste = new ForgeTier(4, 2000, 9.0F, 4.0F, 12,
			Etiquette.Bloc.outilEnAmethysteNecessaire, () -> Ingredient.of(Rubis.amethyste.get()));
*/
/*
	public static final Tier saphir = TierSortingRegistry.registerTier(
		new ForgeTier(4, 2000, 9.0F, 4.0F, 12,
			Etiquette.Bloc.outilEnSaphirNecessaire, () -> Ingredient.of(Rubis.saphir.get())),
		ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "saphir"), List.of(Tiers.NETHERITE), List.of());
*/
/*
	public static final Tier niveauSaphir =
		TierSortingRegistry.registerTier(
			Niveau.saphir,
			ResourceLocation.parse("saphir"),
			List.of(Niveau.rubis),
			List.of()
		);
*/
/*
	public static final Tier rubis =
		TierSortingRegistry.registerTier(
			new ForgeTier(5, 2000, 9.0F, 4.0F, 12,
					Etiquette.Bloc.outilEnRubisNecessaire,
					() -> Ingredient.of(Rubis.rubis.get())),
			ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "rubis"),
			List.of(Tiers.DIAMOND),
			List.of()
		);
	public static final Tier saphir =
		TierSortingRegistry.registerTier(
			new ForgeTier(5, 2000, 9.0F, 4.0F, 12,
				Etiquette.Bloc.outilEnSaphirNecessaire,
				() -> Ingredient.of(Rubis.saphir.get())),
			ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, "saphir"),
			List.of(rubis),
			List.of()
		);

	public static final Tier niveauTopaze =
		TierSortingRegistry.registerTier(
			Niveau.topaze,
			ResourceLocation.parse("topaze"),
			List.of(Niveau.saphir),
			List.of()
		);
	public static final Tier niveauAmethyste =
		TierSortingRegistry.registerTier(
			Niveau.amethyste,
			ResourceLocation.parse("amethyste"),
			List.of(Niveau.topaze),
			List.of()
		);
*/

	// pour factoriser le code ci-dessus
	private static Tier creerUnNiveauDOutil(int niveau, int nombreDUtilisation, float vitesse, float bonusDeDegatDAttaque, int valeurDEnchantement, TagKey<Block> materiauNecessaire, RegistryObject<Item> objetDeReparation, String chemin, List<Object> niveauSuivant, List<Object> niveauPrecedent) {
		return TierSortingRegistry.registerTier(
			new ForgeTier(
				niveau,
				nombreDUtilisation,
				vitesse,
				bonusDeDegatDAttaque,
				valeurDEnchantement,
				materiauNecessaire,
				() -> Ingredient.of(objetDeReparation.get())
			),
			ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, chemin),
			niveauSuivant,
			niveauPrecedent
		);
	}
/*
	public static final Tier rubisNiveau = new ToolMaterial(5, 2000, 9.0F, 4.0F, 12, () -> Ingredient.of(Rubis.Objet.rubis));
	public static final Tier saphirNiveau = new ToolMaterial(5, 2000, 9.0F, 4.0F, 12, () -> Ingredient.of(Rubis.Objet.saphir));
	public static final Tier topazeNiveau = new ToolMaterial(6, 2500, 10.0F, 5.0F, 14, () -> Ingredient.of(Rubis.Objet.topaze));
	public static final Tier amethysteNiveau = new ToolMaterial(7, 3000, 11.0F, 6.0F, 16, () -> Ingredient.of(Rubis.Objet.amethyste));

	ResourceLocation fer = ResourceLocation.parse("iron");
	ResourceLocation diamant = ResourceLocation.parse("diamond");
	ResourceLocation rubis = ResourceLocation.parse("rubis");
	ResourceLocation saphir = ResourceLocation.parse("saphir");
	ResourceLocation topaze = ResourceLocation.parse("topaze");
	ResourceLocation amethyste = ResourceLocation.parse("amethyste");

	Tier a = TierSortingRegistry.registerTier(rubisNiveau, rubis, List.of(fer, diamant), List.of(topaze));
	Tier b = TierSortingRegistry.registerTier(saphirNiveau, saphir, List.of(fer, diamant), List.of(topaze));
	Tier c = TierSortingRegistry.registerTier(topazeNiveau, topaze, List.of(diamant, rubis, saphir), List.of(amethyste));
	Tier d = TierSortingRegistry.registerTier(amethysteNiveau, amethyste, List.of(diamant, rubis, saphir, topaze), List.of());

	private static class ToolMaterial implements Tier {

        private final int harvestLevel;
        private final int maxUses;
        private final float efficiency;
        private final float attackDamage;
        private final int enchantability;
        private final LazyLoadedValue<Ingredient> repair;

        public ToolMaterial(int harvestLevel, int maxUses, float efficiency, double attackDamage, int enchantability, Supplier<Ingredient> supplier) {
            this.harvestLevel = harvestLevel;
            this.maxUses = maxUses;
            this.efficiency = efficiency;
            this.attackDamage = (float)attackDamage;
            this.enchantability = enchantability;
            this.repair = new LazyLoadedValue<Ingredient>(supplier);
        }

        @Override
        public int getUses() {
            return maxUses;
        }

        @Override
        public float getSpeed() {
            return efficiency;
        }

        @Override
        public float getAttackDamageBonus() {
            return attackDamage;
        }

        @Override
        public int getLevel() {
            return harvestLevel;
        }

        @Override
        public int getEnchantmentValue() {
            return enchantability;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return (Ingredient)this.repair.get();
        }
    }*/
}