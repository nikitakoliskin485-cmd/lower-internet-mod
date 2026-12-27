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
                new float[]{-4, 24, -4}, new float[]{4, 32, 4},
                new float[]{0, 28, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{0, 0, 16, 16}, {16, 0, 32, 16}, {32, 0, 48, 16}, {48, 0, 64, 16}, {64, 0, 80, 16}, {80, 0, 96, 16}}
        ));
        parts0.put("muzzle_1", createElement(
                new float[]{-2, 24, -7}, new float[]{2, 27, -4},
                new float[]{0, 25.5, -5.5}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{96, 0, 104, 6}, {104, 0, 112, 6}, {112, 0, 118, 6}, {118, 0, 124, 6}, {124, 0, 132, 6}, {132, 0, 140, 6}}
        ));
        parts0.put("snout_2", createElement(
                new float[]{-1.5, 24.5, -9}, new float[]{1.5, 26.5, -7},
                new float[]{0, 25.5, -8}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{140, 0, 146, 4}, {146, 0, 152, 4}, {152, 0, 156, 4}, {156, 0, 160, 4}, {160, 0, 166, 4}, {166, 0, 172, 4}}
        ));
        parts0.put("nose_3", createElement(
                new float[]{-1, 25.5, -9.5}, new float[]{1, 27, -8.5},
                new float[]{0, 26.25, -9}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{172, 0, 176, 3}, {176, 0, 180, 3}, {180, 0, 182, 3}, {182, 0, 184, 3}, {184, 0, 188, 2}, {188, 0, 192, 2}}
        ));
        parts0.put("ear_4", createElement(
                new float[]{1, 31.5, -1}, new float[]{5, 36, 1},
                new float[]{2.5, 32, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, -18},
                new float[][]{{192, 0, 200, 9}, {200, 0, 208, 9}, {208, 0, 212, 9}, {212, 0, 216, 9}, {216, 0, 224, 4}, {224, 0, 232, 4}}
        ));
        parts0.put("ear_mid_5", createElement(
                new float[]{2, 36, -0.75}, new float[]{4.5, 38, 0.75},
                new float[]{2.5, 32, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, -18},
                new float[][]{{232, 0, 237, 4}, {237, 0, 242, 4}, {242, 0, 245, 4}, {245, 0, 248, 4}, {248, 0, 253, 3}, {0, 16, 5, 19}}
        ));
        parts0.put("ear_tip_6", createElement(
                new float[]{2.75, 38, -0.5}, new float[]{3.75, 39.5, 0.5},
                new float[]{2.5, 32, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, -18},
                new float[][]{{5, 16, 7, 19}, {7, 16, 9, 19}, {9, 16, 11, 19}, {11, 16, 13, 19}, {13, 16, 15, 18}, {15, 16, 17, 18}}
        ));
        parts0.put("cheek_7", createElement(
                new float[]{3.5, 24.5, -2}, new float[]{6, 26, 0},
                new float[]{4, 24.5, -1}, new float[]{0, 24, 0},
                new float[]{0, 0, -25},
                new float[][]{{17, 16, 22, 19}, {22, 16, 27, 19}, {27, 16, 31, 19}, {31, 16, 35, 19}, {35, 16, 40, 20}, {40, 16, 45, 20}}
        ));
        parts0.put("cheek_8", createElement(
                new float[]{3.5, 26, -2}, new float[]{6, 27.5, 0},
                new float[]{4, 26, -1}, new float[]{0, 24, 0},
                new float[]{0, 0, 15},
                new float[][]{{45, 16, 50, 19}, {50, 16, 55, 19}, {55, 16, 59, 19}, {59, 16, 63, 19}, {63, 16, 68, 20}, {68, 16, 73, 20}}
        ));
        parts0.put("ear_9", createElement(
                new float[]{-5, 31.5, -1}, new float[]{-1, 36, 1},
                new float[]{-2.5, 32, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 18},
                new float[][]{{73, 16, 81, 25}, {81, 16, 89, 25}, {89, 16, 93, 25}, {93, 16, 97, 25}, {97, 16, 105, 20}, {105, 16, 113, 20}}
        ));
        parts0.put("ear_mid_10", createElement(
                new float[]{-4.5, 36, -0.75}, new float[]{-2, 38, 0.75},
                new float[]{-2.5, 32, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 18},
                new float[][]{{113, 16, 118, 20}, {118, 16, 123, 20}, {123, 16, 126, 20}, {126, 16, 129, 20}, {129, 16, 134, 19}, {134, 16, 139, 19}}
        ));
        parts0.put("ear_tip_11", createElement(
                new float[]{-3.75, 38, -0.5}, new float[]{-2.75, 39.5, 0.5},
                new float[]{-2.5, 32, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 18},
                new float[][]{{139, 16, 141, 19}, {141, 16, 143, 19}, {143, 16, 145, 19}, {145, 16, 147, 19}, {147, 16, 149, 18}, {149, 16, 151, 18}}
        ));
        parts0.put("cheek_12", createElement(
                new float[]{-6, 24.5, -2}, new float[]{-3.5, 26, 0},
                new float[]{-4, 24.5, -1}, new float[]{0, 24, 0},
                new float[]{0, 0, 25},
                new float[][]{{151, 16, 156, 19}, {156, 16, 161, 19}, {161, 16, 165, 19}, {165, 16, 169, 19}, {169, 16, 174, 20}, {174, 16, 179, 20}}
        ));
        parts0.put("cheek_13", createElement(
                new float[]{-6, 26, -2}, new float[]{-3.5, 27.5, 0},
                new float[]{-4, 26, -1}, new float[]{0, 24, 0},
                new float[]{0, 0, -15},
                new float[][]{{179, 16, 184, 19}, {184, 16, 189, 19}, {189, 16, 193, 19}, {193, 16, 197, 19}, {197, 16, 202, 20}, {202, 16, 207, 20}}
        ));
        parts0.put("hair_top_14", createElement(
                new float[]{-3, 31.5, -4.5}, new float[]{4.5, 33.5, 4.5},
                new float[]{0.75, 32.5, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{207, 16, 222, 20}, {222, 16, 237, 20}, {237, 16, 255, 20}, {0, 25, 18, 29}, {18, 25, 33, 43}, {33, 25, 48, 43}}
        ));
        parts0.put("hair_back_15", createElement(
                new float[]{-3, 27, 3.5}, new float[]{4.5, 32, 4.8},
                new float[]{0.75, 29.5, 4.15}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{48, 25, 63, 35}, {63, 25, 78, 35}, {78, 25, 81, 35}, {81, 25, 84, 35}, {84, 25, 99, 28}, {99, 25, 114, 28}}
        ));
        parts0.put("hair_side_16", createElement(
                new float[]{3.6, 26, -4.3}, new float[]{5, 32, 3},
                new float[]{4.3, 29, -0.6499999999999999}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{114, 25, 117, 37}, {117, 25, 120, 37}, {120, 25, 135, 37}, {135, 25, 150, 37}, {150, 25, 153, 40}, {153, 25, 156, 40}}
        ));
        parts0.put("bang1_17", createElement(
                new float[]{1.5, 28.5, -5}, new float[]{5, 32.5, -4},
                new float[]{3, 32, -4.5}, new float[]{0, 24, 0},
                new float[]{0, 0, -12},
                new float[][]{{156, 25, 163, 33}, {163, 25, 170, 33}, {170, 25, 172, 33}, {172, 25, 174, 33}, {174, 25, 181, 27}, {181, 25, 188, 27}}
        ));
        parts0.put("bang2_18", createElement(
                new float[]{-1, 30, -5.2}, new float[]{2.5, 33, -4.2},
                new float[]{1, 32, -4.5}, new float[]{0, 24, 0},
                new float[]{0, 0, -30},
                new float[][]{{188, 25, 195, 31}, {195, 25, 202, 31}, {202, 25, 204, 31}, {204, 25, 206, 31}, {206, 25, 213, 27}, {213, 25, 220, 27}}
        ));
        parts0.put("bang3_19", createElement(
                new float[]{3.5, 25.5, -4.8}, new float[]{5.2, 29.5, -3.8},
                new float[]{4, 29, -4}, new float[]{0, 24, 0},
                new float[]{0, 0, 18},
                new float[][]{{220, 25, 223, 33}, {223, 25, 226, 33}, {226, 25, 228, 33}, {228, 25, 230, 33}, {230, 25, 233, 27}, {233, 25, 236, 27}}
        ));
        parts0.put("lock_20", createElement(
                new float[]{4.2, 24, -2}, new float[]{5.8, 27.5, 0},
                new float[]{5, 27, -1}, new float[]{0, 24, 0},
                new float[]{0, 0, 25},
                new float[][]{{236, 25, 239, 32}, {239, 25, 242, 32}, {242, 25, 246, 32}, {246, 25, 250, 32}, {250, 25, 253, 29}, {253, 25, 256, 29}}
        ));
        parts0.put("tuft1_21", createElement(
                new float[]{0, 33, -3}, new float[]{3, 35, -1},
                new float[]{1.5, 33, -2}, new float[]{0, 24, 0},
                new float[]{0, 0, 30},
                new float[][]{{0, 43, 6, 47}, {6, 43, 12, 47}, {12, 43, 16, 47}, {16, 43, 20, 47}, {20, 43, 26, 47}, {26, 43, 32, 47}}
        ));
        parts0.put("tuft2_22", createElement(
                new float[]{1, 32.5, 1}, new float[]{4.5, 34.5, 3},
                new float[]{3, 33, 2}, new float[]{0, 24, 0},
                new float[]{0, 0, -20},
                new float[][]{{32, 43, 39, 47}, {39, 43, 46, 47}, {46, 43, 50, 47}, {50, 43, 54, 47}, {54, 43, 61, 47}, {61, 43, 68, 47}}
        ));
        ModelPart group = new ModelPart(List.of(), parts0);
        group.setPos(0F, 0F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createBody() {
        Map<String, ModelPart> parts1 = new LinkedHashMap<>();
        parts1.put("torso_0", createElement(
                new float[]{-4, 12, -2}, new float[]{4, 24, 2},
                new float[]{0, 18, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{68, 43, 84, 67}, {84, 43, 100, 67}, {100, 43, 108, 67}, {108, 43, 116, 67}, {116, 43, 132, 51}, {132, 43, 148, 51}}
        ));
        parts1.put("hood_1", createElement(
                new float[]{-3.5, 20.5, 2}, new float[]{3.5, 25, 4.5},
                new float[]{0, 22.75, 3.25}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{148, 43, 162, 52}, {162, 43, 176, 52}, {176, 43, 181, 52}, {181, 43, 186, 52}, {186, 43, 200, 48}, {200, 43, 214, 48}}
        ));
        parts1.put("collar_2", createElement(
                new float[]{-3.5, 23, -2.5}, new float[]{3.5, 24.5, 2.5},
                new float[]{0, 23.75, 0}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{214, 43, 228, 46}, {228, 43, 242, 46}, {242, 43, 252, 46}, {0, 67, 10, 70}, {10, 67, 24, 77}, {24, 67, 38, 77}}
        ));
        parts1.put("zip_pull_3", createElement(
                new float[]{-0.5, 20.5, -3}, new float[]{0.5, 23.5, -2.4},
                new float[]{0, 22, -2.7}, new float[]{0, 24, 0},
                new float[]{0, 0, 0},
                new float[][]{{38, 67, 40, 73}, {40, 67, 42, 73}, {42, 67, 43, 73}, {43, 67, 44, 73}, {44, 67, 46, 68}, {46, 67, 48, 68}}
        ));
        parts1.put("Tail", createTail());
        ModelPart group = new ModelPart(List.of(), parts1);
        group.setPos(0F, 0F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createRightArm() {
        Map<String, ModelPart> parts3 = new LinkedHashMap<>();
        parts3.put("sleeve_0", createElement(
                new float[]{4, 15, -2}, new float[]{7.5, 24, 2},
                new float[]{5.75, 19.5, 0}, new float[]{5, 22, 0},
                new float[]{0, 0, 0},
                new float[][]{{48, 67, 55, 85}, {55, 67, 62, 85}, {62, 67, 70, 85}, {70, 67, 78, 85}, {78, 67, 85, 75}, {85, 67, 92, 75}}
        ));
        parts3.put("cuff_1", createElement(
                new float[]{4.2, 14, -1.8}, new float[]{7.3, 15, 1.8},
                new float[]{5.75, 14.5, 0}, new float[]{5, 22, 0},
                new float[]{0, 0, 0},
                new float[][]{{92, 67, 98, 69}, {98, 67, 104, 69}, {104, 67, 111, 69}, {111, 67, 118, 69}, {118, 67, 124, 74}, {124, 67, 130, 74}}
        ));
        parts3.put("hand_2", createElement(
                new float[]{4.3, 11.5, -1.5}, new float[]{7.2, 14, 1.5},
                new float[]{5.75, 12.75, 0}, new float[]{5, 22, 0},
                new float[]{0, 0, 0},
                new float[][]{{130, 67, 136, 72}, {136, 67, 142, 72}, {142, 67, 148, 72}, {148, 67, 154, 72}, {154, 67, 160, 73}, {160, 67, 166, 73}}
        ));
        ModelPart group = new ModelPart(List.of(), parts3);
        group.setPos(5F, 2F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createLeftArm() {
        Map<String, ModelPart> parts4 = new LinkedHashMap<>();
        parts4.put("sleeve_0", createElement(
                new float[]{-7.5, 15, -2}, new float[]{-4, 24, 2},
                new float[]{-5.75, 19.5, 0}, new float[]{-5, 22, 0},
                new float[]{0, 0, 0},
                new float[][]{{166, 67, 173, 85}, {173, 67, 180, 85}, {180, 67, 188, 85}, {188, 67, 196, 85}, {196, 67, 203, 75}, {203, 67, 210, 75}}
        ));
        parts4.put("cuff_1", createElement(
                new float[]{-7.3, 14, -1.8}, new float[]{-4.2, 15, 1.8},
                new float[]{-5.75, 14.5, 0}, new float[]{-5, 22, 0},
                new float[]{0, 0, 0},
                new float[][]{{210, 67, 216, 69}, {216, 67, 222, 69}, {222, 67, 229, 69}, {229, 67, 236, 69}, {236, 67, 242, 74}, {242, 67, 248, 74}}
        ));
        parts4.put("hand_2", createElement(
                new float[]{-7.2, 11.5, -1.5}, new float[]{-4.3, 14, 1.5},
                new float[]{-5.75, 12.75, 0}, new float[]{-5, 22, 0},
                new float[]{0, 0, 0},
                new float[][]{{248, 67, 254, 72}, {0, 85, 6, 90}, {6, 85, 12, 90}, {12, 85, 18, 90}, {18, 85, 24, 91}, {24, 85, 30, 91}}
        ));
        ModelPart group = new ModelPart(List.of(), parts4);
        group.setPos(-5F, 2F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createRightLeg() {
        Map<String, ModelPart> parts5 = new LinkedHashMap<>();
        parts5.put("pants_0", createElement(
                new float[]{0, 2, -2}, new float[]{4, 12, 2},
                new float[]{2, 7, 0}, new float[]{1.9, 12, 0},
                new float[]{0, 0, 0},
                new float[][]{{30, 85, 38, 105}, {38, 85, 46, 105}, {46, 85, 54, 105}, {54, 85, 62, 105}, {62, 85, 70, 93}, {70, 85, 78, 93}}
        ));
        parts5.put("paw_1", createElement(
                new float[]{0, 0, -3.5}, new float[]{4, 2, 2},
                new float[]{2, 1, -0.75}, new float[]{1.9, 12, 0},
                new float[]{0, 0, 0},
                new float[][]{{78, 85, 86, 89}, {86, 85, 94, 89}, {94, 85, 105, 89}, {105, 85, 116, 89}, {116, 85, 124, 96}, {124, 85, 132, 96}}
        ));
        ModelPart group = new ModelPart(List.of(), parts5);
        group.setPos(1.9F, 12F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createLeftLeg() {
        Map<String, ModelPart> parts6 = new LinkedHashMap<>();
        parts6.put("pants_0", createElement(
                new float[]{-4, 2, -2}, new float[]{0, 12, 2},
                new float[]{-2, 7, 0}, new float[]{-1.9, 12, 0},
                new float[]{0, 0, 0},
                new float[][]{{132, 85, 140, 105}, {140, 85, 148, 105}, {148, 85, 156, 105}, {156, 85, 164, 105}, {164, 85, 172, 93}, {172, 85, 180, 93}}
        ));
        parts6.put("paw_1", createElement(
                new float[]{-4, 0, -3.5}, new float[]{0, 2, 2},
                new float[]{-2, 1, -0.75}, new float[]{-1.9, 12, 0},
                new float[]{0, 0, 0},
                new float[][]{{180, 85, 188, 89}, {188, 85, 196, 89}, {196, 85, 207, 89}, {207, 85, 218, 89}, {218, 85, 226, 96}, {226, 85, 234, 96}}
        ));
        ModelPart group = new ModelPart(List.of(), parts6);
        group.setPos(-1.9F, 12F, 0F);
        group.setRotation(0.00000000F, 0.00000000F, 0.00000000F);
        return group;
    }

    private static ModelPart createTail() {
        Map<String, ModelPart> parts2 = new LinkedHashMap<>();
        parts2.put("tail1_0", createElement(
                new float[]{-1.5, 11, 2}, new float[]{1.5, 14, 6},
                new float[]{0, 12.5, 4}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{234, 85, 240, 91}, {240, 85, 246, 91}, {246, 85, 254, 91}, {0, 105, 8, 111}, {8, 105, 14, 113}, {14, 105, 20, 113}}
        ));
        parts2.put("tail2_1", createElement(
                new float[]{-6, 10, 4}, new float[]{-0.5, 15, 9},
                new float[]{-3.25, 12.5, 6.5}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{20, 105, 31, 115}, {31, 105, 42, 115}, {42, 105, 52, 115}, {52, 105, 62, 115}, {62, 105, 73, 115}, {73, 105, 84, 115}}
        ));
        parts2.put("tail3_2", createElement(
                new float[]{-10.5, 11.5, 4.5}, new float[]{-4, 18, 11},
                new float[]{-7.25, 14.75, 7.75}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{84, 105, 97, 118}, {97, 105, 110, 118}, {110, 105, 123, 118}, {123, 105, 136, 118}, {136, 105, 149, 118}, {149, 105, 162, 118}}
        ));
        parts2.put("tail4_3", createElement(
                new float[]{-12, 16.5, 5}, new float[]{-6, 22, 10.5},
                new float[]{-9, 19.25, 7.75}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{162, 105, 174, 116}, {174, 105, 186, 116}, {186, 105, 197, 116}, {197, 105, 208, 116}, {208, 105, 220, 116}, {220, 105, 232, 116}}
        ));
        parts2.put("tail5_4", createElement(
                new float[]{-11, 21, 5.5}, new float[]{-6.5, 25, 9.5},
                new float[]{-8.75, 23, 7.5}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{232, 105, 241, 113}, {241, 105, 250, 113}, {0, 118, 8, 126}, {8, 118, 16, 126}, {16, 118, 25, 126}, {25, 118, 34, 126}}
        ));
        parts2.put("tail6_5", createElement(
                new float[]{-12.5, 24, 6}, new float[]{-9, 26.5, 8.5},
                new float[]{-10.75, 25.25, 7.25}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{34, 118, 41, 123}, {41, 118, 48, 123}, {48, 118, 53, 123}, {53, 118, 58, 123}, {58, 118, 65, 123}, {65, 118, 72, 123}}
        ));
        parts2.put("tail7_6", createElement(
                new float[]{-14, 25.5, 6.5}, new float[]{-12, 27, 8},
                new float[]{-13, 26.25, 7.25}, new float[]{0, 13, 2},
                new float[]{0, 0, 0},
                new float[][]{{72, 118, 76, 121}, {76, 118, 80, 121}, {80, 118, 83, 121}, {83, 118, 86, 121}, {86, 118, 90, 121}, {90, 118, 94, 121}}
        ));
        ModelPart group = new ModelPart(List.of(), parts2);
        group.setPos(0F, 11F, 2F);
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
