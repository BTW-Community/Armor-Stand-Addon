// Made with Blockbench 4.12.3
// Exported for Minecraft version 1.5.2
// Paste this class into your mod and call render() in your Entity Render class
// Note: You may need to adjust the y values of the 'setRotationPoint's

package btw.community.sockthing.armorstand.model;

import btw.community.sockthing.armorstand.entity.ArmorStandEntity;
import net.minecraft.src.Entity;
import net.minecraft.src.ModelBase;
import net.minecraft.src.ModelRenderer;

public class ArmorStandModel extends ModelBase {
    private final ModelRenderer baseplate;
    private final ModelRenderer body;
    private final ModelRenderer head;
    private final ModelRenderer leftArm;
    private final ModelRenderer leftLeg;
    private final ModelRenderer rightArm;
    private final ModelRenderer rightLeg;

    public ArmorStandModel() {
        textureWidth = 64;
        textureHeight = 64;

        baseplate = new ModelRenderer(this);
        baseplate.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.baseplate.setTextureOffset(0, 32).addBox(-6.0F, -1.0F, -6.0F, 12, 1, 12, 0.0F);

        body = new ModelRenderer(this);
        body.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.body.setTextureOffset(0, 26).addBox(-6.0F, 0.0F, -1.5F, 12, 3, 3, 0.0F);
        this.body.setTextureOffset(16, 0).addBox(-3.0F, 3.0F, -1.0F, 2, 7, 2, 0.0F);
        this.body.setTextureOffset(48, 16).addBox(1.0F, 3.0F, -1.0F, 2, 7, 2, 0.0F);
        this.body.setTextureOffset(0, 48).addBox(-4.0F, 10.0F, -1.0F, 8, 2, 2, 0.0F);
        this.baseplate.addChild(body);

        head = new ModelRenderer(this);
        head.setRotationPoint(0.0F, 0.0F, 0.0F);
        this.head.setTextureOffset(0, 0).addBox(-1.0F, -7.0F, -1.0F, 2, 7, 2, 0.0F);
        this.baseplate.addChild(head);

        leftArm = new ModelRenderer(this);
        leftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
        this.leftArm.setTextureOffset(32, 16).addBox(0.0F, -2.0F, -1.0F, 2, 12, 2, 0.0F);
        this.baseplate.addChild(leftArm);

        leftLeg = new ModelRenderer(this);
        leftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
        this.leftLeg.setTextureOffset(40, 16).addBox(-1.0F, 0.0F, -1.0F, 2, 11, 2, 0.0F);
        this.baseplate.addChild(leftLeg);

        rightArm = new ModelRenderer(this);
        rightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
        this.rightArm.setTextureOffset(24, 0).addBox(-2.0F, -2.0F, -1.0F, 2, 12, 2, 0.0F);
        this.baseplate.addChild(rightArm);

        rightLeg = new ModelRenderer(this);
        rightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
        this.rightLeg.setTextureOffset(8, 0).addBox(-1.0F, 0.0F, -1.0F, 2, 11, 2, 0.0F);
        this.baseplate.addChild(rightLeg);
    }

    /**
     * Sets the models various rotation angles then renders the model.
     */
    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);

        baseplate.render(f5);
        body.render(f5);
        head.render(f5);
        leftLeg.render(f5);
        rightLeg.render(f5);
        leftArm.render(f5);
        rightArm.render(f5);
    }

    /**
     * Sets the model's various rotation angles. For bipeds, f and f1 are used for animating the movement of arms
     * and legs, where f represents the time(so that arms and legs swing back and forth) and f1 represents how
     * "far" arms and legs can swing at most.
     */
    @Override
    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity) {
        ArmorStandEntity armorStand = (ArmorStandEntity) entity;
//
//        this.baseplate.isHidden = armorStand.shouldHideBasePlate();
//        this.leftArm.isHidden = !armorStand.shouldShowArms();
//        this.rightArm.isHidden = !armorStand.shouldShowArms();
    }
}