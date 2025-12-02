package btw.community.sockthing.armorstand.item;

import net.minecraft.src.Item;

public class ASAItems {
    public static Item armorStand;

    public static final int ARMOR_STAND_ID = 3000; //temp ID

    public static void initItems(){
        armorStand = new ArmorStandItem(ARMOR_STAND_ID - 256, "armor_stand");
    }
}
