package programm.model;

public enum Card {
    TWO_OF_DIAMONDS("Двойка бубей"),
    TWO_OF_HEARTS("Двойка червей"),
    TWO_OF_SPADES("Двойка пик"),
    TWO_OF_CLUBS("Двойка треф"),
    THREE_OF_DIAMONDS("Тройка бубей"),
    THREE_OF_HEARTS("Тройка червей"),
    THREE_OF_SPADES("Тройка пик"),
    THREE_OF_CLUBS("Тройка треф"),
    FOUR_OF_DIAMONDS("Четверка бубей"),
    FOUR_OF_HEARTS("Четверка червей"),
    FOUR_OF_SPADES("Четверка пик"),
    FOUR_OF_CLUBS("Четверка треф"),
    FIVE_OF_DIAMONDS("Пятёрка бубей"),
    FIVE_OF_HEARTS("Пятёрка червей"),
    FIVE_OF_SPADES("Пятёрка пик"),
    FIVE_OF_CLUBS("Пятёрка треф"),
    SIX_OF_DIAMONDS("Шестёрка бубей"),
    SIX_OF_HEARTS("Шестёрка червей"),
    SIX_OF_SPADES("Шестёрка пик"),
    SIX_OF_CLUBS("Шестёрка треф"),
    SEVEN_OF_DIAMONDS("Семёрка бубей"),
    SEVEN_OF_HEARTS("Семёрка червей"),
    SEVEN_OF_SPADES("Семёрка пик"),
    SEVEN_OF_CLUBS("Семёрка треф"),
    EIGHT_OF_DIAMONDS("Восьмёрка бубей"),
    EIGHT_OF_HEARTS("Восьмёрка червей"),
    EIGHT_OF_SPADES("Восьмёрка пик"),
    EIGHT_OF_CLUBS("Восьмёрка треф"),
    NINE_OF_DIAMONDS("Девятка бубей"),
    NINE_OF_HEARTS("Девятка червей"),
    NINE_OF_SPADES("Девятка пик"),
    NINE_OF_CLUBS("Девятка треф"),
    TEN_OF_DIAMONDS("Десятка бубей"),
    TEN_OF_HEARTS("Десятка червей"),
    TEN_OF_SPADES("Десятка пик"),
    TEN_OF_CLUBS("Десятка треф"),
    JACK_OF_DIAMONDS("Валет бубей"),
    JACK_OF_HEARTS("Валет червей"),
    JACK_OF_SPADES("Валет пик"),
    JACK_OF_CLUBS("Валет треф"),
    QUEEN_OF_DIAMONDS("Дама бубей"),
    QUEEN_OF_HEARTS("Дама червей"),
    QUEEN_OF_SPADES("Дама пик"),
    QUEEN_OF_CLUBS("Дама треф"),
    KING_OF_DIAMONDS("Король бубей"),
    KING_OF_HEARTS("Король червей"),
    KING_OF_SPADES("Король пик"),
    KING_OF_CLUBS("Король треф"),
    ACE_OF_DIAMONDS("Туз бубей"),
    ACE_OF_HEARTS("Туз червей"),
    ACE_OF_SPADES("Туз пик"),
    ACE_OF_CLUBS("Туз треф");

    private final String description;

    Card(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
