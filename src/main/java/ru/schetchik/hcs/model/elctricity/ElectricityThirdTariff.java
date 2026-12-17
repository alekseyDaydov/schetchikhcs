package ru.schetchik.hcs.model.elctricity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@DiscriminatorValue("3")
@EqualsAndHashCode(callSuper = true)
public class ElectricityThirdTariff extends Electricity {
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
