public class Main {
    public static void main(String[] args) {
        // 1. Creiamo alcuni prodotti
        Prodotto p1 = new Prodotto("Acqua", 0.70f);
        Prodotto p2 = new Prodotto("Coca Cola", 1.50f);
        Prodotto p3 = new Prodotto("Patatine", 1.20f);

        // 2. Creiamo gli slot inserendo i prodotti e le quantità
        Slot[] slots = {
            new Slot(p1, 5),
            new Slot(p2, 3),
            new Slot(p3, 2)
        };

        // 3. Inizializziamo la macchinetta
        Macchinetta macchinetta = new Macchinetta(slots);

        // 4. Stampiamo i prodotti disponibili
        System.out.println("=== PRODOTTI DISPONIBILI ===");
        macchinetta.stampaProdotti();
        System.out.println();

        // 5. Testiamo un acquisto con denaro insufficiente
        System.out.println("--- Test 1: Denaro insufficiente ---");
        macchinetta.acquista(1, 1.00f);

        // 6. Testiamo un acquisto valido
        System.out.println("--- Test 2: Acquisto valido ---");
        macchinetta.acquista(1, 2.00f);

        // 7. Stampiamo di nuovo i prodotti per vedere la quantità aggiornata
        System.out.println("=== PRODOTTI DOPO L'ACQUISTO ===");
        macchinetta.stampaProdotti();
    }
}