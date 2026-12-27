package ua.lowerinternet.client.model;

import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import ua.lowerinternet.client.state.NeroOffRenderState;

/** Nero Off model generated from the supplied Blockbench model and its per-face UVs. */
public final class NeroOffModel extends EntityModel<NeroOffRenderState> {
    private static final float TEX_WIDTH = 128.0F;
    private static final float TEX_HEIGHT = 128.0F;

    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart tail;

    public NeroOffModel() {
        this(buildRoot());
    }

    private NeroOffModel(ModelPart root) {
        super(root);
        this.head = root.getChild("Head");
        this.rightArm = root.getChild("RightArm");
        this.leftArm = root.getChild("LeftArm");
        this.rightLeg = root.getChild("RightLeg");
        this.leftLeg = root.getChild("LeftLeg");
        this.tail = root.getChild("Body").getChild("Tail");
    }

    private static ModelPart buildRoot() {
        Map<String, ModelPart> children = new LinkedHashMap<>();
        children.put("Head", createHead());
        children.put("Body", createBody());
        children.put("RightArm", createRightArm());
        children.put("LeftArm", createLeftArm());
        children.put("RightLeg", createRightLeg());
        children.put("LeftLeg", createLeftLeg());
        return new ModelPart(List.of(), children);
    }

    private static ModelPart createElement(
            float[] from, float[] to, float[] origin, float[] groupOrigin,
            float[] rotation, float[][] faceUvs
    ) {
        float x = from[0] - origin[0];
        float y = origin[1] - to[1];
        float z = from[2] - origin[2];
        float width = to[0] - from[0];
        float height = to[1] - from[1];
        float depth = to[2] - from[2];

        Direction[] directions = {
                Direction.NORTH, Direction.SOUTH, Direction.EAST,
                Direction.WEST, Direction.UP, Direction.DOWN
        };
        List<ModelPart.Cube> cubes = new ArrayList<>(6);
        for (int i = 0; i < directions.length; i++) {
            float u = faceUvs[i][0] * 0.5F;
            float v = faceUvs[i][1] * 0.5F;
            float texU;
            float texV;
            switch (directions[i]) {
                case NORTH -> { texU = u - depth; texV = v - depth; }
                case SOUTH -> { texU = u - width - 2.0F * depth; texV = v - depth; }
                case EAST -> { texU = u - depth - width; texV = v - depth; }
                case WEST -> { texU = u; texV = v - depth; }
                case UP -> { texU = u - depth; texV = v; }
                case DOWN -> { texU = u - depth - width; texV = v - depth - height; }
                default -> throw new IllegalStateException("Unexpected face");
            }
            cubes.add(new ModelPart.Cube(
                    Math.round(texU), Math.round(texV),
                    x, y, z, width, height, depth,
                    0.0F, 0.0F, 0.0F, false,
                    TEX_WIDTH, TEX_HEIGHT, EnumSet.of(directions[i])
            ));
        }

        ModelPart part = new ModelPart(cubes, Map.of());
        part.setPos(
                origin[0] - groupOrigin[0],
                groupOrigin[1] - origin[1],
                origin[2] - groupOrigin[2]
        );
        part.setRotation(
                -rotation[0] * Mth.DEG_TO_RAD,
                 rotation[1] * Mth.DEG_TO_RAD,
                -rotation[2] * Mth.DEG_TO_RAD
        );
        return part;
    }

