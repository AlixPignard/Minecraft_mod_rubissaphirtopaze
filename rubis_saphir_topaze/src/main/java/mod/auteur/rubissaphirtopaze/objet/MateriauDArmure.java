package mod.auteur.rubissaphirtopaze.objet;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;

import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

import java.util.function.Supplier;


public enum MateriauDArmure implements ArmorMaterial {
	rubis(
		"rubis",
		35,
		new int[]{4, 9, 7, 4},
		12,
		SoundEvents.ARMOR_EQUIP_GOLD,
		3.0F,
		0.1F,
		() -> Ingredient.of(Rubis.Objet.rubis)),

	saphir(
		"saphir",
		35,
		new int[]{4, 9, 7, 4},
		12,
		SoundEvents.ARMOR_EQUIP_GOLD,
		3.0F,
		0.1F,
		() -> Ingredient.of(Rubis.saphir.get())),

	topaze(
		"topaze",
		40,
		new int[]{5, 10, 8, 5},
		14,
		SoundEvents.ARMOR_EQUIP_GOLD,
		4.0F,
		0.2F,
		() -> Ingredient.of(Rubis.topaze.get())),

	amethyste(
		"amethyste",
		45,
		new int[]{6, 11, 9, 6},
		16,
		SoundEvents.ARMOR_EQUIP_GOLD,
		5.0F,
		0.3F,
		() -> Ingredient.of(Rubis.amethyste.get()));

	private final String nom;
	private final int multiplicateurDeDurabilite;
	private final int[] montantDeProtection;
	private final int valeurDEnchantement;
	private final SoundEvent sonDEquipement;
	private final float resistance;
	private final float resistanceAuRecul;
	private final Supplier<Ingredient> objetDeReparation;

	private static final int[] durabiliteDeBase = { 11, 16, 16, 13 };


	MateriauDArmure(String nom, int multiplicateurDeDurabilite, int[] montantDeProtection, int valeurDEnchantement, SoundEvent sonDEquipement, float resistance, float resistanceAuRecul, Supplier<Ingredient> objetDeReparation) {
		this.nom = nom;
		this.multiplicateurDeDurabilite = multiplicateurDeDurabilite;
		this.montantDeProtection = montantDeProtection;
		this.valeurDEnchantement = valeurDEnchantement;
		this.sonDEquipement = sonDEquipement;
		this.resistance = resistance;
		this.resistanceAuRecul = resistanceAuRecul;
		this.objetDeReparation = objetDeReparation;
	}

	@Override
	public int getDurabilityForType(ArmorItem.Type type) {
		return durabiliteDeBase[type.ordinal()] * this.multiplicateurDeDurabilite;
	}

	@Override
	public int getDefenseForType(ArmorItem.Type type) {
		return montantDeProtection[type.ordinal()];
	}

	@Override
	public int getEnchantmentValue() {
		return this.valeurDEnchantement;
	}

	@Override
	public SoundEvent getEquipSound() {
		return this.sonDEquipement;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return this.objetDeReparation.get();
	}

	@Override
	public String getName() {
		return RubisSaphirTopaze.modId + ":" + this.nom;
	}

	@Override
	public float getToughness() {
		return this.resistance;
	}

	@Override
	public float getKnockbackResistance() {
		return this.resistanceAuRecul;
	}
}