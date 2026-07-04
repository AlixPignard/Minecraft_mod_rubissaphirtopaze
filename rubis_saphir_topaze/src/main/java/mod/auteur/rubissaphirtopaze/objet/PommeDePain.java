package mod.auteur.rubissaphirtopaze.objet;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;

import org.jetbrains.annotations.Nullable;


public class PommeDePain extends Item {
	private int tempsDeBrulement = 0;

	public PommeDePain(Properties propriete, int tempsDeBrulement) {
		super(propriete);
		this.tempsDeBrulement = tempsDeBrulement;
	}

	@Override
	public int getBurnTime(ItemStack nombreDObjetParCompartiment, @Nullable RecipeType<?> typeDeRecette) {
		return this.tempsDeBrulement;
	}
}