    private static ModelPart createHead() {
        Map<String, ModelPart> parts0 = new LinkedHashMap<>();
        parts0.put("head_0", createElement(
                new float[]{-4F, 24F, -4F}, new float[]{4F, 32F, 4F},
                new float[]{0F, 28F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{0F, 0F, 16F, 16F}, {16F, 0F, 32F, 16F}, {32F, 0F, 48F, 16F}, {48F, 0F, 64F, 16F}, {64F, 0F, 80F, 16F}, {80F, 0F, 96F, 16F}}
        ));
        parts0.put("muzzle_1", createElement(
                new float[]{-2F, 24F, -7F}, new float[]{2F, 27F, -4F},
                new float[]{0F, 25.5F, -5.5F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{96F, 0F, 104F, 6F}, {104F, 0F, 112F, 6F}, {112F, 0F, 118F, 6F}, {118F, 0F, 124F, 6F}, {124F, 0F, 132F, 6F}, {132F, 0F, 140F, 6F}}
        ));
        parts0.put("snout_2", createElement(
                new float[]{-1.5F, 24.5F, -9F}, new float[]{1.5F, 26.5F, -7F},
                new float[]{0F, 25.5F, -8F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{140F, 0F, 146F, 4F}, {146F, 0F, 152F, 4F}, {152F, 0F, 156F, 4F}, {156F, 0F, 160F, 4F}, {160F, 0F, 166F, 4F}, {166F, 0F, 172F, 4F}}
        ));
        parts0.put("nose_3", createElement(
                new float[]{-1F, 25.5F, -9.5F}, new float[]{1F, 27F, -8.5F},
                new float[]{0F, 26.25F, -9F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{172F, 0F, 176F, 3F}, {176F, 0F, 180F, 3F}, {180F, 0F, 182F, 3F}, {182F, 0F, 184F, 3F}, {184F, 0F, 188F, 2F}, {188F, 0F, 192F, 2F}}
        ));
        parts0.put("ear_4", createElement(
                new float[]{1F, 31.5F, -1F}, new float[]{5F, 36F, 1F},
                new float[]{2.5F, 32F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -18F},
                new float[][]{{192F, 0F, 200F, 9F}, {200F, 0F, 208F, 9F}, {208F, 0F, 212F, 9F}, {212F, 0F, 216F, 9F}, {216F, 0F, 224F, 4F}, {224F, 0F, 232F, 4F}}
        ));
        parts0.put("ear_mid_5", createElement(
                new float[]{2F, 36F, -0.75F}, new float[]{4.5F, 38F, 0.75F},
                new float[]{2.5F, 32F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -18F},
                new float[][]{{232F, 0F, 237F, 4F}, {237F, 0F, 242F, 4F}, {242F, 0F, 245F, 4F}, {245F, 0F, 248F, 4F}, {248F, 0F, 253F, 3F}, {0F, 16F, 5F, 19F}}
        ));
        parts0.put("ear_tip_6", createElement(
                new float[]{2.75F, 38F, -0.5F}, new float[]{3.75F, 39.5F, 0.5F},
                new float[]{2.5F, 32F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -18F},
                new float[][]{{5F, 16F, 7F, 19F}, {7F, 16F, 9F, 19F}, {9F, 16F, 11F, 19F}, {11F, 16F, 13F, 19F}, {13F, 16F, 15F, 18F}, {15F, 16F, 17F, 18F}}
        ));
        parts0.put("cheek_7", createElement(
                new float[]{3.5F, 24.5F, -2F}, new float[]{6F, 26F, 0F},
                new float[]{4F, 24.5F, -1F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -25F},
                new float[][]{{17F, 16F, 22F, 19F}, {22F, 16F, 27F, 19F}, {27F, 16F, 31F, 19F}, {31F, 16F, 35F, 19F}, {35F, 16F, 40F, 20F}, {40F, 16F, 45F, 20F}}
        ));
        parts0.put("cheek_8", createElement(
                new float[]{3.5F, 26F, -2F}, new float[]{6F, 27.5F, 0F},
                new float[]{4F, 26F, -1F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 15F},
                new float[][]{{45F, 16F, 50F, 19F}, {50F, 16F, 55F, 19F}, {55F, 16F, 59F, 19F}, {59F, 16F, 63F, 19F}, {63F, 16F, 68F, 20F}, {68F, 16F, 73F, 20F}}
        ));
        parts0.put("ear_9", createElement(
                new float[]{-5F, 31.5F, -1F}, new float[]{-1F, 36F, 1F},
                new float[]{-2.5F, 32F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 18F},
                new float[][]{{73F, 16F, 81F, 25F}, {81F, 16F, 89F, 25F}, {89F, 16F, 93F, 25F}, {93F, 16F, 97F, 25F}, {97F, 16F, 105F, 20F}, {105F, 16F, 113F, 20F}}
        ));
        parts0.put("ear_mid_10", createElement(
                new float[]{-4.5F, 36F, -0.75F}, new float[]{-2F, 38F, 0.75F},
                new float[]{-2.5F, 32F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 18F},
                new float[][]{{113F, 16F, 118F, 20F}, {118F, 16F, 123F, 20F}, {123F, 16F, 126F, 20F}, {126F, 16F, 129F, 20F}, {129F, 16F, 134F, 19F}, {134F, 16F, 139F, 19F}}
        ));
        parts0.put("ear_tip_11", createElement(
                new float[]{-3.75F, 38F, -0.5F}, new float[]{-2.75F, 39.5F, 0.5F},
                new float[]{-2.5F, 32F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 18F},
                new float[][]{{139F, 16F, 141F, 19F}, {141F, 16F, 143F, 19F}, {143F, 16F, 145F, 19F}, {145F, 16F, 147F, 19F}, {147F, 16F, 149F, 18F}, {149F, 16F, 151F, 18F}}
        ));
        parts0.put("cheek_12", createElement(
                new float[]{-6F, 24.5F, -2F}, new float[]{-3.5F, 26F, 0F},
                new float[]{-4F, 24.5F, -1F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 25F},
                new float[][]{{151F, 16F, 156F, 19F}, {156F, 16F, 161F, 19F}, {161F, 16F, 165F, 19F}, {165F, 16F, 169F, 19F}, {169F, 16F, 174F, 20F}, {174F, 16F, 179F, 20F}}
        ));
        parts0.put("cheek_13", createElement(
                new float[]{-6F, 26F, -2F}, new float[]{-3.5F, 27.5F, 0F},
                new float[]{-4F, 26F, -1F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -15F},
                new float[][]{{179F, 16F, 184F, 19F}, {184F, 16F, 189F, 19F}, {189F, 16F, 193F, 19F}, {193F, 16F, 197F, 19F}, {197F, 16F, 202F, 20F}, {202F, 16F, 207F, 20F}}
        ));
        parts0.put("hair_top_14", createElement(
                new float[]{-3F, 31.5F, -4.5F}, new float[]{4.5F, 33.5F, 4.5F},
                new float[]{0.75F, 32.5F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{207F, 16F, 222F, 20F}, {222F, 16F, 237F, 20F}, {237F, 16F, 255F, 20F}, {0F, 25F, 18F, 29F}, {18F, 25F, 33F, 43F}, {33F, 25F, 48F, 43F}}
        ));
        parts0.put("hair_back_15", createElement(
                new float[]{-3F, 27F, 3.5F}, new float[]{4.5F, 32F, 4.8F},
                new float[]{0.75F, 29.5F, 4.15F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{48F, 25F, 63F, 35F}, {63F, 25F, 78F, 35F}, {78F, 25F, 81F, 35F}, {81F, 25F, 84F, 35F}, {84F, 25F, 99F, 28F}, {99F, 25F, 114F, 28F}}
        ));
        parts0.put("hair_side_16", createElement(
                new float[]{3.6F, 26F, -4.3F}, new float[]{5F, 32F, 3F},
                new float[]{4.3F, 29F, -0.6499999999999999F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{114F, 25F, 117F, 37F}, {117F, 25F, 120F, 37F}, {120F, 25F, 135F, 37F}, {135F, 25F, 150F, 37F}, {150F, 25F, 153F, 40F}, {153F, 25F, 156F, 40F}}
        ));
        parts0.put("bang1_17", createElement(
                new float[]{1.5F, 28.5F, -5F}, new float[]{5F, 32.5F, -4F},
                new float[]{3F, 32F, -4.5F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -12F},
                new float[][]{{156F, 25F, 163F, 33F}, {163F, 25F, 170F, 33F}, {170F, 25F, 172F, 33F}, {172F, 25F, 174F, 33F}, {174F, 25F, 181F, 27F}, {181F, 25F, 188F, 27F}}
        ));
        parts0.put("bang2_18", createElement(
                new float[]{-1F, 30F, -5.2F}, new float[]{2.5F, 33F, -4.2F},
                new float[]{1F, 32F, -4.5F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -30F},
                new float[][]{{188F, 25F, 195F, 31F}, {195F, 25F, 202F, 31F}, {202F, 25F, 204F, 31F}, {204F, 25F, 206F, 31F}, {206F, 25F, 213F, 27F}, {213F, 25F, 220F, 27F}}
        ));
        parts0.put("bang3_19", createElement(
                new float[]{3.5F, 25.5F, -4.8F}, new float[]{5.2F, 29.5F, -3.8F},
                new float[]{4F, 29F, -4F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 18F},
                new float[][]{{220F, 25F, 223F, 33F}, {223F, 25F, 226F, 33F}, {226F, 25F, 228F, 33F}, {228F, 25F, 230F, 33F}, {230F, 25F, 233F, 27F}, {233F, 25F, 236F, 27F}}
        ));
        parts0.put("lock_20", createElement(
                new float[]{4.2F, 24F, -2F}, new float[]{5.8F, 27.5F, 0F},
                new float[]{5F, 27F, -1F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 25F},
                new float[][]{{236F, 25F, 239F, 32F}, {239F, 25F, 242F, 32F}, {242F, 25F, 246F, 32F}, {246F, 25F, 250F, 32F}, {250F, 25F, 253F, 29F}, {253F, 25F, 256F, 29F}}
        ));
        parts0.put("tuft1_21", createElement(
                new float[]{0F, 33F, -3F}, new float[]{3F, 35F, -1F},
                new float[]{1.5F, 33F, -2F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 30F},
                new float[][]{{0F, 43F, 6F, 47F}, {6F, 43F, 12F, 47F}, {12F, 43F, 16F, 47F}, {16F, 43F, 20F, 47F}, {20F, 43F, 26F, 47F}, {26F, 43F, 32F, 47F}}
        ));
        parts0.put("tuft2_22", createElement(
                new float[]{1F, 32.5F, 1F}, new float[]{4.5F, 34.5F, 3F},
                new float[]{3F, 33F, 2F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, -20F},
                new float[][]{{32F, 43F, 39F, 47F}, {39F, 43F, 46F, 47F}, {46F, 43F, 50F, 47F}, {50F, 43F, 54F, 47F}, {54F, 43F, 61F, 47F}, {61F, 43F, 68F, 47F}}
        ));
        ModelPart group = new ModelPart(List.of(), parts0);
        group.setPos(0F, -24F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createBody() {
        Map<String, ModelPart> parts1 = new LinkedHashMap<>();
        parts1.put("torso_0", createElement(
                new float[]{-4F, 12F, -2F}, new float[]{4F, 24F, 2F},
                new float[]{0F, 18F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{68F, 43F, 84F, 67F}, {84F, 43F, 100F, 67F}, {100F, 43F, 108F, 67F}, {108F, 43F, 116F, 67F}, {116F, 43F, 132F, 51F}, {132F, 43F, 148F, 51F}}
        ));
        parts1.put("hood_1", createElement(
                new float[]{-3.5F, 20.5F, 2F}, new float[]{3.5F, 25F, 4.5F},
                new float[]{0F, 22.75F, 3.25F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{148F, 43F, 162F, 52F}, {162F, 43F, 176F, 52F}, {176F, 43F, 181F, 52F}, {181F, 43F, 186F, 52F}, {186F, 43F, 200F, 48F}, {200F, 43F, 214F, 48F}}
        ));
        parts1.put("collar_2", createElement(
                new float[]{-3.5F, 23F, -2.5F}, new float[]{3.5F, 24.5F, 2.5F},
                new float[]{0F, 23.75F, 0F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{214F, 43F, 228F, 46F}, {228F, 43F, 242F, 46F}, {242F, 43F, 252F, 46F}, {0F, 67F, 10F, 70F}, {10F, 67F, 24F, 77F}, {24F, 67F, 38F, 77F}}
        ));
        parts1.put("zip_pull_3", createElement(
                new float[]{-0.5F, 20.5F, -3F}, new float[]{0.5F, 23.5F, -2.4F},
                new float[]{0F, 22F, -2.7F}, new float[]{0F, 24F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{38F, 67F, 40F, 73F}, {40F, 67F, 42F, 73F}, {42F, 67F, 43F, 73F}, {43F, 67F, 44F, 73F}, {44F, 67F, 46F, 68F}, {46F, 67F, 48F, 68F}}
        ));
        parts1.put("Tail", createTail());
        ModelPart group = new ModelPart(List.of(), parts1);
        group.setPos(0F, -24F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createRightArm() {
        Map<String, ModelPart> parts3 = new LinkedHashMap<>();
        parts3.put("sleeve_0", createElement(
                new float[]{4F, 15F, -2F}, new float[]{7.5F, 24F, 2F},
                new float[]{5.75F, 19.5F, 0F}, new float[]{5F, 22F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{48F, 67F, 55F, 85F}, {55F, 67F, 62F, 85F}, {62F, 67F, 70F, 85F}, {70F, 67F, 78F, 85F}, {78F, 67F, 85F, 75F}, {85F, 67F, 92F, 75F}}
        ));
        parts3.put("cuff_1", createElement(
                new float[]{4.2F, 14F, -1.8F}, new float[]{7.3F, 15F, 1.8F},
                new float[]{5.75F, 14.5F, 0F}, new float[]{5F, 22F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{92F, 67F, 98F, 69F}, {98F, 67F, 104F, 69F}, {104F, 67F, 111F, 69F}, {111F, 67F, 118F, 69F}, {118F, 67F, 124F, 74F}, {124F, 67F, 130F, 74F}}
        ));
        parts3.put("hand_2", createElement(
                new float[]{4.3F, 11.5F, -1.5F}, new float[]{7.2F, 14F, 1.5F},
                new float[]{5.75F, 12.75F, 0F}, new float[]{5F, 22F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{130F, 67F, 136F, 72F}, {136F, 67F, 142F, 72F}, {142F, 67F, 148F, 72F}, {148F, 67F, 154F, 72F}, {154F, 67F, 160F, 73F}, {160F, 67F, 166F, 73F}}
        ));
        ModelPart group = new ModelPart(List.of(), parts3);
        group.setPos(5F, -22F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createLeftArm() {
        Map<String, ModelPart> parts4 = new LinkedHashMap<>();
        parts4.put("sleeve_0", createElement(
                new float[]{-7.5F, 15F, -2F}, new float[]{-4F, 24F, 2F},
                new float[]{-5.75F, 19.5F, 0F}, new float[]{-5F, 22F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{166F, 67F, 173F, 85F}, {173F, 67F, 180F, 85F}, {180F, 67F, 188F, 85F}, {188F, 67F, 196F, 85F}, {196F, 67F, 203F, 75F}, {203F, 67F, 210F, 75F}}
        ));
        parts4.put("cuff_1", createElement(
                new float[]{-7.3F, 14F, -1.8F}, new float[]{-4.2F, 15F, 1.8F},
                new float[]{-5.75F, 14.5F, 0F}, new float[]{-5F, 22F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{210F, 67F, 216F, 69F}, {216F, 67F, 222F, 69F}, {222F, 67F, 229F, 69F}, {229F, 67F, 236F, 69F}, {236F, 67F, 242F, 74F}, {242F, 67F, 248F, 74F}}
        ));
        parts4.put("hand_2", createElement(
                new float[]{-7.2F, 11.5F, -1.5F}, new float[]{-4.3F, 14F, 1.5F},
                new float[]{-5.75F, 12.75F, 0F}, new float[]{-5F, 22F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{248F, 67F, 254F, 72F}, {0F, 85F, 6F, 90F}, {6F, 85F, 12F, 90F}, {12F, 85F, 18F, 90F}, {18F, 85F, 24F, 91F}, {24F, 85F, 30F, 91F}}
        ));
        ModelPart group = new ModelPart(List.of(), parts4);
        group.setPos(-5F, -22F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createRightLeg() {
        Map<String, ModelPart> parts5 = new LinkedHashMap<>();
        parts5.put("pants_0", createElement(
                new float[]{0F, 2F, -2F}, new float[]{4F, 12F, 2F},
                new float[]{2F, 7F, 0F}, new float[]{1.9F, 12F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{30F, 85F, 38F, 105F}, {38F, 85F, 46F, 105F}, {46F, 85F, 54F, 105F}, {54F, 85F, 62F, 105F}, {62F, 85F, 70F, 93F}, {70F, 85F, 78F, 93F}}
        ));
        parts5.put("paw_1", createElement(
                new float[]{0F, 0F, -3.5F}, new float[]{4F, 2F, 2F},
                new float[]{2F, 1F, -0.75F}, new float[]{1.9F, 12F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{78F, 85F, 86F, 89F}, {86F, 85F, 94F, 89F}, {94F, 85F, 105F, 89F}, {105F, 85F, 116F, 89F}, {116F, 85F, 124F, 96F}, {124F, 85F, 132F, 96F}}
        ));
        ModelPart group = new ModelPart(List.of(), parts5);
        group.setPos(1.9F, -12F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createLeftLeg() {
        Map<String, ModelPart> parts6 = new LinkedHashMap<>();
        parts6.put("pants_0", createElement(
                new float[]{-4F, 2F, -2F}, new float[]{0F, 12F, 2F},
                new float[]{-2F, 7F, 0F}, new float[]{-1.9F, 12F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{132F, 85F, 140F, 105F}, {140F, 85F, 148F, 105F}, {148F, 85F, 156F, 105F}, {156F, 85F, 164F, 105F}, {164F, 85F, 172F, 93F}, {172F, 85F, 180F, 93F}}
        ));
        parts6.put("paw_1", createElement(
                new float[]{-4F, 0F, -3.5F}, new float[]{0F, 2F, 2F},
                new float[]{-2F, 1F, -0.75F}, new float[]{-1.9F, 12F, 0F},
                new float[]{0F, 0F, 0F},
                new float[][]{{180F, 85F, 188F, 89F}, {188F, 85F, 196F, 89F}, {196F, 85F, 207F, 89F}, {207F, 85F, 218F, 89F}, {218F, 85F, 226F, 96F}, {226F, 85F, 234F, 96F}}
        ));
        ModelPart group = new ModelPart(List.of(), parts6);
        group.setPos(-1.9F, -12F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createTail() {
        Map<String, ModelPart> parts2 = new LinkedHashMap<>();
        parts2.put("tail1_0", createElement(
                new float[]{-1.5F, 11F, 2F}, new float[]{1.5F, 14F, 6F},
                new float[]{0F, 12.5F, 4F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{234F, 85F, 240F, 91F}, {240F, 85F, 246F, 91F}, {246F, 85F, 254F, 91F}, {0F, 105F, 8F, 111F}, {8F, 105F, 14F, 113F}, {14F, 105F, 20F, 113F}}
        ));
        parts2.put("tail2_1", createElement(
                new float[]{-6F, 10F, 4F}, new float[]{-0.5F, 15F, 9F},
                new float[]{-3.25F, 12.5F, 6.5F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{20F, 105F, 31F, 115F}, {31F, 105F, 42F, 115F}, {42F, 105F, 52F, 115F}, {52F, 105F, 62F, 115F}, {62F, 105F, 73F, 115F}, {73F, 105F, 84F, 115F}}
        ));
        parts2.put("tail3_2", createElement(
                new float[]{-10.5F, 11.5F, 4.5F}, new float[]{-4F, 18F, 11F},
                new float[]{-7.25F, 14.75F, 7.75F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{84F, 105F, 97F, 118F}, {97F, 105F, 110F, 118F}, {110F, 105F, 123F, 118F}, {123F, 105F, 136F, 118F}, {136F, 105F, 149F, 118F}, {149F, 105F, 162F, 118F}}
        ));
        parts2.put("tail4_3", createElement(
                new float[]{-12F, 16.5F, 5F}, new float[]{-6F, 22F, 10.5F},
                new float[]{-9F, 19.25F, 7.75F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{162F, 105F, 174F, 116F}, {174F, 105F, 186F, 116F}, {186F, 105F, 197F, 116F}, {197F, 105F, 208F, 116F}, {208F, 105F, 220F, 116F}, {220F, 105F, 232F, 116F}}
        ));
        parts2.put("tail5_4", createElement(
                new float[]{-11F, 21F, 5.5F}, new float[]{-6.5F, 25F, 9.5F},
                new float[]{-8.75F, 23F, 7.5F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{232F, 105F, 241F, 113F}, {241F, 105F, 250F, 113F}, {0F, 118F, 8F, 126F}, {8F, 118F, 16F, 126F}, {16F, 118F, 25F, 126F}, {25F, 118F, 34F, 126F}}
        ));
        parts2.put("tail6_5", createElement(
                new float[]{-12.5F, 24F, 6F}, new float[]{-9F, 26.5F, 8.5F},
                new float[]{-10.75F, 25.25F, 7.25F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{34F, 118F, 41F, 123F}, {41F, 118F, 48F, 123F}, {48F, 118F, 53F, 123F}, {53F, 118F, 58F, 123F}, {58F, 118F, 65F, 123F}, {65F, 118F, 72F, 123F}}
        ));
        parts2.put("tail7_6", createElement(
                new float[]{-14F, 25.5F, 6.5F}, new float[]{-12F, 27F, 8F},
                new float[]{-13F, 26.25F, 7.25F}, new float[]{0F, 13F, 2F},
                new float[]{0F, 0F, 0F},
                new float[][]{{72F, 118F, 76F, 121F}, {76F, 118F, 80F, 121F}, {80F, 118F, 83F, 121F}, {83F, 118F, 86F, 121F}, {86F, 118F, 90F, 121F}, {90F, 118F, 94F, 121F}}
        ));
        ModelPart group = new ModelPart(List.of(), parts2);
        group.setPos(0F, -13F, 2F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    @Override
    public void setupAnim(NeroOffRenderState state) {
        super.setupAnim(state);
        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;

        float amount = state.walkAnimationSpeed;
        float position = state.walkAnimationPos;
        this.rightLeg.xRot = Mth.cos(position * 0.6662F) * 0.9F * amount;
        this.leftLeg.xRot = Mth.cos(position * 0.6662F + Mth.PI) * 0.9F * amount;
        this.rightArm.xRot = Mth.cos(position * 0.6662F + Mth.PI) * 0.45F * amount;
        this.leftArm.xRot = Mth.cos(position * 0.6662F) * 0.45F * amount;
        this.tail.yRot = Mth.sin(state.ageInTicks * 0.08F) * 0.08F;
    }
}
