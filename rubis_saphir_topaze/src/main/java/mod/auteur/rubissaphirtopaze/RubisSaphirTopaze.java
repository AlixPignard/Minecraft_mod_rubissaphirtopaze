package mod.auteur.rubissaphirtopaze;

//import mod.auteur.rubissaphirtopaze.fluide.Fluide;
import mod.auteur.rubissaphirtopaze.fluide.TypeDeFluide;
import mod.auteur.rubissaphirtopaze.objet.Rubis;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;
import mod.auteur.rubissaphirtopaze.objet.outil.Etiquette;
import mod.auteur.rubissaphirtopaze.objet.outil.NiveauDOutil;
import mod.auteur.rubissaphirtopaze.objet.outil.OutilInstancie;
import mod.auteur.rubissaphirtopaze.objet.CategorieDObjetEnModeCreatif;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Mod(RubisSaphirTopaze.modId)
public class RubisSaphirTopaze {
    public static final String modId = "rubissaphirtopaze";
    private static final Logger LOGGER = LogManager.getLogger();

    public RubisSaphirTopaze(FMLJavaModLoadingContext context) {
        context.getModEventBus().addListener(this::setup);
        context.getModEventBus().addListener(this::clientSetup);

        IEventBus bus = context.getModEventBus();
        Rubis.register(bus);
        BlocDeRubis.register(bus);
		OutilInstancie.register(bus);
		//Fluide.register(bus);
        CategorieDObjetEnModeCreatif.register(bus);

        //bus.addListener(this::setup);

        MinecraftForge.EVENT_BUS.register(this);
        bus.addListener(this::addCreative);

        LOGGER.info("Mod chargé et évènement enregistré.");
    }

    private void setup(FMLCommonSetupEvent evenement) {

    }

    private void clientSetup(FMLClientSetupEvent evenement) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent evenement) {
        if (evenement.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            evenement.accept(Rubis.rubis);
            //evenement.accept(Rubis.rubisEnLigne);
        }
    }
