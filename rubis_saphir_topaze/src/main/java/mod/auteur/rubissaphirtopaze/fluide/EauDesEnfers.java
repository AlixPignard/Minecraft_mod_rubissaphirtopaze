package mod.auteur.rubissaphirtopaze.fluide;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;


public class EauDesEnfers extends FluidType {
	public EauDesEnfers(Properties properties) {
		super(properties);
	}

	@Override
	public boolean isVaporizedOnPlacement(Level niveau, BlockPos positionDuBloc, FluidStack pile) {
		return false; // empêche l'évaporation dans les enfers
	}
}
