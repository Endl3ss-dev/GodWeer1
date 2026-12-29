package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.input.MouseButtonInfo.
 */
public record MouseButtonInfo(int button, int modifiers) {
}