/*
	// rendre bloc incassable -> bloc cassé puis regénéré
	// ajout de return après event.setCanceled
	@SubscribeEvent
	public void onBlockBreak(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		BlockState state = event.getState();
		Component message = Component.literal("[DEBUG] Évènement de minage détecté ! Bloc : " + event.getState().getBlock().getName());
		player.displayClientMessage(message, true);
System.out.println("[DEBUG] objet tenu : " + player.getMainHandItem().getItem().toString());
System.out.println("[DEBUG] classe : " + player.getMainHandItem().getItem().getClass().getName());
System.out.println("[DEBUG] null ? : " + (player.getMainHandItem().getItem() == null));
System.out.println("[DEBUG] air ? : " + player.getMainHandItem().isEmpty());
		if (player.getMainHandItem().getItem() instanceof TieredItem tieredItem) {
			Tier tier = tieredItem.getTier();
			int i = tier.getLevel();
			System.out.println("première condition : entré");
			//message = Component.literal("[DEBUG] Évènement de minage détecté ! Niveau : " + i + "Bloc : " + event.getState().getBlock().getName());
			//player.displayClientMessage(message, true);
			if (i < 7
				&& state.is(Etiquette.Bloc.outilEnAmethysteNecessaire)) {
				System.out.println("Niveau : " + i + "améthyste");
				message = Component.literal("Niveau : " + i + "améthyste");
				player.displayClientMessage(message, true);
				event.setCanceled(true);
			}
			else if (i < 6
					&& state.is(Etiquette.Bloc.outilEnTopazeNecessaire)) {
					System.out.println("Niveau : " + i + "topaze");
					message = Component.literal("Niveau : " + i + "topaze");
				player.displayClientMessage(message, true);
				event.setCanceled(true);
			}
			else if (i < 5
					&& (	state.is(Etiquette.Bloc.outilEnRubisNecessaire)
						||	state.is(Etiquette.Bloc.outilEnSaphirNecessaire))) {
						System.out.println("Niveau : " + i + "rubis ou saphir");
						message = Component.literal("Niveau : " + i + "rubis ou saphir");
				player.displayClientMessage(message, true);
				event.setCanceled(true);
				return;
			}
			else if (i < 3
					&& state.is(BlockTags.NEEDS_DIAMOND_TOOL)) {
					System.out.println("Niveau : " + i + "diamant");
					message = Component.literal("Niveau : " + i + "diamant");
				player.displayClientMessage(message, true);
				event.setCanceled(true);
			}
			else if (i < 2
					&& state.is(BlockTags.NEEDS_IRON_TOOL)) {
					System.out.println("Niveau : " + i + "fer");
					message = Component.literal("Niveau : " + i + "fer");
				player.displayClientMessage(message, true);
				event.setCanceled(true);
			}
			else {
				if (i < 1
					&& state.is(BlockTags.NEEDS_STONE_TOOL)) {
					System.out.println("Niveau : " + i + "pierre");
					message = Component.literal("Niveau : " + i + "pierre");
				player.displayClientMessage(message, true);
				event.setCanceled(true);
				}
				else {
					System.out.println("Niveau : " + i + "aucun niveau");
					event.setCanceled(false);
				}
			}
			System.out.println("Niveau : " + i + "rien");
			message = Component.literal("Niveau : " + i + "rien");
				player.displayClientMessage(message, true);
		}
		else if (player.getMainHandItem().canPerformAction(ToolActions.PICKAXE_DIG))
			System.out.println("sinon si");
		else
		System.out.println("sinon");
message = Component.literal("rien");
				player.displayClientMessage(message, true);
		event.setCanceled(false);
	}
*/

	@SubscribeEvent
	public void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		Player player = event.getEntity();
		BlockState state = event.getState();
		float originalSpeed = event.getOriginalSpeed();
		float newSpeed = originalSpeed /2; // event.getNewSpeed();

		if (player.isCreative()
			|| player.isSpectator())
			return;

		if (player.getMainHandItem().getItem() instanceof TieredItem tieredItem) {
/*
			if (i < 7
			&&	state.is(Etiquette.Bloc.outilEnAmethysteNecessaire))
				event.setNewSpeed(newSpeed);
			else if (i < 6
				&&	state.is(Etiquette.Bloc.outilEnTopazeNecessaire))
				event.setNewSpeed(newSpeed);
			else if (i < 5
				&&	(	state.is(Etiquette.Bloc.outilEnRubisNecessaire)
					||	state.is(Etiquette.Bloc.outilEnSaphirNecessaire)))
				event.setNewSpeed(newSpeed);
*/
			System.out.println("tiered item : " + originalSpeed);
			if (tieredItem.getTier().getLevel() < 5) {
				if (state.is(Etiquette.Bloc.outilEnAmethysteNecessaire)) {
					event.setNewSpeed(originalSpeed /2 /NiveauDOutil.Niveau.amethyste.getLevel());
					return;
				}

				if (state.is(Etiquette.Bloc.outilEnTopazeNecessaire)) {
					event.setNewSpeed(originalSpeed /2 /NiveauDOutil.Niveau.topaze.getLevel());
					return;
				}
/*
				if (state.is(Etiquette.Bloc.outilEnRubisNecessaire)
				||	state.is(Etiquette.Bloc.outilEnSaphirNecessaire)) {
					event.setNewSpeed(newSpeed /NiveauDOutil.rubisNiveau.getLevel());
					System.out.println("tiered item : rubis ou saphir " + originalSpeed + " " + newSpeed /NiveauDOutil.rubisNiveau.getLevel());
					return;
				}*/
				System.out.println("niveau 5");
			}
/*
			if (i < 3
			&&	state.is(BlockTags.NEEDS_DIAMOND_TOOL)) {
				event.setNewSpeed(newSpeed /Tiers.DIAMOND.getLevel());
				return;
			}

			if (i < 2
			&&	state.is(BlockTags.NEEDS_IRON_TOOL)) {
				event.setNewSpeed(newSpeed /Tiers.IRON.getLevel());
				return;
			}

			if (i < 1
			&&	state.is(BlockTags.NEEDS_STONE_TOOL))
				event.setNewSpeed(newSpeed /Tiers.STONE.getLevel());
*/
		}
	}



	@SubscribeEvent
	public void onBlockBreak(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		BlockState state = event.getState();

		if (player.getMainHandItem().getItem() instanceof TieredItem tieredItem) {
			Tier tier = tieredItem.getTier();
			int i = tier.getLevel();
/*
			if (i < 7
			&&	state.is(Etiquette.Bloc.outilEnAmethysteNecessaire)) {
				event.setCanceled(true);
				event.getLevel().destroyBlock(event.getPos(), false, player);
				player.getMainHandItem().hurtAndBreak(10, player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
				System.out.println("amethyste");
				return;
			}

			if (i < 6
			&&	state.is(Etiquette.Bloc.outilEnTopazeNecessaire)) {
				event.setCanceled(true);
				event.getLevel().destroyBlock(event.getPos(), false, player);
				player.getMainHandItem().hurtAndBreak(10, player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
				System.out.println("topaze");
				return;
			}

			if (i < 5
			&&	(	state.is(Etiquette.Bloc.outilEnRubisNecessaire)
				||	state.is(Etiquette.Bloc.outilEnSaphirNecessaire))) {
				event.setCanceled(true);
				event.getLevel().destroyBlock(event.getPos(), false, player);
				player.getMainHandItem().hurtAndBreak(10, player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
				System.out.println("rubis et saphir");
				return;
			}
*/
			if (i < 5) {
				if (state.is(Etiquette.Bloc.outilEnAmethysteNecessaire)) {
					event.setCanceled(true);
					event.getLevel().destroyBlock(event.getPos(), false, player);
					player.getMainHandItem().hurtAndBreak(2 *NiveauDOutil.Niveau.amethyste.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
					System.out.println("amethyste");
					return;
				}

				if (state.is(Etiquette.Bloc.outilEnTopazeNecessaire)) {
					event.setCanceled(true);
					event.getLevel().destroyBlock(event.getPos(), false, player);
					player.getMainHandItem().hurtAndBreak(2 *NiveauDOutil.Niveau.topaze.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
					System.out.println("topaze");
					return;
				}

				if (state.is(Etiquette.Bloc.outilEnRubisNecessaire)
				||	state.is(Etiquette.Bloc.outilEnSaphirNecessaire)) {
					event.setCanceled(true);
					event.getLevel().destroyBlock(event.getPos(), false, player);
					player.getMainHandItem().hurtAndBreak(2 *NiveauDOutil.Niveau.rubis.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
					System.out.println("rubis et saphir");
					return;
				}
			}
/*
			if (i < 3
			&&	state.is(BlockTags.NEEDS_DIAMOND_TOOL)) {
					event.setCanceled(true);
					event.getLevel().destroyBlock(event.getPos(), false, player);
					player.getMainHandItem().hurtAndBreak(2 *Tiers.DIAMOND.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
					System.out.println("diamant");
					return;
			}

			if (i < 2
			&&	state.is(BlockTags.NEEDS_IRON_TOOL)) {
				event.setCanceled(true);
				event.getLevel().destroyBlock(event.getPos(), false, player);
				player.getMainHandItem().hurtAndBreak(2 *Tiers.IRON.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
				System.out.println("fer");
				return;
			}

			if (i < 1
			&&	state.is(BlockTags.NEEDS_STONE_TOOL)) {
				event.setCanceled(true);
				event.getLevel().destroyBlock(event.getPos(), false, player);
				player.getMainHandItem().hurtAndBreak(2 *Tiers.STONE.getLevel(), player, p -> p.broadcastBreakEvent(player.getUsedItemHand()));
				System.out.println("pierre");
				return;
			}
*/
		//	event.setCanceled(false);
		//	System.out.println("aucun");
		//	return;
		}

		event.setCanceled(false);
	}
}