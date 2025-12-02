package btw.community.sockthing.armorstand.item;

import btw.community.sockthing.armorstand.entity.ArmorStandEntity;
import net.minecraft.src.*;

public class ArmorStandItem extends Item {

    public ArmorStandItem(int itemID, String name) {
        super(itemID);
        setUnlocalizedName(name);
        setTextureName("armorstand:" + name);
    }

    public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int i, int j, int k, int iFacing, float fClickX, float fClickY, float fClickZ) {
        int iTargetBlockID = world.getBlockId(i, j, k);
        if (Block.blocksList[iTargetBlockID].hasLargeCenterHardPointToFacing(world, i,j,k, 1)) {
            ArmorStandEntity armorStand = new ArmorStandEntity(world);

            if (!world.isRemote) {
                armorStand.setPosition(i + 0.5F, j + 1F,  k + 0.5F);
                world.spawnEntityInWorld(armorStand);
            }

            --itemStack.stackSize;
            return true;
        }

        return false;
    }
}
