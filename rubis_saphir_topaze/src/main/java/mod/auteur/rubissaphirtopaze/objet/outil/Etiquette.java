package mod.auteur.rubissaphirtopaze.objet.outil;

import mod.auteur.rubissaphirtopaze.RubisSaphirTopaze;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;


public class Etiquette {
	public static class Bloc {
/*		public static final TagKey<Block> outilEnRubisNecessaire = etiquette("outil_en_rubis_necessaire");
		public static final TagKey<Block> outilEnSaphirNecessaire = etiquette("outil_en_saphir_necessaire");
		public static final TagKey<Block> outilEnTopazeNecessaire = etiquette("outil_en_topaze_necessaire");
		public static final TagKey<Block> outilEnAmethysteNecessaire = etiquette("outil_en_amethyste_necessaire");
*/

		static String[] retourRubis = decompose("needs_rubis_tool", ':');
		public static final TagKey<Block> outilEnRubisNecessaire = BlockTags.create(ResourceLocation.fromNamespaceAndPath(retourRubis[0], retourRubis[1]));
		static String[] retourSaphir = decompose("needs_saphir_tool", ':');
		public static final TagKey<Block> outilEnSaphirNecessaire = BlockTags.create(ResourceLocation.fromNamespaceAndPath(retourSaphir[0], retourSaphir[1]));
		static String[] retourTopaze = decompose("needs_topaze_tool", ':');
		public static final TagKey<Block> outilEnTopazeNecessaire = BlockTags.create(ResourceLocation.fromNamespaceAndPath(retourTopaze[0], retourTopaze[1]));
		static String[] retourAmethyste = decompose("needs_amethyste_tool", ':');
		public static final TagKey<Block> outilEnAmethysteNecessaire = BlockTags.create(ResourceLocation.fromNamespaceAndPath(retourAmethyste[0], retourAmethyste[1]));

		public static final TagKey<Block> detectionDeMetal = etiquette("detection_de_metal");

		private static TagKey<Block> etiquette(String nom) {
			return BlockTags.create(ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, nom));
		}
	}

	public static class Objet {

		private static TagKey<Item> etiquette(String nom) {
			return ItemTags.create(ResourceLocation.fromNamespaceAndPath(RubisSaphirTopaze.modId, nom));
		}
	}

	private static String[] decompose(String p_135833_, char p_135834_) {
		String[] astring = new String[]{"minecraft", p_135833_};
		int i = p_135833_.indexOf(p_135834_);
		if (i >= 0) {
			astring[1] = p_135833_.substring(i + 1);
			if (i >= 1) {
				astring[0] = p_135833_.substring(0, i);
			}
		}

		return astring;
	}
}