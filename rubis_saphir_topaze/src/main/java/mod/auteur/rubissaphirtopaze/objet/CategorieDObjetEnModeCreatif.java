package mod.auteur.rubissaphirtopaze.objet;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;

import mod.auteur.rubissaphirtopaze.objet.outil.OutilInstancie;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;


public class CategorieDObjetEnModeCreatif {
    public static final DeferredRegister<CreativeModeTab> registreDeCategorieDObjetEnModeSurvie = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RubisSaphirTopaze.modId);

    public static final RegistryObject<CreativeModeTab> categorie =
            registreDeCategorieDObjetEnModeSurvie.register("rubis_saphir_et_topaze",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(Rubis.rubis.get()))
                            .title(Component.translatable("creativetab.categorie"))
                            .displayItems((pParameters, sortie) -> {
                                sortie.accept(Rubis.rubis.get());
                                sortie.accept(Rubis.saphir.get());
                                sortie.accept(Rubis.topaze.get());
                                sortie.accept(Rubis.amethyste.get());
                                sortie.accept(BlocDeRubis.blocDeRubis.get());
                                sortie.accept(BlocDeRubis.blocDeSaphir.get());
                                sortie.accept(BlocDeRubis.blocDeTopaze.get());
                                sortie.accept(BlocDeRubis.blocDAmethyste.get());

                                sortie.accept(BlocDeRubis.mineraiDeRubis.get());
                                sortie.accept(BlocDeRubis.mineraiDeRubisDesProfondeurs.get());
                                sortie.accept(BlocDeRubis.mineraiDeSaphir.get());
                                sortie.accept(BlocDeRubis.mineraiDeSaphirDesProfondeurs.get());
                                sortie.accept(BlocDeRubis.mineraiDeTopaze.get());
                                sortie.accept(BlocDeRubis.mineraiDAmethyste.get());
                                sortie.accept(BlocDeRubis.mineraiDExperience.get());
                                sortie.accept(BlocDeRubis.mineraiDExperienceDesProfondeurs.get());
                                sortie.accept(BlocDeRubis.mineraiDExperienceDuNether.get());
                                sortie.accept(BlocDeRubis.mineraiDExperienceDeLEnd.get());

								sortie.accept(OutilInstancie.epeeEnRubis.get());
								sortie.accept(OutilInstancie.piocheEnRubis.get());
								sortie.accept(OutilInstancie.hacheEnRubis.get());
								sortie.accept(OutilInstancie.pelleEnRubis.get());
								sortie.accept(OutilInstancie.houeEnRubis.get());
                                sortie.accept(OutilInstancie.epeeEnSaphir.get());
                                sortie.accept(OutilInstancie.piocheEnSaphir.get());
                                sortie.accept(OutilInstancie.hacheEnSaphir.get());
                                sortie.accept(OutilInstancie.pelleEnSaphir.get());
                                sortie.accept(OutilInstancie.houeEnSaphir.get());
                                sortie.accept(OutilInstancie.epeeEnTopaze.get());
                                sortie.accept(OutilInstancie.piocheEnTopaze.get());
                                sortie.accept(OutilInstancie.hacheEnTopaze.get());
                                sortie.accept(OutilInstancie.pelleEnTopaze.get());
                                sortie.accept(OutilInstancie.houeEnTopaze.get());
                                sortie.accept(OutilInstancie.epeeEnAmethyste.get());
                                sortie.accept(OutilInstancie.piocheEnAmethyste.get());
                                sortie.accept(OutilInstancie.hacheEnAmethyste.get());
                                sortie.accept(OutilInstancie.pelleEnAmethyste.get());
                                sortie.accept(OutilInstancie.houeEnAmethyste.get());

								sortie.accept(Rubis.casqueEnRubis.get());
								sortie.accept(Rubis.plastronEnRubis.get());
								sortie.accept(Rubis.jambieresEnRubis.get());
								sortie.accept(Rubis.bottesEnRubis.get());
                                sortie.accept(Rubis.casqueEnSaphir.get());
                                sortie.accept(Rubis.plastronEnSaphir.get());
                                sortie.accept(Rubis.jambieresEnSaphir.get());
                                sortie.accept(Rubis.bottesEnSaphir.get());
								sortie.accept(Rubis.casqueEnTopaze.get());
								sortie.accept(Rubis.plastronEnTopaze.get());
								sortie.accept(Rubis.jambieresEnTopaze.get());
								sortie.accept(Rubis.bottesEnTopaze.get());
								sortie.accept(Rubis.casqueEnAmethyste.get());
								sortie.accept(Rubis.plastronEnAmethyste.get());
								sortie.accept(Rubis.jambieresEnAmethyste.get());
								sortie.accept(Rubis.bottesEnAmethyste.get());

                                sortie.accept(Rubis.detecteurDeMetal.get());
                                sortie.accept(BlocDeRubis.blocSonore.get());
                                sortie.accept(Rubis.fraise.get());
                                sortie.accept(Rubis.pommeDePain.get());


                                sortie.accept(BlocDeRubis.escalierEnRubis.get());
                                sortie.accept(BlocDeRubis.dalleEnRubis.get());
                                sortie.accept(BlocDeRubis.boutonEnRubis.get());
                                sortie.accept(BlocDeRubis.plaqueDePressionEnRubis.get());
                                sortie.accept(BlocDeRubis.barriereDeClotureEnRubis.get());
                                sortie.accept(BlocDeRubis.portailDeClotureEnRubis.get());
                                sortie.accept(BlocDeRubis.muretEnRubis.get());
                                sortie.accept(BlocDeRubis.porteEnRubis.get());
                                sortie.accept(BlocDeRubis.trappeEnRubis.get());

								sortie.accept(BlocDeRubis.escalierEnSaphir.get());
								sortie.accept(BlocDeRubis.dalleEnSaphir.get());
								sortie.accept(BlocDeRubis.boutonEnSaphir.get());
								sortie.accept(BlocDeRubis.plaqueDePressionEnSaphir.get());
								sortie.accept(BlocDeRubis.barriereDeClotureEnSaphir.get());
								sortie.accept(BlocDeRubis.portailDeClotureEnSaphir.get());
								sortie.accept(BlocDeRubis.muretEnSaphir.get());
								sortie.accept(BlocDeRubis.porteEnSaphir.get());
								sortie.accept(BlocDeRubis.trappeEnSaphir.get());

								sortie.accept(BlocDeRubis.escalierEnTopaze.get());
								sortie.accept(BlocDeRubis.dalleEnTopaze.get());
								sortie.accept(BlocDeRubis.boutonEnTopaze.get());
								sortie.accept(BlocDeRubis.plaqueDePressionEnTopaze.get());
								sortie.accept(BlocDeRubis.barriereDeClotureEnTopaze.get());
								sortie.accept(BlocDeRubis.portailDeClotureEnTopaze.get());
								sortie.accept(BlocDeRubis.muretEnTopaze.get());
								sortie.accept(BlocDeRubis.porteEnTopaze.get());
								sortie.accept(BlocDeRubis.trappeEnTopaze.get());

								sortie.accept(BlocDeRubis.escalierEnAmethyste.get());
								sortie.accept(BlocDeRubis.dalleEnAmethyste.get());
								sortie.accept(BlocDeRubis.boutonEnAmethyste.get());
								sortie.accept(BlocDeRubis.plaqueDePressionEnAmethyste.get());
								sortie.accept(BlocDeRubis.barriereDeClotureEnAmethyste.get());
								sortie.accept(BlocDeRubis.portailDeClotureEnAmethyste.get());
								sortie.accept(BlocDeRubis.muretEnAmethyste.get());
								sortie.accept(BlocDeRubis.porteEnAmethyste.get());
								sortie.accept(BlocDeRubis.trappeEnAmethyste.get());



								//sortie.accept(Rubis.seauDEauDesEnfers.get());
                            })
                            .build());

    public static void register(IEventBus eventBus) {
        registreDeCategorieDObjetEnModeSurvie.register(eventBus);
    }
}