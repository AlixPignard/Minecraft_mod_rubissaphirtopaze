package mod.auteur.rubissaphirtopaze.bloc;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;
//import mod.auteur.rubissaphirtopaze.fluide.Fluide;
import mod.auteur.rubissaphirtopaze.objet.Rubis;

import mod.auteur.rubissaphirtopaze.objet.outil.NiveauDOutil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.sounds.SoundEvents;

import net.minecraft.util.valueproviders.UniformInt;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;

import java.util.function.Supplier;


public class BlocDeRubis {
	public static final DeferredRegister<Block> registreDeBloc = DeferredRegister.create(ForgeRegistries.BLOCKS, RubisSaphirTopaze.modId);

	public static final RegistryObject<Block> blocDeRubis = registerBlock("bloc_de_rubis", () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
	public static final RegistryObject<Block> blocDeSaphir = registerBlock("bloc_de_saphir", () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
	public static final RegistryObject<Block> blocDeTopaze = registerBlock("bloc_de_topaze", () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
	public static final RegistryObject<Block> blocDAmethyste = registerBlock("bloc_d_amethyste", () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));

	private static BlockBehaviour.Properties patronDuMineraiDeRubis() {
		return BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops();
	}
	private static BlockBehaviour.Properties patronDuMineraiDeSaphir() {
		return BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops();
	}
	private static BlockBehaviour.Properties patronDuMineraiDeTopaze() {
		return BlockBehaviour.Properties.of().mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 3.0F).sound(SoundType.NETHER_ORE);
	}
	private static BlockBehaviour.Properties patronDuMineraiDAmethyste() {
		return BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 3.0F);
	}
	private static BlockBehaviour.Properties patronDuMineraiDExperience() {
		return BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops();
	}

	private static Supplier<Block> patronDeMinerai(BlockBehaviour.Properties propriete) {
		return () -> new DropExperienceBlock(propriete, UniformInt.of(4, 8));
	}

/*	private static Block patron(String nom, Block bloc) {
		return Registry.register(BuiltInRegistries.BLOCK, nom, bloc);
	}
	public static final RegistryObject<Block> mineraiDeRubis = registerBlock("minerai_de_rubis",
		() -> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f).requiresCorrectToolForDrops(), UniformInt.of(4, 8)));
	public static final RegistryObject<Block> mineraiDeRubis = registerBlock("minerai_de_rubis",
		() -> new DropExperienceBlock(BlockBehaviour.Properties.copy(patronDuMineraiDeRubis)));
*/
	public static final RegistryObject<Block> mineraiDeRubis = registerBlock("minerai_de_rubis",
		patronDeMinerai(patronDuMineraiDeRubis().mapColor(MapColor.STONE).strength(3.0F, 3.0F)));
	public static final RegistryObject<Block> mineraiDeRubisDesProfondeurs = registerBlock("minerai_de_rubis_des_profondeurs",
		patronDeMinerai(patronDuMineraiDeRubis().mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F)/*.instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 3.0F), UniformInt.of(4, 8)*/.sound(SoundType.DEEPSLATE)));

	public static final RegistryObject<Block> mineraiDeSaphir = registerBlock("minerai_de_saphir",
		patronDeMinerai(patronDuMineraiDeSaphir().mapColor(MapColor.STONE).strength(3.0F, 3.0F)));
	public static final RegistryObject<Block> mineraiDeSaphirDesProfondeurs = registerBlock("minerai_de_saphir_des_profondeurs",
		patronDeMinerai(patronDuMineraiDeSaphir().mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE)));

	public static final RegistryObject<Block> mineraiDeTopaze = registerBlock("minerai_de_topaze",
		patronDeMinerai(patronDuMineraiDeTopaze()));

	public static final RegistryObject<Block> mineraiDAmethyste = registerBlock("minerai_d_amethyste",
		patronDeMinerai(patronDuMineraiDAmethyste()));

	public static final RegistryObject<Block> mineraiDExperience = registerBlock("minerai_d_experience",
		patronDeMinerai(patronDuMineraiDExperience().mapColor(MapColor.STONE).strength(3.0F, 3.0F)));
	public static final RegistryObject<Block> mineraiDExperienceDesProfondeurs = registerBlock("minerai_d_experience_des_profondeurs",
		patronDeMinerai(patronDuMineraiDExperience().mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE)));
	public static final RegistryObject<Block> mineraiDExperienceDuNether = registerBlock("minerai_d_experience_du_nether",
		patronDeMinerai(patronDuMineraiDExperience().mapColor(MapColor.NETHER).strength(3.0F, 3.0F).sound(SoundType.NETHER_ORE)));
	public static final RegistryObject<Block> mineraiDExperienceDeLEnd = registerBlock("minerai_d_experience_de_l_end",
		patronDeMinerai(patronDuMineraiDExperience()));

