package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class CosmeticCubeMesher {
   private static final String REFERENCE_FACE = new String("north");
   private static final String FACE_NORTH = new String("north");
   private static final String FACE_SOUTH = new String("south");
   private static final String FACE_WEST = new String("west");
   private static final String FACE_EAST = new String("east");
   private static final String FACE_UP = new String("up");
   private static final String FACE_DOWN = new String("down");
   private static final String UV_NORTH = new String("north");
   private static final String UV_SOUTH = new String("south");
   private static final String UV_WEST = new String("west");
   private static final String UV_EAST = new String("east");
   private static final String UV_UP = new String("up");
   private static final String UV_DOWN = new String("down");
   private static final float MIN_X_UNITS = 16.0F;
   private static final float MAX_X_UNITS = 16.0F;
   private static final float MIN_Y_UNITS = 16.0F;
   private static final float MAX_Y_UNITS = 16.0F;
   private static final float MIN_Z_UNITS = 16.0F;
   private static final float MAX_Z_UNITS = 16.0F;
   private static final String VERTICES_NORTH = new String("north");
   private static final String VERTICES_SOUTH = new String("south");
   private static final String VERTICES_WEST = new String("west");
   private static final String VERTICES_EAST = new String("east");
   private static final String VERTICES_UP = new String("up");
   private static final String VERTICES_DOWN = new String("down");
   private static final String ZERO_DEPTH_FACE = new String("south");
   private static final String OVERLAP_TEST_FACE = new String("south");
   private static final String OVERLAP_REPLACEMENT_FACE = new String("north");
   private static final String MIRROR_TEST_EAST = new String("east");
   private static final String MIRROR_REPLACEMENT_WEST = new String("west");
   private static final String MIRROR_TEST_WEST = new String("west");
   private static final String MIRROR_REPLACEMENT_EAST = new String("east");
   private static final float PIVOT_X_UNITS = 16.0F;
   private static final float PIVOT_Y_UNITS = 16.0F;
   private static final float PIVOT_Z_UNITS = 16.0F;
   private static final float INVERSE_PIVOT_X_UNITS = 16.0F;
   private static final float INVERSE_PIVOT_Y_UNITS = 16.0F;
   private static final float INVERSE_PIVOT_Z_UNITS = 16.0F;
   private static final float MIN_NORMAL_LENGTH_SQUARED = 1.0E-14F;

   private CosmeticCubeMesher() {
   }

   public static void compile(CosmeticModel model) {
      ArrayList<CosmeticModel.Cube> cubes = new ArrayList<>();
      collectCubes(model.rootBones, cubes);
      ArrayList referenceUvs = new ArrayList();

      for (CosmeticModel.Cube cube : cubes) {
         if (cube.faceUv.isEmpty()) {
            referenceUvs.add(boxUv(cube, REFERENCE_FACE));
         }
      }

      compileBones(model.rootBones, model, referenceUvs);
   }

   private static float[] boxUv(CosmeticModel.Cube cube, String face) {
      float u = cube.textureU;
      float v = cube.textureV;
      float width = cube.sizeX + cube.inflateX * 2.0F;
      float height = cube.sizeY + cube.inflateY * 2.0F;
      float depth = cube.sizeZ + cube.inflateZ * 2.0F;

      return switch (face) {
         case "north" -> new float[]{u + depth, v + depth, u + depth + width, v + depth + height};
         case "south" -> new float[]{u + 2.0F * depth + width, v + depth, u + 2.0F * depth + 2.0F * width, v + depth + height};
         case "west" -> new float[]{u, v + depth, u + depth, v + depth + height};
         case "east" -> new float[]{u + depth + width, v + depth, u + 2.0F * depth + width, v + depth + height};
         case "up" -> new float[]{u + depth, v, u + depth + width, v + depth};
         case "down" -> new float[]{u + depth + width, v, u + depth + 2.0F * width, v + depth};
         default -> throw new IllegalArgumentException(face);
      };
   }

   private static void collectCubes(List<CosmeticModel.Bone> bones, List<CosmeticModel.Cube> cubes) {
      for (CosmeticModel.Bone bone : bones) {
         cubes.addAll(bone.cubes);
         collectCubes(bone.children, cubes);
      }
   }

   private static void compileBones(List<CosmeticModel.Bone> bones, CosmeticModel model, List<float[]> referenceUvs) {
      for (CosmeticModel.Bone bone : bones) {
         for (CosmeticModel.Cube cube : bone.cubes) {
            for (String face : List.of(FACE_NORTH, FACE_SOUTH, FACE_WEST, FACE_EAST, FACE_UP, FACE_DOWN)) {
               MeshFace mesh = buildFace(cube, face, model.textureWidth, model.textureHeight, referenceUvs);
               if (mesh != null) {
                  bone.meshFaces.add(mesh);
               }
            }
         }

         bone.cubes.clear();
         compileBones(bone.children, model, referenceUvs);
      }
   }

   private static MeshFace buildFace(CosmeticModel.Cube cube, String face, int textureWidth, int textureHeight, List<float[]> referenceUvs) {
      float minX = (cube.originX - cube.inflateX) / 16.0F;
      float maxX = (cube.originX + cube.sizeX + cube.inflateX) / 16.0F;
      float minY = (cube.originY - cube.inflateY) / 16.0F;
      float maxY = (cube.originY + cube.sizeY + cube.inflateY) / 16.0F;
      float minZ = (cube.originZ - cube.inflateZ) / 16.0F;
      float maxZ = (cube.originZ + cube.sizeZ + cube.inflateZ) / 16.0F;

      float[][] corners = switch (face) {
         case "north" -> new float[][]{{minX, maxY, minZ}, {maxX, maxY, minZ}, {maxX, minY, minZ}, {minX, minY, minZ}};
         case "south" -> new float[][]{{maxX, maxY, maxZ}, {minX, maxY, maxZ}, {minX, minY, maxZ}, {maxX, minY, maxZ}};
         case "west" -> new float[][]{{minX, maxY, maxZ}, {minX, maxY, minZ}, {minX, minY, minZ}, {minX, minY, maxZ}};
         case "east" -> new float[][]{{maxX, maxY, minZ}, {maxX, maxY, maxZ}, {maxX, minY, maxZ}, {maxX, minY, minZ}};
         case "up" -> new float[][]{{minX, maxY, minZ}, {maxX, maxY, minZ}, {maxX, maxY, maxZ}, {minX, maxY, maxZ}};
         case "down" -> new float[][]{{minX, minY, maxZ}, {maxX, minY, maxZ}, {maxX, minY, minZ}, {minX, minY, minZ}};
         default -> throw new IllegalArgumentException(face);
      };
      int uvQuarterTurns = 0;
      float[] uv;
      if (!cube.faceUv.isEmpty()) {
         CosmeticModel.FaceUv faceUv = cube.faceUv.get(face);
         if (faceUv == null) {
            return null;
         }

         uv = new float[]{faceUv.u(), faceUv.v(), faceUv.u() + faceUv.width(), faceUv.v() + faceUv.height()};
         uvQuarterTurns = Math.floorMod(faceUv.rotation() / 90, 4);
      } else {
         String uvFace = face;
         boolean mirrorUv = cube.mirror;
         if (face.equals(ZERO_DEPTH_FACE) && minZ == maxZ) {
            float[] overlapUv = boxUv(cube, OVERLAP_TEST_FACE);
            if (referenceUvs.stream()
               .anyMatch(
                  referenceUv -> overlapUv[0] < referenceUv[2]
                        && referenceUv[0] < overlapUv[2]
                        && overlapUv[1] < referenceUv[3]
                        && referenceUv[1] < overlapUv[3]
               )) {
               uvFace = OVERLAP_REPLACEMENT_FACE;
               mirrorUv = !mirrorUv;
            }
         } else if (mirrorUv && face.equals(MIRROR_TEST_EAST)) {
            uvFace = MIRROR_REPLACEMENT_WEST;
         } else if (mirrorUv && face.equals(MIRROR_TEST_WEST)) {
            uvFace = MIRROR_REPLACEMENT_EAST;
         }

         uv = boxUv(cube, uvFace);
         if (mirrorUv) {
            float leftU = uv[0];
            uv[0] = uv[2];
            uv[2] = leftU;
         }
      }

      float[][] textureCoordinates = new float[][]{
         {uv[0] / (float)textureWidth, uv[1] / (float)textureHeight},
         {uv[2] / (float)textureWidth, uv[1] / (float)textureHeight},
         {uv[2] / (float)textureWidth, uv[3] / (float)textureHeight},
         {uv[0] / (float)textureWidth, uv[3] / (float)textureHeight}
      };
      Matrix4f transform = new Matrix4f()
         .translate(cube.pivotX / 16.0F, cube.pivotY / 16.0F, cube.pivotZ / 16.0F)
         .rotateZ((float)Math.toRadians((double)cube.rotationZ))
         .rotateY((float)Math.toRadians((double)cube.rotationY))
         .rotateX((float)Math.toRadians((double)cube.rotationX))
         .translate(-cube.pivotX / 16.0F, -cube.pivotY / 16.0F, -cube.pivotZ / 16.0F);
      MeshVertex[] vertices = new MeshVertex[4];

      for (int corner = 0; corner < 4; corner++) {
         Vector3f position = transform.transformPosition(new Vector3f(corners[corner]));
         float[] textureCoordinate = textureCoordinates[(corner + uvQuarterTurns) % 4];
         vertices[corner] = new MeshVertex(position.x, position.y, position.z, textureCoordinate[0], textureCoordinate[1]);
      }

      Vector3f edgeOne = new Vector3f(corners[1]).sub(new Vector3f(corners[0]));
      Vector3f edgeTwo = new Vector3f(corners[2]).sub(new Vector3f(corners[0]));
      Vector3f normal = transform.transformDirection(edgeOne.cross(edgeTwo));
      if (normal.lengthSquared() < 1.0E-14F) {
         return null;
      } else {
         normal.normalize();
         return new MeshFace(vertices, normal.x, normal.y, normal.z);
      }
   }
}
