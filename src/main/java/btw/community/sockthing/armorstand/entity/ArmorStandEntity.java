/*
 * Decompiled with CFR 0.2.1 (FabricMC 53fa44c9).
 */
package btw.community.sockthing.armorstand.entity;

import net.minecraft.src.EntityLiving;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.World;

public class ArmorStandEntity
        extends EntityLiving {
    public ArmorStandEntity(World world) {
        super(world);
        this.preventEntitySpawning = true;
        this.setSize(1F, 2F);
        this.yOffset = this.height / 2.0f;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDead;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbttagcompound) {

    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
    }
}

