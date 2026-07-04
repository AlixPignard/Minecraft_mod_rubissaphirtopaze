package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;

import net.minecraftforge.common.ToolAction;

import java.util.Map;

import org.jetbrains.annotations.Nullable;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;


public class Pelle extends OutilDeCreusement {
	protected static final Map<Block, BlockState> bloc = Maps.newHashMap((new ImmutableMap.Builder()).put(Blocks.GRASS_BLOCK, Blocks.DIRT_PATH.defaultBlockState()).put(Blocks.DIRT, Blocks.DIRT_PATH.defaultBlockState()).put(Blocks.PODZOL, Blocks.DIRT_PATH.defaultBlockState()).put(Blocks.COARSE_DIRT, Blocks.DIRT_PATH.defaultBlockState()).put(Blocks.MYCELIUM, Blocks.DIRT_PATH.defaultBlockState()).put(Blocks.ROOTED_DIRT, Blocks.DIRT_PATH.defaultBlockState()).build());

	protected static int degatDAttaque = 1;
	protected static float vitesseDAttaque = -3.0F;



	public Pelle(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(niveau, BlockTags.MINEABLE_WITH_SHOVEL, degatDAttaque, vitesseDAttaque, propriete, categorie);
	}



	@Nullable
	public static BlockState getShovelPathingState(BlockState etatDeBloc) {
		return bloc.get(etatDeBloc.getBlock());
	}

	@Override
	public boolean canPerformAction(ItemStack pileDObjet, ToolAction actionDeLOutil) {
		return net.minecraftforge.common.ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(actionDeLOutil);
	}





	protected static class OutilDeConstructionDePelle extends Outil.OutilDeConstructionDOutil {
		public OutilDeConstructionDePelle() {
			degatDAttaque = Pelle.degatDAttaque;
			vitesseDAttaque = Pelle.vitesseDAttaque;
			propriete = Pelle.propriete;
			categorie = Pelle.categorie;
		}



		@Override
		public Outil constructionDeLOutil(Tier niveau) {
			return new Pelle(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		}
	}
}