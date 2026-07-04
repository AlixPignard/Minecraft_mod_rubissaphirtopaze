package mod.auteur.rubissaphirtopaze.fluide;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;

import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class TypeDeFluide {
	public static final DeferredRegister<FluidType> registreDeFluide = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, RubisSaphirTopaze.modId);

	public static final RegistryObject<FluidType> typeDEauDesEnfers = registreDeFluide.register("eau_des_enfers",
			() -> new EauDesEnfers(
				FluidType.Properties.create()
					.canSwim(true)
					.canDrown(true)
					.canExtinguish(true)
					.supportsBoating(true)
					.density(1000)
					.viscosity(1000)
					.temperature(300)
			)
		);
}
