package mod.auteur.rubissaphirtopaze.objet.outil;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;

import net.minecraftforge.common.TierSortingRegistry;
import net.minecraftforge.common.ToolAction;

import static net.minecraftforge.common.TierSortingRegistry.isTierSorted;


import java.util.List;
import java.util.ArrayList;


public abstract class OutilDeCreusement extends Outil {
	protected static Item.Properties propriete = new Item.Properties();
	protected static String categorie = "Tool modifier";
	protected TagKey<Block> bloc;



	public OutilDeCreusement(Tier niveau, TagKey<Block> cleDEtiquette, int degatDAttaque, float vitesseDAttaque) {
		super(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		this.bloc = cleDEtiquette;
		this.vitesseDAttaque = niveau.getSpeed();
	}

	public OutilDeCreusement(Tier niveau, TagKey<Block> cleDEtiquette, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete) {
		super(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		this.bloc = cleDEtiquette;
		this.vitesseDAttaque = niveau.getSpeed();
	}

	public OutilDeCreusement(Tier niveau, TagKey<Block> cleDEtiquette, int degatDAttaque, float vitesseDAttaque, String categorie) {
		super(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		this.bloc = cleDEtiquette;
		this.vitesseDAttaque = niveau.getSpeed();
	}

	public OutilDeCreusement(Tier niveau, TagKey<Block> cleDEtiquette, int degatDAttaque, float vitesseDAttaque, Item.Properties propriete, String categorie) {
		super(niveau, degatDAttaque, vitesseDAttaque, propriete, categorie);
		this.bloc = cleDEtiquette;
		this.vitesseDAttaque = niveau.getSpeed();
	}



	@Override
	public float getDestroySpeed(ItemStack pileDObjet, BlockState etatDeBloc) {
		//return etatDeBloc.is(this.bloc) ? niveau.getSpeed() : 1.0F;
/*		System.out.println("début - outil de creusement " + obtenirLeNiveau().getLevel() + " ");
		etatDeBloc.getTags().forEach(tagKey -> {
			System.out.println("Tag: " + tagKey.location().toString());
		});*/



		if (obtenirLeNiveau().getLevel() < 7
		&&	etatDeBloc.is(Etiquette.Bloc.outilEnAmethysteNecessaire)) {
			if (	(bloc != BlockTags.MINEABLE_WITH_PICKAXE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_PICKAXE))
			&&		(bloc != BlockTags.MINEABLE_WITH_AXE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_AXE))
			&&		(bloc != BlockTags.MINEABLE_WITH_SHOVEL
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_SHOVEL))
			&&		(bloc != BlockTags.MINEABLE_WITH_HOE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_HOE)))
				return obtenirLeNiveau().getSpeed() /NiveauDOutil.Niveau.amethyste.getLevel() *1.5F;

			return obtenirLeNiveau().getSpeed() /NiveauDOutil.Niveau.rubis.getLevel() *3;
		}

		if (obtenirLeNiveau().getLevel() < 6
		&&	etatDeBloc.is(Etiquette.Bloc.outilEnTopazeNecessaire)) {
			if (	(bloc != BlockTags.MINEABLE_WITH_PICKAXE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_PICKAXE))
			&&		(bloc != BlockTags.MINEABLE_WITH_AXE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_AXE))
			&&		(bloc != BlockTags.MINEABLE_WITH_SHOVEL
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_SHOVEL))
			&&		(bloc != BlockTags.MINEABLE_WITH_HOE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_HOE)))
				return obtenirLeNiveau().getSpeed() /NiveauDOutil.Niveau.topaze.getLevel() *1.5F;

			return obtenirLeNiveau().getSpeed() /NiveauDOutil.Niveau.rubis.getLevel() *3;
		}

		if (obtenirLeNiveau().getLevel() < 5
		&&	(	etatDeBloc.is(Etiquette.Bloc.outilEnRubisNecessaire)
			||	etatDeBloc.is(Etiquette.Bloc.outilEnSaphirNecessaire))) {
			if (	(bloc != BlockTags.MINEABLE_WITH_PICKAXE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_PICKAXE))
			&&		(bloc != BlockTags.MINEABLE_WITH_AXE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_AXE))
			&&		(bloc != BlockTags.MINEABLE_WITH_SHOVEL
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_SHOVEL))
			&&		(bloc != BlockTags.MINEABLE_WITH_HOE
				||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_HOE)))
				return obtenirLeNiveau().getSpeed() /NiveauDOutil.Niveau.rubis.getLevel() *1.5F;

			return obtenirLeNiveau().getSpeed() /NiveauDOutil.Niveau.rubis.getLevel() *3;
		}

		if (	(bloc != BlockTags.MINEABLE_WITH_PICKAXE
			||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_PICKAXE))
		&&		(bloc != BlockTags.MINEABLE_WITH_AXE
			||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_AXE))
		&&		(bloc != BlockTags.MINEABLE_WITH_SHOVEL
			||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_SHOVEL))
		&&		(bloc != BlockTags.MINEABLE_WITH_HOE
			||	! etatDeBloc.is(BlockTags.MINEABLE_WITH_HOE)))
			return obtenirLeNiveau().getSpeed() /8;

		return obtenirLeNiveau().getSpeed();
	}

	@Override
	public boolean hurtEnemy(ItemStack pileDObjet, LivingEntity joueur, LivingEntity entiteABlesser) {
		pileDObjet.hurtAndBreak(2, joueur, (entite) -> entite.broadcastBreakEvent(EquipmentSlot.MAINHAND));

		return true;
	}

	@Override
	public boolean mineBlock(ItemStack pileDObjet, Level niveau, BlockState etatDeBloc, BlockPos positionDeBloc, LivingEntity joueur) {
		if (! niveau.isClientSide && etatDeBloc.getDestroySpeed(niveau, positionDeBloc) != 0.0F)
			pileDObjet.hurtAndBreak(1, joueur, (entite) -> entite.broadcastBreakEvent(EquipmentSlot.MAINHAND));
/*
		if (this.niveau.getLevel() < 5) {
			if (etatDeBloc.is(Etiquette.Bloc.outilEnAmethysteNecessaire)) {
				//event.setCanceled(true);
				event.getLevel().destroyBlock(positionDeBloc, false, player);
				player.getMainHandItem().hurtAndBreak(2 *NiveauDOutil.amethysteNiveau.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
				System.out.println("amethyste");
				return false;
			}
*/
		return true;
	}

