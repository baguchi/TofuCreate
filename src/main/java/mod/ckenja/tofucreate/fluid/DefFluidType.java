package mod.ckenja.tofucreate.fluid;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidType;

public class DefFluidType extends FluidType {
    public final ResourceLocation stillTexture;
    public final ResourceLocation flowingTexture;
    public final int color;
    public final int colorBlock;

    public DefFluidType(Properties properties, ResourceLocation stillTexture, ResourceLocation flowingTexture, int color, int colorBlock) {
        super(properties);
        this.stillTexture = stillTexture;
        this.flowingTexture = flowingTexture;
        this.color = color;
        this.colorBlock = colorBlock;
    }
}
