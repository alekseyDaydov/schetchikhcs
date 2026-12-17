package ru.schetchik.hcs.model.elctricity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.sql.Timestamp;
import java.time.LocalDate;

/**
 * Общий класс в котором описаны общие данные по ведению Электроэнергии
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
 * reaData - дата снятия показаний
 * createDate - дата создания документа
 * timeData - метка времени (дата + время) сздания записи
 * user - пользователь, создавший запись
 */
@Entity
@Table(name = "electricity")
@DiscriminatorColumn(name = "type", discriminatorType = DiscriminatorType.INTEGER)
@Data
@EqualsAndHashCode(callSuper = false)

public abstract class Electricity {
    // лицевой счет
    @Id
    private Long id;


    // дата снятия показаний
    private LocalDate readData;
    private Timestamp timeData;
    private String userCreate;
}
