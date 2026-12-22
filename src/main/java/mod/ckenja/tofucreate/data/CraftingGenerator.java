package mod.ckenja.tofucreate.data;

import baguchan.tofucraft.registry.TofuItems;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipeBuilder;
import com.simibubi.create.foundation.data.recipe.CreateRecipeProvider;
import mod.ckenja.tofucreate.TofuCreate;
import mod.ckenja.tofucreate.register.ModAllItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;

import java.util.concurrent.CompletableFuture;
import java.util.function.UnaryOperator;

public class CraftingGenerator extends CreateRecipeProvider {

    CreateRecipeProvider.GeneratedRecipe

            PRECISION_MECHANISM = create("tofu_precision_mechanism", b -> b.require(ModAllItems.TOFU_METAL_PLATE.get())
            .transitionTo(ModAllItems.INCOMPLETE_TOFU_PRECISION_MECHANISM.get())
            .addOutput(ModAllItems.TOFU_PRECISION_MECHANISM.get(), 120)
            .addOutput(ModAllItems.TOFU_METAL_PLATE.get(), 8)
            .addOutput(TofuItems.TOFU_GEM_DUST.get(), 2)
            .loops(2)
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(TofuItems.TOFUGEM.get()))
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(TofuItems.TOFU_GEM_DUST.get()))
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(ModAllItems.TF_COMPACT_CIRCUIT.get())));

    CreateRecipeProvider.GeneratedRecipe

            TF_COMPACT_CIRCUIT = create("tf_compact_circuit", b -> b.require(TofuItems.TOFUISHI.get())
            .transitionTo(ModAllItems.INCOMPLETE_TF_COMPACT_CIRCUIT.get())
            .addOutput(ModAllItems.TF_COMPACT_CIRCUIT.get(), 120)
            .addOutput(TofuItems.TOFUISHI.get(), 5)
            .addOutput(TofuItems.TOFU_GEM_DUST.get(), 5)
            .loops(2)
            .addStep(PressingRecipe::new, rb -> rb)
            .addStep(DeployerApplicationRecipe::new, rb -> rb.require(TofuItems.TOFU_GEM_DUST.get())));


    public CraftingGenerator(PackOutput p_248933_, CompletableFuture<HolderLookup.Provider> p_323846_) {
        super(p_248933_, p_323846_);
    }


    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        super.buildRecipes(consumer);
    }

    protected GeneratedRecipe create(String name, UnaryOperator<SequencedAssemblyRecipeBuilder> transform) {
        GeneratedRecipe generatedRecipe =
                c -> transform.apply(new SequencedAssemblyRecipeBuilder(TofuCreate.prefix(name)))
                        .build(c);
        all.add(generatedRecipe);
        return generatedRecipe;
    }

}