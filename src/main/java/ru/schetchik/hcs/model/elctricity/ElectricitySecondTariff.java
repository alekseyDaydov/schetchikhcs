package ru.schetchik.hcs.model.elctricity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@DiscriminatorValue("2")
@EqualsAndHashCode(callSuper = true)
public class ElectricitySecondTariff extends Electricity{
    // показания
    private Float indicationT1;
    private Float indicationT2;

    // расход в месяц
    private Float consumptionT1;
    private Float consumptionT2;

    // цена за месяц
    private Float costT1;
    private Float costT2;

}
