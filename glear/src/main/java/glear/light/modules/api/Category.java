package glear.light.modules.api;

/**
 * Module categories, as shown in the ClickGUI sidebar.
 *
 * <p>Ported from LightBeta; Lombok's {@code @AllArgsConstructor}/{@code @Getter}
 * were replaced by explicit members because Lombok is not available in the
 * glear build.</p>
 */
public enum Category {
    Combat("Combat", "F"),
    Movement("Movement", "E"),
    Render("Render", "G"),
    Player("Player", "H"),
    Utilities("Utilities", "D");

    private final String display;
    private final String icon;

    Category(String display, String icon) {
        this.display = display;
        this.icon = icon;
    }

    public String getDisplay() {
        return display;
    }

    public String getIcon() {
        return icon;
    }
}
