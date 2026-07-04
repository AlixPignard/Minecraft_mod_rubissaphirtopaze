package mod.auteur.rubissaphirtopaze.mixins;

import mod.auteur.rubissaphirtopaze.objet.outil.Etiquette;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.TierSortingRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
// Il manque le matériau netherite.
@Mixin(TierSortingRegistry.class)
public class MixinBlockState {
	@Inject(method = "isCorrectTierVanilla", at = @At("HEAD"), cancellable = true)
	private static void injectCustomMiningLevels(Tier tier, BlockState state, CallbackInfoReturnable<Boolean> cir) {
		int i = tier.getLevel();
		if (i < 7
			&& state.is(Etiquette.Bloc.outilEnAmethysteNecessaire))
			cir.setReturnValue(false);
		else if (i < 6
				&& state.is(Etiquette.Bloc.outilEnTopazeNecessaire))
			cir.setReturnValue(false);
		else if (i < 5
				&& (	state.is(Etiquette.Bloc.outilEnRubisNecessaire)
					||	state.is(Etiquette.Bloc.outilEnSaphirNecessaire)))
			cir.setReturnValue(false);
		else if (i < 3
				&& state.is(BlockTags.NEEDS_DIAMOND_TOOL))
			cir.setReturnValue(false);
		else if (i < 2
				&& state.is(BlockTags.NEEDS_IRON_TOOL))
			cir.setReturnValue(false);
		else if (i < 1
				&& state.is(BlockTags.NEEDS_STONE_TOOL))
			cir.setReturnValue(false);

		cir.setReturnValue(true);
	}
}*/