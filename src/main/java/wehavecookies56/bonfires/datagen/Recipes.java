package wehavecookies56.bonfires.datagen;

import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import wehavecookies56.bonfires.Bonfires;
import wehavecookies56.bonfires.setup.BlockSetup;
import wehavecookies56.bonfires.setup.ItemSetup;

import java.util.function.Consumer;

public class Recipes extends RecipeProvider {

    DataGenerator generator;

    public Recipes(DataGenerator generator) {
        super(generator.getPackOutput());
        this.generator = generator;
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> recipeConsumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BlockSetup.ash_bone_pile.get())
                .pattern("   ")
                .pattern("AAA")
                .pattern("BBB")
                .define('A', Tags.Items.BONES)
                .define('B', Tags.Items.GRAVEL)
                .group(Bonfires.modid)
                .unlockedBy("has_bone", InventoryChangeTrigger.TriggerInstance.hasItems(Items.BONE))
                .save(recipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ItemSetup.coiled_sword.get())
                .pattern("CAC")
                .pattern("CAC")
                .pattern("CBC")
                .define('A', Items.IRON_SWORD)
                .define('B', Ingredient.of(Items.LAVA_BUCKET,Items.MAGMA_BLOCK, Items.BLAZE_ROD))
                .define('C', Items.RAW_COPPER)
                .group(Bonfires.modid)
                .unlockedBy("has_iron_sword", InventoryChangeTrigger.TriggerInstance.hasItems(Items.IRON_SWORD))
                .save(recipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS, ItemSetup.homeward_bone.get())
                .requires(Ingredient.of(Items.LAVA_BUCKET,Items.MAGMA_BLOCK, Items.BLAZE_ROD))
                .requires(Tags.Items.ENDER_PEARLS)
                .requires(Tags.Items.BONES)
                .group(Bonfires.modid)
                .unlockedBy("has_ender_pearl", has(Tags.Items.ENDER_PEARLS))
                .save(recipeConsumer);
    }
}