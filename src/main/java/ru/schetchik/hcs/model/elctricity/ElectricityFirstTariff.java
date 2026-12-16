package ru.schetchik.hcs.model.elctricity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@DiscriminatorValue("1")
@Data
@EqualsAndHashCode(callSuper = true)

public class ElectricityFirstTariff extends Electricity {
    // показания
    private Float indicationT1;

    // расход в месяц
    private Float consumptionT1;

    // цена за месяц
    private Float costT1;

}
