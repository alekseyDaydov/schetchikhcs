package ru.schetchik.hcs.model;

import lombok.Data;

/**
 * Класс в котором описаны данные по ведению Электроэнергии
 * id -лицевой счет
 * indicationT1 - показания по Т1
 * indicationT2 - показания по T2
 * indicationT1 - показания по T3
 * consumptionT1 - расход в месяц электроэнергии по Т1
 * consumptionT2 - расход в месяц электроэнергии по Т2
 * consumptionT3 - расход в месяц электроэнергии по Т3
 * costT1 - стоимсоть в месяц электроэнергии по Т1
 * costT2 - стоимсоть в месяц электроэнергии по Т2
 * costT3 - стоимсоть в месяц электроэнергии по Т3
 */

@Data
public class Electricity {
    // лицевой счет
    private Integer id;

    // показания
    private Float indicationT1;
    private Float indicationT2;
    private Float indicationT3;

    // расход в месяц
    private Float consumptionT1;
    private Float consumptionT2;
    private Float consumptionT3;

    // цена за месяц
    private Float costT1;
    private Float costT2;
    private Float costT3;
}
