package sg.ec.compat;

/** Порт 1.21.4: в 1.21.4 QuadInstance отсутствует (putBakedQuad заменён на putBulkData). */
public class QuadInstance {
   private int color = -1;
   private int lightCoords;
   private int overlayCoords;

   public void setColor(int color) {
      this.color = color;
   }

   public int getColor() {
      return this.color;
   }

   public void setLightCoords(int lightCoords) {
      this.lightCoords = lightCoords;
   }

   public int getLightCoords() {
      return this.lightCoords;
   }

   public void setOverlayCoords(int overlayCoords) {
      this.overlayCoords = overlayCoords;
   }

   public int getOverlayCoords() {
      return this.overlayCoords;
   }
}
