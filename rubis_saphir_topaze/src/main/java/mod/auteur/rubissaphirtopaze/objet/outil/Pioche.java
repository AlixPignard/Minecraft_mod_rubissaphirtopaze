package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
/*import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;

import java.util.List

import org.jetbrains.annotations.Nullable;*/

import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;


public class Pioche extends OutilDeCreusement {
	/*protected Tier niveau;
	protected float degatDAttaque;
	protected float vitesseDAttaque;


	public Pioche(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete) {
		super(niveau, degatDAttaque, vitesseDAttaque, propriete);
		this.niveau = niveau;
		this.degatDAttaque = degatDAttaque;
		this.vitesseDAttaque = vitesseDAttaque;
	}*/

	protected static int degatDAttaque = 1;
	protected static float vitesseDAttaque = -2.8F;



	public Pioche(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(niveau, BlockTags.MINEABLE_WITH_PICKAXE, degatDAttaque, vitesseDAttaque, propriete, categorie);
	}



	@Override
	public boolean canPerformAction(ItemStack pile, ToolAction actionDeLOutil) {
		return ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(actionDeLOutil);
	}



/*	@Override
	public void appendHoverText(ItemStack pile, @Nullable Level niveau, List<Component> fenetre, TooltipFlag drapeau) {
		if (! Screen.hasShiftDown()) {
			fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.description_supplementaire_premiere_partie")
				.append(Component.translatable("item.rubissaphirtopaze.objet.description_supplementaire_touche_sur_laquelle_appuyee"))
				.append(Component.translatable("item.rubissaphirtopaze.objet.description_supplementaire_troisieme_partie")));

			return;
		}


		Tier niveauDeMinage = this.getTier();
		// pioche
		float degatDAttaque = 1.0F + niveauDeMinage.getAttackDamageBonus() + this.degatDAttaque;
		float vitesseDAttaque = 4.0F + this.vitesseDAttaque;

		fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.niveau_de_minage")
				.append(Component.translatable(String.valueOf(niveauDeMinage.getLevel())))
				.withStyle(ChatFormatting.GREEN));
		fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.degat_d_attaque")
				.append(Component.translatable(String.valueOf(degatDAttaque)))
				.withStyle(ChatFormatting.DARK_GREEN));
		fenetre.add(Component.translatable("item.rubissaphirtopaze.objet.vitesse_d_attaque")
				.append(Component.translatable(String.valueOf(vitesseDAttaque)))
				.withStyle(ChatFormatting.AQUA));
	}
*/





	protected static class OutilDeConstructionDePioche extends Outil.OutilDeConstructionDOutil {
		public OutilDeConstructionDePioche() {
			degatDAttaque = Pioche.degatDAttaque;
			vitesseDAttaque = Pioche.vitesseDAttaque;
			propriete = Pioche.propriete;
			categorie = Pioche.categorie;
		}



		@Override
		public Outil constructionDeLOutil(Tier niveau) {
			return new Pioche(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		}
	}
}