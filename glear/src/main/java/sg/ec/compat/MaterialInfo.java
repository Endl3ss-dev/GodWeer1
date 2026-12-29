package sg.ec.compat;

/** Порт 1.21.4: заглушка (в 1.21.4 отсутствует). */
public class MaterialInfo {
   public boolean isTinted() { return false; }
   public int tintIndex() { return 0; }
   public boolean shade() { return true; }
}
