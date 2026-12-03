package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.world.phys.Vec3;

public final class PositionPathSearch {
   private static final double НЭи = Math.PI;
   private static final double НЭе = 8.0;
   private static final double НЭМ = 0.15;
   private static final double НЭч = 0.04;
   private static final double НЭп = 0.15;
   private static final double НЭЫ = 0.05;
   private static final double НЭ诶 = 0.05;

   private PositionPathSearch() {
   }

   public static PositionPathSearch.Route 诶(Vec3 var0, Vec3 var1, double var2, Predicate<Vec3> var4, BiPredicate<Vec3, Vec3> var5, ToDoubleFunction<Vec3> var6) {
      Vec3 var7 = var0;
      double var8 = var6.applyAsDouble(var0);
      ArrayList<Vec3> var10 = new ArrayList<>();

      for (int var11 = 0; var11 < 16; var11++) {
         for (int var12 = -1; var12 <= 1; var12++) {
            double var13 = (double)var11 * Math.PI / 8.0;
            Vec3 var15 = var1.add(Math.cos(var13) * var2, (double)(var12 * 2), Math.sin(var13) * var2);
            if (var4.test(var15)) {
               double var16 = var6.applyAsDouble(var15);
               if (Double.isFinite(var16)) {
                  var10.add(var15);
               }

               if (var5.test(var0, var15)) {
                  double var18 = var16 + var0.distanceTo(var15) * 0.15;
                  if (var18 < var8) {
                     var8 = var18;
                     var7 = var15;
                  }
               }
            }
         }
      }

      if (Double.isFinite(var8)) {
         return var7.distanceToSqr(var0) < 0.04 ? new PositionPathSearch.Route(List.of(), true) : new PositionPathSearch.Route(List.of(var7), true);
      } else {
         PriorityQueue<PositionPathSearch.PathNode> var38 = new PriorityQueue<>(Comparator.comparingDouble(PositionPathSearch.PathNode::rank));
         HashMap<PositionPathSearch.GridCell, Double> var39 = new HashMap<>();
         HashMap<PositionPathSearch.GridCell, Boolean> var40 = new HashMap<>();
         PositionPathSearch.PathNode var14 = new PositionPathSearch.PathNode(new PositionPathSearch.GridCell(0, 0, 0), var0, 0.0, 0.0, null);
         var38.add(var14);
         var39.put(var14.cell, 0.0);
         PositionPathSearch.PathNode var41 = null;
         PositionPathSearch.PathNode var42 = var14;
         double var17 = Double.POSITIVE_INFINITY;
         double var19 = Math.abs(var0.subtract(var1).horizontalDistance() - var2) + Math.abs(var0.y - var1.y);
         if (!var10.isEmpty()) {
            var19 = Double.POSITIVE_INFINITY;

            for (Vec3 var22 : var10) {
               var19 = Math.min(var19, var0.distanceTo(var22));
            }
         }

         int var43 = 0;

         while (!var38.isEmpty() && var43++ < 1100) {
            PositionPathSearch.PathNode var44 = var38.remove();
            if (!(var44.cost > var39.getOrDefault(var44.cell, Double.POSITIVE_INFINITY))) {
               double var23 = var6.applyAsDouble(var44.position) + var44.cost * 0.15;
               if (var23 < var17) {
                  var41 = var44;
                  var17 = var23;
               }

               double var25 = Math.abs(var44.position.subtract(var1).horizontalDistance() - var2) + Math.abs(var44.position.y - var1.y) + var44.cost * 0.05;
               if (!var10.isEmpty()) {
                  var25 = Double.POSITIVE_INFINITY;

                  for (Vec3 var28 : var10) {
                     var25 = Math.min(var25, var44.position.distanceTo(var28) + var44.cost * 0.05);
                  }
               }

               if (var25 < var19) {
                  var42 = var44;
                  var19 = var25;
               }

               if (var41 != null && var43 >= 180) {
                  break;
               }

               for (int var47 = -1; var47 <= 1; var47++) {
                  for (int var48 = -1; var48 <= 1; var48++) {
                     for (int var29 = -1; var29 <= 1; var29++) {
                        if (var47 != 0 || var48 != 0 || var29 != 0) {
                           PositionPathSearch.GridCell var30 = new PositionPathSearch.GridCell(var44.cell.x + var47, var44.cell.y + var48, var44.cell.z + var29);
                           if (Math.abs(var30.x) <= 32 && Math.abs(var30.z) <= 32 && Math.abs(var30.y) <= 16) {
                              double var31 = var44.cost + Math.sqrt((double)(var47 * var47 + var48 * var48 + var29 * var29));
                              if (!(var31 >= var39.getOrDefault(var30, Double.POSITIVE_INFINITY))) {
                                 Vec3 var33 = var0.add((double)var30.x, (double)var30.y, (double)var30.z);
                                 if (var40.computeIfAbsent(var30, var2x -> var4.test(var33)) && var5.test(var44.position, var33)) {
                                    var39.put(var30, var31);
                                    double var34 = Math.abs(var33.subtract(var1).horizontalDistance() - var2) + Math.abs(var33.y - var1.y);
                                    if (!var10.isEmpty()) {
                                       var34 = Double.POSITIVE_INFINITY;

                                       for (Vec3 var37 : var10) {
                                          var34 = Math.min(var34, var33.distanceTo(var37));
                                       }
                                    }

                                    var38.add(new PositionPathSearch.PathNode(var30, var33, var31, var31 + var34, var44));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         ArrayList var45 = new ArrayList();

         for (PositionPathSearch.PathNode var46 = var41 != null ? var41 : var42; var46.parent != null; var46 = var46.parent) {
            var45.add(var46.position);
         }

         return new PositionPathSearch.Route(List.copyOf(var45.reversed()), var41 != null);
      }
   }

   private static record GridCell(int x, int y, int z) {
   }

   private static record PathNode(PositionPathSearch.GridCell cell, Vec3 position, double cost, double rank, PositionPathSearch.PathNode parent) {
   }

   public static record Route(List<Vec3> points, boolean attackPosition) {
   }
}
