package Database;

public class SaveSession {

    private static int slotAtual = 1;

    public static void setSlotAtual(int slot) {
        slotAtual = slot;
    }

    public static int getSlotAtual() {
        return slotAtual;
    }
}