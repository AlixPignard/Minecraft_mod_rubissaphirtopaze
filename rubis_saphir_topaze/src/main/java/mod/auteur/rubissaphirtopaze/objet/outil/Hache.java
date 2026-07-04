package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.BlockTags;

import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

import java.util.Map;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import com.google.common.collect.ImmutableMap;


public class Hache extends OutilDeCreusement {
	protected static final Map<Block, Block> bloc = (new ImmutableMap.Builder<Block, Block>()).put(Blocks.OAK_WOOD, Blocks.STRIPPED_OAK_WOOD).put(Blocks.OAK_LOG, Blocks.STRIPPED_OAK_LOG).put(Blocks.DARK_OAK_WOOD, Blocks.STRIPPED_DARK_OAK_WOOD).put(Blocks.DARK_OAK_LOG, Blocks.STRIPPED_DARK_OAK_LOG).put(Blocks.ACACIA_WOOD, Blocks.STRIPPED_ACACIA_WOOD).put(Blocks.ACACIA_LOG, Blocks.STRIPPED_ACACIA_LOG).put(Blocks.CHERRY_WOOD, Blocks.STRIPPED_CHERRY_WOOD).put(Blocks.CHERRY_LOG, Blocks.STRIPPED_CHERRY_LOG).put(Blocks.BIRCH_WOOD, Blocks.STRIPPED_BIRCH_WOOD).put(Blocks.BIRCH_LOG, Blocks.STRIPPED_BIRCH_LOG).put(Blocks.JUNGLE_WOOD, Blocks.STRIPPED_JUNGLE_WOOD).put(Blocks.JUNGLE_LOG, Blocks.STRIPPED_JUNGLE_LOG).put(Blocks.SPRUCE_WOOD, Blocks.STRIPPED_SPRUCE_WOOD).put(Blocks.SPRUCE_LOG, Blocks.STRIPPED_SPRUCE_LOG).put(Blocks.WARPED_STEM, Blocks.STRIPPED_WARPED_STEM).put(Blocks.WARPED_HYPHAE, Blocks.STRIPPED_WARPED_HYPHAE).put(Blocks.CRIMSON_STEM, Blocks.STRIPPED_CRIMSON_STEM).put(Blocks.CRIMSON_HYPHAE, Blocks.STRIPPED_CRIMSON_HYPHAE).put(Blocks.MANGROVE_WOOD, Blocks.STRIPPED_MANGROVE_WOOD).put(Blocks.MANGROVE_LOG, Blocks.STRIPPED_MANGROVE_LOG).put(Blocks.BAMBOO_BLOCK, Blocks.STRIPPED_BAMBOO_BLOCK).build();

	protected static int degatDAttaque = 5;
	protected static float vitesseDAttaque = -3.0F;



	public Hache(Tier niveau, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(niveau, BlockTags.MINEABLE_WITH_AXE, degatDAttaque, vitesseDAttaque, propriete, categorie);
	}



	@Nullable
	public static BlockState getAxeStrippingState(BlockState etatDeBloc) {
		Block bloc = Hache.bloc.get(etatDeBloc.getBlock());
		return
			bloc != null
				? bloc.defaultBlockState().setValue(RotatedPillarBlock.AXIS, etatDeBloc.getValue(RotatedPillarBlock.AXIS))
				: null;
	}

	private Optional<BlockState> getStripped(BlockState etatDeBloc) {
		return Optional.ofNullable(bloc.get(etatDeBloc.getBlock())).map((bloc) -> {
			return bloc.defaultBlockState().setValue(RotatedPillarBlock.AXIS, etatDeBloc.getValue(RotatedPillarBlock.AXIS));
		});
	}

	@Override
	public boolean canPerformAction(ItemStack pileDObjet, ToolAction actionDeLOutil) {
		return ToolActions.DEFAULT_AXE_ACTIONS.contains(actionDeLOutil);
	}

	@Override
	public boolean canDisableShield(ItemStack pileDObjet, ItemStack bouclier, LivingEntity entite, LivingEntity attaquant) {
		return true;
		//attaquant.canDisableShield();
	}





	protected static class OutilDeConstructionDeHache extends Outil.OutilDeConstructionDOutil {
		public OutilDeConstructionDeHache() {
			degatDAttaque = Hache.degatDAttaque;
			vitesseDAttaque = Hache.vitesseDAttaque;
			propriete = Hache.propriete;
			categorie = Hache.categorie;
		}



		@Override
		public Outil constructionDeLOutil(Tier niveau) {
			return new Hache(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		}
	}
}