package btw.community.sockthing.armorstand.entity;

import btw.community.sockthing.armorstand.renderer.ArmorStandRenderer;
import net.minecraft.src.EntityList;
import net.minecraft.src.RenderManager;

public class ASAEntities {

    public static void initEntities() {
        EntityList.addMapping(ArmorStandEntity.class, "ASAArmorStand", 300);
        RenderManager.addEntityRenderer(ArmorStandEntity.class, new ArmorStandRenderer());
    }
}