//	public cryorite…



	public static final RegistryObject<Block> blocSonore = registerBlock("bloc_sonore",
		() -> new BlocSonore(BlockBehaviour.Properties.copy(Blocks.STONE)));





	public static final RegistryObject<Block> escalierEnRubis = registerBlock("escalier_en_rubis",
		() -> new StairBlock(
			() -> blocDeRubis.get().defaultBlockState(),
				BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> dalleEnRubis = registerBlock("dalle_en_rubis",
		() -> new SlabBlock(
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> boutonEnRubis = registerBlock("bouton_en_rubis",
		() -> new ButtonBlock(
			BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(SoundType.AMETHYST),
			BlockSetType.IRON,
			10,
			true));

	public static final RegistryObject<Block> plaqueDePressionEnRubis = registerBlock("plaque_de_pression_en_rubis",
		() -> new PressurePlateBlock(
			PressurePlateBlock.Sensitivity.EVERYTHING,
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST), BlockSetType.IRON));

	public static final RegistryObject<Block> barriereDeClotureEnRubis = registerBlock("barriere_de_cloture_en_rubis",
		() -> new FenceBlock(
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> portailDeClotureEnRubis = registerBlock("portail_de_cloture_en_rubis",
		() -> new FenceGateBlock(
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST),
			SoundEvents.CHAIN_PLACE,
			SoundEvents.ANVIL_BREAK));

	public static final RegistryObject<Block> muretEnRubis = registerBlock("muret_en_rubis",
		() -> new WallBlock(
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> porteEnRubis = registerBlock("porte_en_rubis",
		() -> new DoorBlock(
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
			BlockSetType.IRON));

	public static final RegistryObject<Block> trappeEnRubis = registerBlock("trappe_en_rubis",
		() -> new TrapDoorBlock(
			BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
			BlockSetType.IRON));


	public static final RegistryObject<Block> escalierEnSaphir = registerBlock("escalier_en_saphir",
			() -> new StairBlock(
					() -> blocDeSaphir.get().defaultBlockState(),
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> dalleEnSaphir = registerBlock("dalle_en_saphir",
			() -> new SlabBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> boutonEnSaphir = registerBlock("bouton_en_saphir",
			() -> new ButtonBlock(
					BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(SoundType.AMETHYST),
					BlockSetType.IRON,
					10,
					true));

	public static final RegistryObject<Block> plaqueDePressionEnSaphir = registerBlock("plaque_de_pression_en_saphir",
			() -> new PressurePlateBlock(
					PressurePlateBlock.Sensitivity.EVERYTHING,
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST), BlockSetType.IRON));

	public static final RegistryObject<Block> barriereDeClotureEnSaphir = registerBlock("barriere_de_cloture_en_saphir",
			() -> new FenceBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> portailDeClotureEnSaphir = registerBlock("portail_de_cloture_en_saphir",
			() -> new FenceGateBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST),
					SoundEvents.CHAIN_PLACE,
					SoundEvents.ANVIL_BREAK));

	public static final RegistryObject<Block> muretEnSaphir = registerBlock("muret_en_saphir",
			() -> new WallBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> porteEnSaphir = registerBlock("porte_en_saphir",
			() -> new DoorBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
					BlockSetType.IRON));

	public static final RegistryObject<Block> trappeEnSaphir = registerBlock("trappe_en_saphir",
			() -> new TrapDoorBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
					BlockSetType.IRON));


	public static final RegistryObject<Block> escalierEnTopaze = registerBlock("escalier_en_topaze",
			() -> new StairBlock(
					() -> blocDeTopaze.get().defaultBlockState(),
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> dalleEnTopaze = registerBlock("dalle_en_topaze",
			() -> new SlabBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> boutonEnTopaze = registerBlock("bouton_en_topaze",
			() -> new ButtonBlock(
					BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(SoundType.AMETHYST),
					BlockSetType.IRON,
					10,
					true));

	public static final RegistryObject<Block> plaqueDePressionEnTopaze = registerBlock("plaque_de_pression_en_topaze",
			() -> new PressurePlateBlock(
					PressurePlateBlock.Sensitivity.EVERYTHING,
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST), BlockSetType.IRON));

	public static final RegistryObject<Block> barriereDeClotureEnTopaze = registerBlock("barriere_de_cloture_en_topaze",
			() -> new FenceBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> portailDeClotureEnTopaze = registerBlock("portail_de_cloture_en_topaze",
			() -> new FenceGateBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST),
					SoundEvents.CHAIN_PLACE,
					SoundEvents.ANVIL_BREAK));

	public static final RegistryObject<Block> muretEnTopaze = registerBlock("muret_en_topaze",
			() -> new WallBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> porteEnTopaze = registerBlock("porte_en_topaze",
			() -> new DoorBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
					BlockSetType.IRON));

	public static final RegistryObject<Block> trappeEnTopaze = registerBlock("trappe_en_topaze",
			() -> new TrapDoorBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
					BlockSetType.IRON));


	public static final RegistryObject<Block> escalierEnAmethyste = registerBlock("escalier_en_amethyste",
			() -> new StairBlock(
					() -> blocDeRubis.get().defaultBlockState(),
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> dalleEnAmethyste = registerBlock("dalle_en_amethyste",
			() -> new SlabBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> boutonEnAmethyste = registerBlock("bouton_en_amethyste",
			() -> new ButtonBlock(
					BlockBehaviour.Properties.copy(Blocks.STONE_BUTTON).sound(SoundType.AMETHYST),
					BlockSetType.IRON,
					10,
					true));

	public static final RegistryObject<Block> plaqueDePressionEnAmethyste = registerBlock("plaque_de_pression_en_amethyste",
			() -> new PressurePlateBlock(
					PressurePlateBlock.Sensitivity.EVERYTHING,
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST), BlockSetType.IRON));

	public static final RegistryObject<Block> barriereDeClotureEnAmethyste = registerBlock("barriere_de_cloture_en_amethyste",
			() -> new FenceBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> portailDeClotureEnAmethyste = registerBlock("portail_de_cloture_en_amethyste",
			() -> new FenceGateBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST),
					SoundEvents.CHAIN_PLACE,
					SoundEvents.ANVIL_BREAK));

	public static final RegistryObject<Block> muretEnAmethyste = registerBlock("muret_en_amethyste",
			() -> new WallBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST)));

	public static final RegistryObject<Block> porteEnAmethyste = registerBlock("porte_en_amethyste",
			() -> new DoorBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
					BlockSetType.IRON));

	public static final RegistryObject<Block> trappeEnAmethyste = registerBlock("trappe_en_amethyste",
			() -> new TrapDoorBlock(
					BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.AMETHYST).noOcclusion(),
					BlockSetType.IRON));





/*
	public static final RegistryObject<LiquidBlock> blocDEauDesEnfers = registreDeBloc.register("eau_des_enfers",
			() -> new LiquidBlock(
				() -> Fluide.eauDesEnfers.get(),
				BlockBehaviour.Properties.of()
					.noLootTable()
					.strength(100.0F)
					.noCollission()
					.replaceable()
				)
		);
*/





	private static <T extends Block> RegistryObject<T> registerBlock(String nom, Supplier<T> bloc) {
		RegistryObject<T> blocConstruit = registreDeBloc.register(nom, bloc);
		registerBlockItem(nom, blocConstruit);
		return blocConstruit;
	}

	private static <T extends Block> RegistryObject<Item> registerBlockItem(String nom, RegistryObject<T> bloc) {
		return Rubis.registreDObjet.register(nom, () -> new BlockItem(bloc.get(), new Item.Properties()));
	}

	/*public static final RegistryObject<Block>  blocDeRubis = registreDeBloc.register("bloc de rubis", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.IRON)));

	public static RegistryObject<Block> createBlock(String nom, Supplier<? extends Block> distributeur) {
		RegistryObject<Block> bloc = registreDeBloc.register(nom, distributeur);
		Rubis.registreDObjet.register(nom, () -> new BlockItem(bloc.get(), new Item.Properties()));
		return bloc;
	}*/

	public static void register(IEventBus eventBus) {
		registreDeBloc.register(eventBus);
	}

/*
	public boolean canHarvestBlock(BlockState etat, BlockGetter monde, BlockPos positionDuBloc, Player joueur) {
		ItemStack objet = joueur.getMainHandItem();
		if (objet.getItem() instanceof TieredItem tieredItem) {
			Tier niveau = tieredItem.getTier();
			if (niveau instanceof NiveauDOutil niveauDOutil)
				return niveauDOutil.getLevel() >= 6;

			return false;
		}
		return false;
	}
*/
}