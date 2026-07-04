package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

import java.util.List;

import net.minecraftforge.common.ToolAction;
import org.jetbrains.annotations.Nullable;

import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap;


public abstract class Outil extends Item {
	protected Multimap<Attribute, AttributeModifier> objetDeModificationParDefaut;

	protected Tier niveau;
	protected int degatDAttaque;
	protected float vitesseDAttaque;



	public Outil(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(propriete.defaultDurability(niveau.getUses()));

		this.niveau = niveau;
		this.degatDAttaque = degatDAttaque + (int)niveau.getAttackDamageBonus();// + (int)Attributes.ATTACK_DAMAGE.getDefaultValue();
		//this.vitesseDAttaque = vitesseDAttaque + (int)Attributes.ATTACK_SPEED.getDefaultValue();

		ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
		builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, categorie, this.degatDAttaque, AttributeModifier.Operation.ADDITION));
		builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, categorie, vitesseDAttaque, AttributeModifier.Operation.ADDITION));
		this.objetDeModificationParDefaut = builder.build();

		this.degatDAttaque = this.degatDAttaque + (int)Attributes.ATTACK_DAMAGE.getDefaultValue();
	}



	@Override
	public void appendHoverText(ItemStack pile, @Nullable Level niveau, List<Component> fenetre, TooltipFlag drapeau) {
		if (! Screen.hasShiftDown()) {
			fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.description_supplementaire_premiere_partie")
					.append(Component.translatable("item.rubissaphirtopaze.objet.description_supplementaire_touche_sur_laquelle_appuyee"))
					.append(Component.translatable("item.rubissaphirtopaze.objet.description_supplementaire_troisieme_partie")));

			return;
		}


		//float degatDAttaque = 1 + this.degatDAttaque;
		//float vitesseDAttaque = this.vitesseDAttaque;

		fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.niveau_de_minage")
				.append(Component.translatable(String.valueOf(this.niveau.getLevel())))
				.withStyle(ChatFormatting.GREEN));
		fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.degat_d_attaque")
				.append(Component.translatable(String.valueOf(this.degatDAttaque)))
				.withStyle(ChatFormatting.DARK_GREEN));
		fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.vitesse_d_attaque")
				.append(Component.translatable(String.valueOf(this.vitesseDAttaque)))
				.withStyle(ChatFormatting.AQUA));
	}





	public Tier obtenirLeNiveau() {
		return this.niveau;
	}

	@Override
	public int getEnchantmentValue() {
		return this.niveau.getEnchantmentValue();
	}

	@Override
	public boolean isValidRepairItem(ItemStack pileDObjet, ItemStack pileDObjet2) {
		return this.niveau.getRepairIngredient().test(pileDObjet2) || super.isValidRepairItem(pileDObjet, pileDObjet2);
	}

	@Override
	public abstract float getDestroySpeed(ItemStack pileDObjet, BlockState etatDeBloc);

	@Override
	public abstract boolean hurtEnemy(ItemStack pileDObjet, LivingEntity joueur, LivingEntity entiteABlesser);

	@Override
	public abstract boolean mineBlock(ItemStack pileDObjet, Level niveau, BlockState etatDeBloc, BlockPos positionDeBloc, LivingEntity joueur);

//	@Override
//	public abstract boolean isCorrectToolForDrops(BlockState etatDeBloc);

	@Override
	public abstract boolean isCorrectToolForDrops(ItemStack pileDObjet, BlockState etatDeBloc);

	@Override
	public abstract boolean canPerformAction(ItemStack pileDObjet, ToolAction actionDeLOutil);



	@Deprecated
	@Override
	public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot emplacementDEquipement) {
		if (emplacementDEquipement == EquipmentSlot.MAINHAND)
			return this.objetDeModificationParDefaut;

		return super.getDefaultAttributeModifiers(emplacementDEquipement);
	}

	@Override
	public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot emplacementDEquipement, ItemStack pileDObjet) {
		if (emplacementDEquipement == EquipmentSlot.MAINHAND)
			return this.objetDeModificationParDefaut;

		return super.getAttributeModifiers(emplacementDEquipement, pileDObjet);
	}





	protected static abstract class OutilDeConstructionDOutil {
		protected int degatDAttaque;
		protected float vitesseDAttaque;
		protected Item.Properties propriete;
		protected String categorie;



		public OutilDeConstructionDOutil() { }

		protected OutilDeConstructionDOutil degatDAttaque(int degatDAttaque) {
			this.degatDAttaque = degatDAttaque;
			return this;
		}

		protected OutilDeConstructionDOutil vitesseDAttaque(float vitesseDAttaque) {
			this.vitesseDAttaque = vitesseDAttaque;
			return this;
		}

		protected OutilDeConstructionDOutil propriete(Item.Properties propriete) {
			this.propriete = propriete;
			return this;
		}

		protected OutilDeConstructionDOutil categorie(String categorie) {
			this.categorie = categorie;
			return this;
		}

		public abstract Outil constructionDeLOutil(Tier niveau);
	}
}