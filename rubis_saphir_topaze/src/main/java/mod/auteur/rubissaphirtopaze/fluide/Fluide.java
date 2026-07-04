package mod.auteur.rubissaphirtopaze.fluide;
/*
import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;
import mod.auteur.rubissaphirtopaze.objet.Rubis;

import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class Fluide {
	public static final DeferredRegister<Fluid> registreDeFluide = DeferredRegister.create(ForgeRegistries.FLUIDS, RubisSaphirTopaze.modId);

	private static final ForgeFlowingFluid.Properties[] proprietesDeLEauDesEnfers = new ForgeFlowingFluid.Properties[1];

	public static final RegistryObject<ForgeFlowingFluid> eauDesEnfers = registreDeFluide.register("eau_des_enfers",
		() -> new ForgeFlowingFluid.Source(proprietesDeLEauDesEnfers[0]));

	public static final RegistryObject<ForgeFlowingFluid> eauDesEnfersCourante = registreDeFluide.register("eau_des_enfers_courante",
		() -> new ForgeFlowingFluid.Flowing(proprietesDeLEauDesEnfers[0]));


	static {
		proprietesDeLEauDesEnfers[0] = new ForgeFlowingFluid.Properties(
			() -> TypeDeFluide.typeDEauDesEnfers.get(),
			eauDesEnfers,
			eauDesEnfersCourante)
				.bucket(() -> Rubis.seauDEauDesEnfers.get())
				.block(() -> BlocDeRubis.blocDEauDesEnfers.get())
				.slopeFindDistance(4)
				.levelDecreasePerBlock(1);
	}
/*
	public static final ForgeFlowingFluid.Properties proprietesDeLEauDesEnfers =
		new ForgeFlowingFluid.Properties(
				TypeDeFluide.typeDEauDesEnfers,	// type de fluide
				() -> new Fluid,				// source ?
				eauDesEnfersCourante			// écoulement
			)
				.bucket(() -> Rubis.seauDesEnfers.get())
				.block(() -> BlocDeRubis.blocDEauDesEnfers.get())
				.slopeFindDistance(4)
				.levelDecreasePerBlock(1);
*/

/*	public static void register(IEventBus eventBus) {
		registreDeFluide.register(eventBus);
	}
}
*/