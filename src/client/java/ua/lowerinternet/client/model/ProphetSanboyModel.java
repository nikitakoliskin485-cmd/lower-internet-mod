package ua.lowerinternet.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import ua.lowerinternet.client.state.ProphetSanboyRenderState;

public final class ProphetSanboyModel extends EntityModel<ProphetSanboyRenderState> {
    private static final float HEIGHT_SCALE = 1.13F;
    private static final float MODEL_GROUND_Y = 24.0F;

    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public ProphetSanboyModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        addCube(root, "body", 0, 12, 0, -9, -17, -5, 18, 17, 10, 0, 0);

        PartDefinition head = addCube(root, "head", 0, -5, -1, -5, -10, -5, 10, 10, 9, 56, 0);
        addCube(head, "hair_top", 0, 0, 0, -6, -12, -5, 12, 3, 10, 0, 27);
        addCube(head, "hair_back", 0, 0, 0, -7, -10, 4, 14, 16, 3, 44, 27);
        addCube(head, "hair_left", 0, 0, 0, 5, -10, -2, 2, 13, 6, 78, 27);
        addCube(head, "hair_right", 0, 0, 0, -7, -10, -2, 2, 13, 6, 94, 27);

        addCube(root, "right_arm", -9, -2, 0, -6, -2, -3, 6, 22, 7, 0, 46);
        addCube(root, "left_arm", 9, -2, 0, 0, -2, -3, 6, 22, 7, 26, 46);
        addCube(root, "right_leg", -4, 12, 0, -4, 0, -3, 7, 12, 7, 52, 46);
        addCube(root, "left_leg", 4, 12, 0, -3, 0, -3, 7, 12, 7, 80, 46);

        return LayerDefinition.create(mesh, 128, 128);
    }

    private static PartDefinition addCube(
            PartDefinition parent,
            String name,
            float pivotX, float pivotY, float pivotZ,
            float localX, float localY, float localZ,
            float width, float height, float depth,
            int textureU, int textureV
    ) {
        CubeListBuilder cube = CubeListBuilder.create()
                .texOffs(textureU, textureV)
                .addBox(localX, localY * HEIGHT_SCALE, localZ,
                        width, height * HEIGHT_SCALE, depth);
        return parent.addOrReplaceChild(
                name,
                cube,
                PartPose.offset(pivotX, scaleYFromGround(pivotY), pivotZ)
        );
    }

    private static float scaleYFromGround(float y) {
        // Model coordinates use Y=24 as the floor. Scale around the feet,
        // not around the head/root origin, so every body part remains attached
        // and the legs still end exactly at the ground plane.
        return MODEL_GROUND_Y + (y - MODEL_GROUND_Y) * HEIGHT_SCALE;
    }

    @Override
    public void setupAnim(ProphetSanboyRenderState state) {
        super.setupAnim(state);

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        float limbAmount = state.walkAnimationSpeed;
        float limbPosition = state.walkAnimationPos;
        this.rightLeg.xRot = Mth.cos(limbPosition * 0.6662F) * 1.15F * limbAmount;
        this.leftLeg.xRot = Mth.cos(limbPosition * 0.6662F + Mth.PI) * 1.15F * limbAmount;
        this.rightArm.xRot = Mth.cos(limbPosition * 0.6662F + Mth.PI) * 0.65F * limbAmount;
        this.leftArm.xRot = Mth.cos(limbPosition * 0.6662F) * 0.65F * limbAmount;
    }
}
