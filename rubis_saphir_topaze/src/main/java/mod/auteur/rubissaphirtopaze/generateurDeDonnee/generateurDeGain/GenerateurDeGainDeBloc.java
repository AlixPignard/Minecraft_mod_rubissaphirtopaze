package mod.auteur.rubissaphirtopaze.generateurDeDonnee.generateurDeGain;

import mod.auteur.rubissaphirtopaze.objet.Rubis;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import net.minecraftforge.registries.RegistryObject;

import java.util.Set;


public class GenerateurDeGainDeBloc extends BlockLootSubProvider {
	public GenerateurDeGainDeBloc() {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags());
	}

	@Override
	protected void generate() {
		//this.dropSelf(BlocDeRubis.mineraiDeRubis.get());
		this.dropSelf(BlocDeRubis.blocDeRubis.get());
		this.dropSelf(BlocDeRubis.blocDeSaphir.get());
		this.dropSelf(BlocDeRubis.blocDeTopaze.get());
		this.dropSelf(BlocDeRubis.blocDAmethyste.get());
		this.dropSelf(BlocDeRubis.blocSonore.get());

		this.add(BlocDeRubis.mineraiDeRubis.get(), bloc -> creerUnMineraiCommeDuDiamant(BlocDeRubis.mineraiDeRubis.get(), Rubis.rubis.get()));
		this.add(BlocDeRubis.mineraiDeRubisDesProfondeurs.get(), bloc -> creerUnMineraiCommeDuDiamant(BlocDeRubis.mineraiDeRubisDesProfondeurs.get(), Rubis.rubis.get()));
		this.add(BlocDeRubis.mineraiDeSaphir.get(), bloc -> creerUnMineraiCommeDuDiamant(BlocDeRubis.mineraiDeSaphir.get(), Rubis.saphir.get()));
		this.add(BlocDeRubis.mineraiDeSaphirDesProfondeurs.get(), bloc -> creerUnMineraiCommeDuDiamant(BlocDeRubis.mineraiDeSaphirDesProfondeurs.get(), Rubis.saphir.get()));
		this.add(BlocDeRubis.mineraiDeTopaze.get(), bloc -> creerUnMineraiCommeDuDiamant(BlocDeRubis.mineraiDeTopaze.get(), Rubis.topaze.get()));
		this.add(BlocDeRubis.mineraiDAmethyste.get(), bloc -> creerUnMineraiCommeDuDiamant(BlocDeRubis.mineraiDAmethyste.get(), Rubis.amethyste.get()));
		// à modifier pour obtenir de l'expérience uniquement
		this.dropSelf(BlocDeRubis.mineraiDExperience.get());
		this.dropSelf(BlocDeRubis.mineraiDExperienceDesProfondeurs.get());
		this.dropSelf(BlocDeRubis.mineraiDExperienceDuNether.get());
		this.dropSelf(BlocDeRubis.mineraiDExperienceDeLEnd.get());


		this.dropSelf(BlocDeRubis.escalierEnRubis.get());
		this.dropSelf(BlocDeRubis.boutonEnRubis.get());
		this.dropSelf(BlocDeRubis.plaqueDePressionEnRubis.get());
		this.dropSelf(BlocDeRubis.barriereDeClotureEnRubis.get());
		this.dropSelf(BlocDeRubis.portailDeClotureEnRubis.get());
		this.dropSelf(BlocDeRubis.muretEnRubis.get());
		this.dropSelf(BlocDeRubis.trappeEnRubis.get());
		this.add(BlocDeRubis.dalleEnRubis.get(), block -> createSlabItemTable(BlocDeRubis.dalleEnRubis.get()));
		this.add(BlocDeRubis.porteEnRubis.get(), block -> createDoorTable(BlocDeRubis.porteEnRubis.get()));

		this.dropSelf(BlocDeRubis.escalierEnSaphir.get());
		this.dropSelf(BlocDeRubis.boutonEnSaphir.get());
		this.dropSelf(BlocDeRubis.plaqueDePressionEnSaphir.get());
		this.dropSelf(BlocDeRubis.barriereDeClotureEnSaphir.get());
		this.dropSelf(BlocDeRubis.portailDeClotureEnSaphir.get());
		this.dropSelf(BlocDeRubis.muretEnSaphir.get());
		this.dropSelf(BlocDeRubis.trappeEnSaphir.get());
		this.add(BlocDeRubis.dalleEnSaphir.get(), block -> createSlabItemTable(BlocDeRubis.dalleEnSaphir.get()));
		this.add(BlocDeRubis.porteEnSaphir.get(), block -> createDoorTable(BlocDeRubis.porteEnSaphir.get()));

		this.dropSelf(BlocDeRubis.escalierEnTopaze.get());
		this.dropSelf(BlocDeRubis.boutonEnTopaze.get());
		this.dropSelf(BlocDeRubis.plaqueDePressionEnTopaze.get());
		this.dropSelf(BlocDeRubis.barriereDeClotureEnTopaze.get());
		this.dropSelf(BlocDeRubis.portailDeClotureEnTopaze.get());
		this.dropSelf(BlocDeRubis.muretEnTopaze.get());
		this.dropSelf(BlocDeRubis.trappeEnTopaze.get());
		this.add(BlocDeRubis.dalleEnTopaze.get(), block -> createSlabItemTable(BlocDeRubis.dalleEnTopaze.get()));
		this.add(BlocDeRubis.porteEnTopaze.get(), block -> createDoorTable(BlocDeRubis.porteEnTopaze.get()));

		this.dropSelf(BlocDeRubis.escalierEnAmethyste.get());
		this.dropSelf(BlocDeRubis.boutonEnAmethyste.get());
		this.dropSelf(BlocDeRubis.plaqueDePressionEnAmethyste.get());
		this.dropSelf(BlocDeRubis.barriereDeClotureEnAmethyste.get());
		this.dropSelf(BlocDeRubis.portailDeClotureEnAmethyste.get());
		this.dropSelf(BlocDeRubis.muretEnAmethyste.get());
		this.dropSelf(BlocDeRubis.trappeEnAmethyste.get());
		this.add(BlocDeRubis.dalleEnAmethyste.get(), block -> createSlabItemTable(BlocDeRubis.dalleEnAmethyste.get()));
		this.add(BlocDeRubis.porteEnAmethyste.get(), block -> createDoorTable(BlocDeRubis.porteEnAmethyste.get()));
	}

	protected LootTable.Builder creerLeRubisCommeDuCuivre(Block bloc, Item objet) {
		return createSilkTouchDispatchTable(bloc,
			this.applyExplosionDecay(bloc,
				LootItem.lootTableItem(objet)
					.apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
					.apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
	}

	protected LootTable.Builder creerUnMineraiCommeDuDiamant(Block bloc, Item objet) {
		return createSilkTouchDispatchTable(bloc,
				this.applyExplosionDecay(bloc,
						LootItem.lootTableItem(objet)
								.apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
								.apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
	}

	@Override
	protected Iterable<Block> getKnownBlocks() {
		return BlocDeRubis.registreDeBloc.getEntries().stream().map(RegistryObject::get)::iterator;
	}
}