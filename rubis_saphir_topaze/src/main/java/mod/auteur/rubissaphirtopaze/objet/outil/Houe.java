package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.core.Direction;

import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

import java.util.function.Consumer;


public class Houe extends OutilDeCreusement {
	protected static int degatDAttaque = -3;
	protected static float vitesseDAttaque = 0;



	public Houe(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(niveau, BlockTags.MINEABLE_WITH_HOE, degatDAttaque, vitesseDAttaque, propriete, categorie);
	}



	public static Consumer<UseOnContext> changeIntoState(BlockState etatDeBloc) {
		return (element) -> {
			element.getLevel().setBlock(element.getClickedPos(), etatDeBloc, 11);
			element.getLevel().gameEvent(GameEvent.BLOCK_CHANGE, element.getClickedPos(), GameEvent.Context.of(element.getPlayer(), etatDeBloc));
		};
	}

	public static Consumer<UseOnContext> changeIntoStateAndDropItem(BlockState etatDeBloc, ItemLike objet) {
		return (element) -> {
			element.getLevel().setBlock(element.getClickedPos(), etatDeBloc, 11);
			element.getLevel().gameEvent(GameEvent.BLOCK_CHANGE, element.getClickedPos(), GameEvent.Context.of(element.getPlayer(), etatDeBloc));
			Block.popResourceFromFace(element.getLevel(), element.getClickedPos(), element.getClickedFace(), new ItemStack(objet));
		};
	}

	public static boolean onlyIfAirAbove(UseOnContext element) {
		return element.getClickedFace() != Direction.DOWN && element.getLevel().getBlockState(element.getClickedPos().above()).isAir();
	}

	@Override
	public boolean canPerformAction(ItemStack pileDObjet, ToolAction actionDeLOutil) {
		return ToolActions.DEFAULT_HOE_ACTIONS.contains(actionDeLOutil);
	}





	protected static class OutilDeConstructionDeHoue extends Outil.OutilDeConstructionDOutil {
		public OutilDeConstructionDeHoue() {
			degatDAttaque = Houe.degatDAttaque;
			vitesseDAttaque = Houe.vitesseDAttaque;
			propriete = Houe.propriete;
			categorie = Houe.categorie;
		}



		@Override
		public Outil constructionDeLOutil(Tier niveau) {
			return new Houe(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		}
	}
}