package programm.model;

public enum StageGame {

    //1
    PREFLOP("Префлоп"),
    //2
    FLOP("Флоп"),
    //3
    TURN("Терн"),
    //4
    RIVER("Ривер");

    private final String description;

    StageGame(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
