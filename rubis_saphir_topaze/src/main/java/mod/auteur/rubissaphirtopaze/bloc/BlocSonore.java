package mod.auteur.rubissaphirtopaze.bloc;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.BlockPos;


public class BlocSonore extends Block {
	public BlocSonore(Properties propriete) {
		super(propriete);
	}

	@Override
	public InteractionResult use(BlockState etat, Level niveau, BlockPos positionDuBloc, Player joueur, InteractionHand main, BlockHitResult frappe) {
		niveau.playSound(joueur, positionDuBloc, SoundEvents.NOTE_BLOCK_DIDGERIDOO.get(), SoundSource.BLOCKS, 1f, 1f);
		return InteractionResult.SUCCESS;
	}
}
