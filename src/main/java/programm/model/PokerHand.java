package programm.model;

public enum PokerHand {
    ROYAL_FLUSH("Роял-флэш!"),
    STRAIGHT_FLUSH("Стрит-флэш!"),
    FOUR_OF_A_KIND("Каре!"),
    FULL_HOUSE("Фул-хаус!"),
    FLUSH("Флэш!"),
    STRAIGHT("Стрит!"),
    THREE_OF_A_KIND("Тройка!"),
    TWO_PAIRS("Две пары!"),
    PAIR("Пара!"),
    WEAK_HAND("Слабая рука.");

    private final String description;

    PokerHand(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
