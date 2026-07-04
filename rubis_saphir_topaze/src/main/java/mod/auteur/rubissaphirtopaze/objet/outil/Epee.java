package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;

import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;


public class Epee extends Outil {
	protected static int degatDAttaque = 3;
	protected static float vitesseDAttaque = -2.4F;
	protected static Item.Properties propriete = new Item.Properties();
	protected static String categorie = "Weapon modifier";



	public Epee(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
	}



	public int getDamage() {
		return this.degatDAttaque;
	}

	@Override
	public boolean canAttackBlock(BlockState etatDeBloc, Level niveau, BlockPos positionDeBloc, Player joueur) {
		return !joueur.isCreative();
	}

	@Override
	public float getDestroySpeed(ItemStack pileDObjet, BlockState etatDeBloc) {
		if (etatDeBloc.is(Blocks.COBWEB))
			return 15.0F;
		else
			return etatDeBloc.is(BlockTags.SWORD_EFFICIENT) ? 1.5F : 1.0F;
	}

	@Override
	public boolean hurtEnemy(ItemStack pileDObjet, LivingEntity joueur, LivingEntity entiteABlesser) {
		pileDObjet.hurtAndBreak(1, joueur, (entite) -> {
			entite.broadcastBreakEvent(EquipmentSlot.MAINHAND);
		});

		return true;
	}

	@Override
	public boolean mineBlock(ItemStack pileDObjet, Level niveau, BlockState etatDeBloc, BlockPos positionDeBloc, LivingEntity joueur) {
		if (etatDeBloc.getDestroySpeed(niveau, positionDeBloc) != 0.0F) {
			pileDObjet.hurtAndBreak(2, joueur, (entite) -> {
				entite.broadcastBreakEvent(EquipmentSlot.MAINHAND);
			});
		}

		return true;
	}

/*	@Override
	public boolean isCorrectToolForDrops(BlockState etatDeBloc) {
		return etatDeBloc.is(Blocks.COBWEB);
	}
*/
	@Override
	public boolean isCorrectToolForDrops(ItemStack pileDObjet, BlockState etatDeBloc) {
		return etatDeBloc.is(Blocks.COBWEB);
	}

	@Override
	public boolean canPerformAction(ItemStack pileDObjet, ToolAction actionDeLOutil) {
		return ToolActions.DEFAULT_SWORD_ACTIONS.contains(actionDeLOutil);
	}





	protected static class OutilDeConstructionDEpee extends Outil.OutilDeConstructionDOutil {
		public OutilDeConstructionDEpee() {
			degatDAttaque = Epee.degatDAttaque;
			vitesseDAttaque = Epee.vitesseDAttaque;
			propriete = Epee.propriete;
			categorie = Epee.categorie;
		}



		@Override
		public Outil constructionDeLOutil(Tier niveau) {
			return new Epee(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		}
	}
}