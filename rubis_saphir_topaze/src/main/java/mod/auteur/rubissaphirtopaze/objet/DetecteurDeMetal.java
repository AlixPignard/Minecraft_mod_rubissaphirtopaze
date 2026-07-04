package mod.auteur.rubissaphirtopaze.objet;

import mod.auteur.rubissaphirtopaze.objet.outil.Etiquette;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.client.resources.language.I18n;


public class DetecteurDeMetal extends Item {
	public DetecteurDeMetal(Properties propriete) {
		super(propriete);
	}

	@Override
	public InteractionResult useOn(UseOnContext contexte) {
		// côté du serveur
		if (! contexte.getLevel().isClientSide()) {
			BlockPos position = contexte.getClickedPos();
			Player joueur = contexte.getPlayer();
			boolean blocTrouve = false;

			for (int hauteur = 0; hauteur <= position.getY() + 64; hauteur ++) {
				BlockState etat = contexte.getLevel().getBlockState(position.below(hauteur));

				if (isValuableBlock(etat)) {
					outputValuableCoordinates(position.below(hauteur), joueur, etat.getBlock());
					blocTrouve = true;

					break;
				}
			}

			if (! blocTrouve)
				joueur.sendSystemMessage(Component.literal("Aucun bloc de fer et aucun bloc de diamant n'a été trouvé."));
		}

		contexte.getItemInHand().hurtAndBreak(1, contexte.getPlayer(), joueur -> joueur.broadcastBreakEvent(joueur.getUsedItemHand()));
		return InteractionResult.SUCCESS;
	}

	private void outputValuableCoordinates(BlockPos positionDuBloc, Player joueur, Block bloc) {
		joueur.sendSystemMessage(Component.literal("Trouvé " + I18n.get(bloc.getDescriptionId()) + " à " + "(" + positionDuBloc.getX() + ", " + positionDuBloc.getY() + ", " + positionDuBloc.getZ() + ")"));
	}

	private boolean isValuableBlock(BlockState etat) {
		//return etat.is(Blocks.IRON_ORE) || etat.is(Blocks.DIAMOND_ORE);
		return etat.is(Etiquette.Bloc.detectionDeMetal);
	}
}
