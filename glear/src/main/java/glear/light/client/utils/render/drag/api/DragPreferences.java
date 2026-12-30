package glear.light.client.utils.render.drag.api;

/**
 * Snap/grid preferences for draggable elements.
 *
 * <p>Upstream these values live on the {@code Interface} HUD-editor module, which is a cheat
 * module and therefore out of scope for this port. The drag machinery itself is still used by
 * the GUI, so the preferences are kept here as plain, GUI-owned settings.</p>
 */
public final class DragPreferences {

    /** Key used to persist the HUD scale of a dragged scope. */
    public static final String HUD_SCALE_KEY = "scale";

    private static boolean snapToGrid = false;
    private static float gridSize = 4f;
    private static float snapThreshold = 6f;
    private static boolean smartLines = false;

    private DragPreferences() {
    }

    public static boolean isSnapToGridEnabled() {
        return snapToGrid;
    }

    public static void setSnapToGridEnabled(boolean enabled) {
        snapToGrid = enabled;
    }

    public static float getGridSize() {
        return gridSize;
    }

    public static void setGridSize(float size) {
        gridSize = size;
    }

    public static float getSnapThreshold() {
        return snapThreshold;
    }

    public static void setSnapThreshold(float threshold) {
        snapThreshold = threshold;
    }

    public static boolean isSmartLinesEnabled() {
        return smartLines;
    }

    public static void setSmartLinesEnabled(boolean enabled) {
        smartLines = enabled;
    }
}
