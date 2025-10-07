package programm.model;

public enum Move {

    //1
    FOLD("Сброс карт"),
    //2
    CHECK("Чек"),
    //3
    CALL("Колл"),
    //4
    RAISE("Рейз"),
    //5
    ALL_IN("Aлл-ин");
    private final String description;

    Move(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}