/*	@Deprecated
	@Override
	public boolean isCorrectToolForDrops(BlockState etatDeBloc) {*/

	@Override
	public boolean isCorrectToolForDrops(ItemStack pileDObjet, BlockState etatDeBloc) {
		//return etatDeBloc.is(bloc) && isCorrectToolForDrops2(obtenirLeNiveau(), etatDeBloc);
		return etatDeBloc.is(bloc) && estUnNiveauCorrect(etatDeBloc);
	}
/*	private static final List<Tier> sortedTiers = new ArrayList<>();
	private boolean isCorrectToolForDrops2(Tier niveau, BlockState etatDeBloc) {
		if (!isTierSorted(niveau))
			return estUnNiveauCorrect(niveau, etatDeBloc);

		for (int x = sortedTiers.indexOf(niveau) + 1; x < sortedTiers.size(); x++) {
			TagKey<Block> tag = sortedTiers.get(x).getTag();
			if (tag != null && etatDeBloc.is(tag))
				return false;
		}
		return true;
	}
*/
	private boolean estUnNiveauCorrect(/*Tier niveau,*/ BlockState etatDeBloc) {
		int niveau2 = /*this.*/niveau.getLevel();
		if (niveau2 < 6
		&& 	etatDeBloc.is(Etiquette.Bloc.outilEnTopazeNecessaire))
			return false;
		else if (	niveau2 < 5
			&&		etatDeBloc.is(Etiquette.Bloc.outilEnTopazeNecessaire))
			return false;
		else if (	niveau2 < 4
			&&		(etatDeBloc.is(Etiquette.Bloc.outilEnRubisNecessaire)
				||	etatDeBloc.is(Etiquette.Bloc.outilEnSaphirNecessaire)))
			return false;
		else if (	niveau2 < 3
			&&		etatDeBloc.is(BlockTags.NEEDS_DIAMOND_TOOL))
			return false;
		else if (	niveau2 < 2
			&&		etatDeBloc.is(BlockTags.NEEDS_IRON_TOOL))
			return false;
		else
			return niveau2 < 1
				&& etatDeBloc.is(BlockTags.NEEDS_STONE_TOOL) ? false : etatDeBloc.is(this.bloc);
	}
	/*
	private static void setTierOrder(List<Tier> tierList)
	{
		runInServerThreadIfPossible(hasServer -> {
			sortedTiers.clear();
			sortedTiers.addAll(tierList);
			if(hasServer) syncToAll();
		});
	}
*/
/*
	@Deprecated
	@Override
	public boolean isCorrectToolForDrops(BlockState etatDeBloc) {
		return TierSortingRegistry.isCorrectTierForDrops(niveau, etatDeBloc);// && etatDeBloc.is(this.bloc);
	}
*/
/*
	@Override
	public boolean isCorrectToolForDrops(ItemStack pileDObjet, BlockState etatDeBloc) {
		return etatDeBloc.is(bloc) && TierSortingRegistry.isCorrectTierForDrops(obtenirLeNiveau(), etatDeBloc);
	}
*/

	@Override
	public abstract boolean canPerformAction(ItemStack pileDObjet, ToolAction actionDeLOutil);
}