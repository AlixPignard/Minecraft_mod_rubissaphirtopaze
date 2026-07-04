package mod.auteur.rubissaphirtopaze.generateurDeDonnee;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
import mod.auteur.rubissaphirtopaze.bloc.BlocDeRubis;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.data.PackOutput;

import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;


public class GenerateurDEtatDeBloc extends BlockStateProvider {
	public GenerateurDEtatDeBloc(PackOutput sortie, ExistingFileHelper fichier) {
		super(sortie, RubisSaphirTopaze.modId, fichier);
	}

	@Override
	protected void registerStatesAndModels() {
		blocAvecUnObjet(BlocDeRubis.mineraiDeRubis);
		blocAvecUnObjet(BlocDeRubis.mineraiDeRubisDesProfondeurs);
		blocAvecUnObjet(BlocDeRubis.mineraiDeSaphir);
		blocAvecUnObjet(BlocDeRubis.mineraiDeSaphirDesProfondeurs);
		blocAvecUnObjet(BlocDeRubis.mineraiDeTopaze);
		blocAvecUnObjet(BlocDeRubis.mineraiDAmethyste);
		blocAvecUnObjet(BlocDeRubis.mineraiDExperience);
		blocAvecUnObjet(BlocDeRubis.mineraiDExperienceDesProfondeurs);
		blocAvecUnObjet(BlocDeRubis.mineraiDExperienceDuNether);
		blocAvecUnObjet(BlocDeRubis.mineraiDExperienceDeLEnd);

		blocAvecUnObjet(BlocDeRubis.blocDeRubis);
		blocAvecUnObjet(BlocDeRubis.blocDeSaphir);
		blocAvecUnObjet(BlocDeRubis.blocDeTopaze);
		blocAvecUnObjet(BlocDeRubis.blocDAmethyste);

		blocAvecUnObjet(BlocDeRubis.blocSonore);

		stairsBlock((StairBlock) BlocDeRubis.escalierEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()));
		slabBlock((SlabBlock) BlocDeRubis.dalleEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()), blockTexture(BlocDeRubis.blocDeRubis.get()));
		buttonBlock((ButtonBlock) BlocDeRubis.boutonEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()));
		pressurePlateBlock((PressurePlateBlock) BlocDeRubis.plaqueDePressionEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()));
		fenceBlock((FenceBlock) BlocDeRubis.barriereDeClotureEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()));
		fenceGateBlock((FenceGateBlock) BlocDeRubis.portailDeClotureEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()));
		wallBlock((WallBlock) BlocDeRubis.muretEnRubis.get(), blockTexture(BlocDeRubis.blocDeRubis.get()));
		doorBlockWithRenderType((DoorBlock) BlocDeRubis.porteEnRubis.get(), modLoc("block/porte_en_rubis_bas"), modLoc("block/porte_en_rubis_haut"), "cutout");
		trapdoorBlockWithRenderType((TrapDoorBlock) BlocDeRubis.trappeEnRubis.get(), modLoc("block/trappe_en_rubis"), true, "cutout");

		stairsBlock((StairBlock) BlocDeRubis.escalierEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		slabBlock((SlabBlock) BlocDeRubis.dalleEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		buttonBlock((ButtonBlock) BlocDeRubis.boutonEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		pressurePlateBlock((PressurePlateBlock) BlocDeRubis.plaqueDePressionEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		fenceBlock((FenceBlock) BlocDeRubis.barriereDeClotureEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		fenceGateBlock((FenceGateBlock) BlocDeRubis.portailDeClotureEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		wallBlock((WallBlock) BlocDeRubis.muretEnSaphir.get(), blockTexture(BlocDeRubis.blocDeSaphir.get()));
		doorBlockWithRenderType((DoorBlock) BlocDeRubis.porteEnSaphir.get(), modLoc("block/porte_en_rubis_bas"), modLoc("block/porte_en_rubis_haut"), "cutout");
		trapdoorBlockWithRenderType((TrapDoorBlock) BlocDeRubis.trappeEnSaphir.get(), modLoc("block/trappe_en_rubis"), true, "cutout");

		stairsBlock((StairBlock) BlocDeRubis.escalierEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		slabBlock((SlabBlock) BlocDeRubis.dalleEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		buttonBlock((ButtonBlock) BlocDeRubis.boutonEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		pressurePlateBlock((PressurePlateBlock) BlocDeRubis.plaqueDePressionEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		fenceBlock((FenceBlock) BlocDeRubis.barriereDeClotureEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		fenceGateBlock((FenceGateBlock) BlocDeRubis.portailDeClotureEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		wallBlock((WallBlock) BlocDeRubis.muretEnTopaze.get(), blockTexture(BlocDeRubis.blocDeTopaze.get()));
		doorBlockWithRenderType((DoorBlock) BlocDeRubis.porteEnTopaze.get(), modLoc("block/porte_en_rubis_bas"), modLoc("block/porte_en_rubis_haut"), "cutout");
		trapdoorBlockWithRenderType((TrapDoorBlock) BlocDeRubis.trappeEnTopaze.get(), modLoc("block/trappe_en_rubis"), true, "cutout");

		stairsBlock((StairBlock) BlocDeRubis.escalierEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		slabBlock((SlabBlock) BlocDeRubis.dalleEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		buttonBlock((ButtonBlock) BlocDeRubis.boutonEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		pressurePlateBlock((PressurePlateBlock) BlocDeRubis.plaqueDePressionEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		fenceBlock((FenceBlock) BlocDeRubis.barriereDeClotureEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		fenceGateBlock((FenceGateBlock) BlocDeRubis.portailDeClotureEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		wallBlock((WallBlock) BlocDeRubis.muretEnAmethyste.get(), blockTexture(BlocDeRubis.blocDAmethyste.get()));
		doorBlockWithRenderType((DoorBlock) BlocDeRubis.porteEnAmethyste.get(), modLoc("block/porte_en_rubis_bas"), modLoc("block/porte_en_rubis_haut"), "cutout");
		trapdoorBlockWithRenderType((TrapDoorBlock) BlocDeRubis.trappeEnAmethyste.get(), modLoc("block/trappe_en_rubis"), true, "cutout");
	}

	private void blocAvecUnObjet(RegistryObject<Block> registreDeBloc) {
		simpleBlockWithItem(registreDeBloc.get(), cubeAll(registreDeBloc.get()));
	}
}