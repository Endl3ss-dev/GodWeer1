package glear.light.modules.api;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

/**
 * Registry of the client functions (modules).
 *
 * <p>Ported from LightBeta's {@code FunctionManager}, reduced to the registry
 * surface the ClickGUI needs. This port intentionally ships <b>no</b> cheat
 * modules: the grid is driven by an empty registry so the GUI code path stays
 * intact and future glear modules can be registered here.</p>
 */
public class FunctionManager {
    private final List<Function> functions = new CopyOnWriteArrayList<>();

    public List<Function> getFunctions() {
        return functions;
    }

    /**
     * Registers the given functions, sorted by their alias so the GUI order is
     * stable regardless of registration order.
     */
    public void registerAll(Function... features) {
        java.util.Arrays.sort(features, java.util.Comparator.comparing(Function::getAlias));
        this.functions.addAll(List.of(features));
    }

    public List<Function> getFunctionsByCategory(Category category) {
        return functions.stream()
                .filter(function -> function.getCategory() == category && function.isVisible())
                .collect(Collectors.toList());
    }

    public Function getFunctionByName(String name) {
        if (name == null || name.isEmpty()) {
            return null;
        }
        String lower = name.toLowerCase(Locale.US);
        return functions.stream()
                .filter(f -> f.isVisible() && f.getName().toLowerCase(Locale.US).equals(lower))
                .findFirst()
                .orElse(null);
    }

    public Function getFunction(String name) {
        return getFunctionByName(name);
    }

    public List<Function> getVisibleFunctions() {
        return functions.stream()
                .filter(Function::isVisible)
                .collect(Collectors.toList());
    }
}
