package btw.community.sockthing.armorstand.renderer;

import net.minecraft.src.Entity;
import net.minecraft.src.ModelBiped;
import net.minecraft.src.RenderLiving;
import net.minecraft.src.ResourceLocation;

public class ArmorStandRenderer extends RenderLiving {

    private final ResourceLocation ARMOR_STAND_TEXTURE = new ResourceLocation("armorstand", "textures/entity/armorstand/wood.png");

    public ArmorStandRenderer() {
        super(new ModelBiped(), 0.5F);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return ARMOR_STAND_TEXTURE;
    }

}
