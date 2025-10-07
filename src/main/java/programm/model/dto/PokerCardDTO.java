package programm.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PokerCardDTO {

    //Карта - Ранг
    private String rank;

    //Масть
    private String suit;
}
